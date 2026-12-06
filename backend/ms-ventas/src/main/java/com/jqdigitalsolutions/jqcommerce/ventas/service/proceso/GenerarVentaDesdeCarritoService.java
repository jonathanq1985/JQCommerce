package com.jqdigitalsolutions.jqcommerce.ventas.service.proceso;

import com.jqdigitalsolutions.jqcommerce.ventas.client.ClienteClient;
import com.jqdigitalsolutions.jqcommerce.ventas.client.ConfiguracionClient;
import com.jqdigitalsolutions.jqcommerce.ventas.client.ProductoClient;
import com.jqdigitalsolutions.jqcommerce.ventas.entity.*;
import com.jqdigitalsolutions.jqcommerce.ventas.repository.*;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class GenerarVentaDesdeCarritoService {

    private final VentaRepository ventaRepository;
    private final DetalleVentaRepository detalleVentaRepository;

    private final DetalleCarritoRepository detalleCarritoRepository;

    private final AplicacionCuponRepository aplicacionCuponRepository;

    private final AplicacionPuntosRepository aplicacionPuntosRepository;
    private final ComprobanteVentaRepository comprobanteVentaRepository;

    private final SerieComprobanteRepository serieComprobanteRepository;
    private final VentaMetodoPagoRepository ventaMetodoPagoRepository;
    private final CarritoRepository carritoRepository;
    private final ProductoClient productoClient;
    private final ClienteClient clienteClient;
    private final ConfiguracionClient configuracionClient;
    private final MovimientoCajaRepository movimientoCajaRepository;
    private final CajaRepository cajaRepository;
    public GenerarVentaDesdeCarritoService(
            VentaRepository ventaRepository,
            DetalleVentaRepository detalleVentaRepository,
            DetalleCarritoRepository detalleCarritoRepository,
            AplicacionCuponRepository aplicacionCuponRepository,
            AplicacionPuntosRepository aplicacionPuntosRepository,
            ComprobanteVentaRepository comprobanteVentaRepository,
            SerieComprobanteRepository serieComprobanteRepository,
            VentaMetodoPagoRepository ventaMetodoPagoRepository,
            CarritoRepository carritoRepository,
            ProductoClient productoClient,
            ClienteClient clienteClient,
            ConfiguracionClient configuracionClient,
            MovimientoCajaRepository movimientoCajaRepository,
            CajaRepository cajaRepository) {

        this.ventaRepository = ventaRepository;
        this.detalleVentaRepository = detalleVentaRepository;
        this.detalleCarritoRepository = detalleCarritoRepository;
        this.aplicacionCuponRepository = aplicacionCuponRepository;
        this.aplicacionPuntosRepository = aplicacionPuntosRepository;
        this.comprobanteVentaRepository = comprobanteVentaRepository;
        this.serieComprobanteRepository =serieComprobanteRepository;
        this.ventaMetodoPagoRepository = ventaMetodoPagoRepository;
        this.carritoRepository = carritoRepository;
        this.productoClient = productoClient;
        this.clienteClient = clienteClient;
        this.configuracionClient = configuracionClient;
        this.movimientoCajaRepository = movimientoCajaRepository;
        this.cajaRepository = cajaRepository;

    }

    public VentaEntity generarVenta(Long idCarrito, Long idEmpresa, Long idCliente,Long idTipoComprobante,
                                    Long idSerieComprobante,Long idMetodoPago,Long idCaja
                                    ) {
        if (!clienteClient.existeCliente(idCliente)) {
            throw new RuntimeException("El cliente no existe");
        }

        List<DetalleCarritoEntity> detalles = detalleCarritoRepository.findByIdCarrito(idCarrito);

        BigDecimal subtotal =
                detalles.stream()
                        .map(DetalleCarritoEntity::getSubtotal)
                        .reduce(BigDecimal.ZERO,
                                BigDecimal::add);

        BigDecimal descuentoCupon = aplicacionCuponRepository.findByIdCarrito(idCarrito)
                        .map(
                                AplicacionCuponEntity
                                ::getMontoDescuento
                        ).orElse(BigDecimal.ZERO);

        BigDecimal descuentoPuntos = aplicacionPuntosRepository.findByIdCarrito(idCarrito)
                        .map(
                                AplicacionPuntosEntity
                                ::getMontoDescuento
                        )
                        .orElse(BigDecimal.ZERO);

        BigDecimal descuentoTotal =descuentoCupon.add(descuentoPuntos);
        //BigDecimal impuesto = subtotal.multiply(new BigDecimal("0.18"));
        BigDecimal porcentajeIgv = configuracionClient.obtenerIgv();
        BigDecimal impuesto =  subtotal.multiply(porcentajeIgv);

        BigDecimal total = subtotal.subtract(descuentoTotal).add(impuesto);
        VentaEntity venta =
                VentaEntity.builder()
                        .idEmpresa(idEmpresa)
                        .idCliente(idCliente)
                        .subtotal(subtotal)
                        .descuento(descuentoTotal)
                        .impuesto(impuesto)
                        .total(total)
                        .estado("REGISTRADA")
                        .build();

        venta = ventaRepository.save(venta);
        for (DetalleCarritoEntity detalle : detalles) {
            DetalleVentaEntity detalleVenta =
                    DetalleVentaEntity.builder()
                            .idVenta(venta.getIdVenta())
                            .idProducto(detalle.getIdProducto())
                            .cantidad(detalle.getCantidad())
                            .precioUnitario(detalle.getPrecioUnitario())
                            .subtotal(detalle.getSubtotal())
                            .build();
            detalleVentaRepository.save(detalleVenta);
            productoClient.descontarStock(
                    detalle.getIdProducto(),
                    detalle.getCantidad().intValue());
        }
        ComprobanteVentaEntity comprobante = generarComprobante(venta.getIdVenta(), idTipoComprobante, idSerieComprobante);
        generarMetodoPago(venta.getIdVenta(), idMetodoPago, total);
        registrarMovimientoCaja(idCaja, venta.getIdVenta(), total);
        actualizarSaldoCaja(idCaja, total);
        cerrarCarrito(idCarrito);
        return venta;

    }
    private ComprobanteVentaEntity generarComprobante(
            Long idVenta,
            Long idTipoComprobante,
            Long idSerieComprobante) {

        SerieComprobanteEntity serie = serieComprobanteRepository.findById(idSerieComprobante)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Serie no encontrada"));

        Long siguienteNumero = serie.getCorrelativoActual() + 1;
        serie.setCorrelativoActual(siguienteNumero);

        serieComprobanteRepository.save(serie);

        ComprobanteVentaEntity comprobante =
                ComprobanteVentaEntity.builder()
                        .idVenta(idVenta)
                        .idTipoComprobante(idTipoComprobante)
                        .idSerieComprobante(idSerieComprobante)
                        .numero(siguienteNumero).build();

        return comprobanteVentaRepository.save(comprobante);

    }
    private void generarMetodoPago(
            Long idVenta,
            Long idMetodoPago,
            BigDecimal total) {
        VentaMetodoPagoEntity pago = VentaMetodoPagoEntity.builder()
                        .idVenta(idVenta)
                        .idMetodoPago(idMetodoPago)
                        .monto(total)
                        .build();
        ventaMetodoPagoRepository.save(pago);

    }
    private void cerrarCarrito(Long idCarrito) {

        CarritoEntity carrito = carritoRepository
                        .findById(idCarrito)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Carrito no encontrado"
                                ));
        carrito.setEstado(false);
        carritoRepository.save(carrito);

    }
    /**
     * Registra un movimiento de ingreso en caja
     * originado por una venta procesada.
     *
     * @param idCaja caja donde se registra el ingreso
     * @param idVenta venta que origina el movimiento
     * @param monto total de la venta
     */
    private void registrarMovimientoCaja(
            Long idCaja,
            Long idVenta,
            BigDecimal monto) {

        MovimientoCajaEntity movimiento =MovimientoCajaEntity.builder()
                        .idCaja(idCaja)
                        .tipoMovimiento("VENTA")
                        .monto(monto)
                        .descripcion("Venta N° " + idVenta)
                         .build();
        movimientoCajaRepository.save(movimiento);
    }
    /**
     * Incrementa el saldo de la caja cuando se registra
     * una venta pagada correctamente.
     *
     * @param idCaja identificador de la caja
     * @param monto monto ingresado por la venta
     */
    private void actualizarSaldoCaja(Long idCaja, BigDecimal monto) {

        CajaEntity caja = cajaRepository.findById(idCaja)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Caja no encontrada"
                                ));

        BigDecimal saldoActual =
                caja.getSaldoFinal() != null
                        ? caja.getSaldoFinal()
                        : caja.getSaldoInicial();

        BigDecimal nuevoSaldo =    saldoActual.add(monto);
        caja.setSaldoFinal(nuevoSaldo);
        cajaRepository.save(caja);

    }
    /**
     * Registra un egreso en caja y actualiza
     * automáticamente el saldo disponible.
     *
     * @param idCaja caja afectada
     * @param monto monto del egreso
     */
    public void registrarEgresoCaja(
            Long idCaja,
            BigDecimal monto) {

        CajaEntity caja = buscarPorId(idCaja);
        BigDecimal saldoActual =
                caja.getSaldoFinal() != null
                        ? caja.getSaldoFinal()
                        : caja.getSaldoInicial();

        BigDecimal nuevoSaldo =  saldoActual.subtract(monto);
        caja.setSaldoFinal(nuevoSaldo);
        cajaRepository.save(caja);

    }
}