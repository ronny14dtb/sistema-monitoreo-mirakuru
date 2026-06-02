package com.arrow.sistema.infrastructure.adapter;

import com.arrow.sistema.application.usecases.GestionAfectadosUseCase;
import com.arrow.sistema.domain.model.Afectado;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/afectados")
public class AfectadoController {
    private final GestionAfectadosUseCase useCase;

    public AfectadoController(GestionAfectadosUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping
    public Afectado registrar(@RequestBody Afectado afectado) {
        return useCase.registrar(afectado);
    }

    @GetMapping
    public List<Afectado> listar() {
        return useCase.consultarTodos();
    }
}