package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.ProductoStock;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoStockRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListarProductoStockUseCase {

    private final ProductoStockRepositoryPort productoStockRepositoryPort;

    public ListarProductoStockUseCase(
            ProductoStockRepositoryPort productoStockRepositoryPort) {

        this.productoStockRepositoryPort = productoStockRepositoryPort;

    }

    public List<ProductoStock> ejecutar() {

        return productoStockRepositoryPort.listar();

    }

}