package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.ProductoStock;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoStockRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BuscarProductoStockPorIdUseCase {

    private final ProductoStockRepositoryPort productoStockRepositoryPort;

    public BuscarProductoStockPorIdUseCase(
            ProductoStockRepositoryPort productoStockRepositoryPort) {

        this.productoStockRepositoryPort = productoStockRepositoryPort;

    }

    public Optional<ProductoStock> ejecutar(Long idStock) {

        return productoStockRepositoryPort.buscarPorId(idStock);

    }

}