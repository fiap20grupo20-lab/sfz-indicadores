package br.com.fiap.sfzindicadores.service;

import br.com.fiap.sfzindicadores.model.HealthResponse;
import org.springframework.stereotype.Service;

@Service
public class HealthService {

    public HealthResponse getStatus() {
        return new HealthResponse("UP");
    }
}
