package com.jqdigitalsolutions.jqcommerce.ventas.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ClienteClient {

    private final RestTemplate restTemplate;

    public ClienteClient(RestTemplate restTemplate) {

        this.restTemplate = restTemplate;

    }

    public boolean existeCliente(Long idCliente) {

        try {

            String url ="http://localhost:8082/api/v1/clientes/" + idCliente;
            restTemplate.getForObject(url,Object.class);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

}