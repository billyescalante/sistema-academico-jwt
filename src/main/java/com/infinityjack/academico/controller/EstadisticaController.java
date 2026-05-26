package com.infinityjack.academico.controller;

import com.infinityjack.academico.service.EstadisticaService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/estadisticas")
@CrossOrigin("*")
public class EstadisticaController {
    private final EstadisticaService estadisticaService;

    public EstadisticaController(EstadisticaService estadisticaService) {
        this.estadisticaService = estadisticaService;
    }

    @GetMapping
    public Map<String, Object> generales() {
        return estadisticaService.generales();
    }
}
