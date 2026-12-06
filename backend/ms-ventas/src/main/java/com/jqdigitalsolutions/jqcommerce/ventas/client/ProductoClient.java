package com.jqdigitalsolutions.jqcommerce.ventas.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ProductoClient {

    private final RestTemplate restTemplate;

    public ProductoClient(RestTemplate restTemplate) {

        this.restTemplate = restTemplate;

    }

    public void descontarStock(
            Long idProducto,
            Integer cantidad) {

        String url =
                "http://localhost:8083/api/v1/productos/"
                        + idProducto
                        + "/descontar-stock?cantidad="
                        + cantidad;

        restTemplate.put(url, null);

    }

}