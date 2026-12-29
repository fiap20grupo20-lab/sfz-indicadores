package br.com.fiap.sfzindicadores.controller;

import br.com.fiap.sfzindicadores.model.HealthResponse;
import br.com.fiap.sfzindicadores.service.HealthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Health", description = "Verificação de disponibilidade do servidor")
public class HealthController {

    private final HealthService healthService;

    public HealthController(HealthService healthService) {
        this.healthService = healthService;
    }

    @GetMapping("/health")
    @Operation(summary = "Verifica o status do servidor")
    public HealthResponse health() {
        return healthService.getStatus();
    }
}
