package com.jqdigitalsolutions.jqcommerce.ventas.client;

import com.jqdigitalsolutions.jqcommerce.ventas.dto.ParametroSistemaResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;

@Component
public class ConfiguracionClient {

    private final RestTemplate restTemplate;

    public ConfiguracionClient(
            RestTemplate restTemplate) {

        this.restTemplate = restTemplate;

    }

    public BigDecimal obtenerIgv() {

        String url = "http://localhost:8081/api/v1/parametros-sistema/codigo/IGV";
        ParametroSistemaResponse response = restTemplate.getForObject(url, ParametroSistemaResponse.class);
        if (response == null) {
            throw new RuntimeException(
                    "No se pudo obtener el parametro IGV"
            );
        }

        return new BigDecimal(response.valor()).divide(new BigDecimal("100"));

    }

}