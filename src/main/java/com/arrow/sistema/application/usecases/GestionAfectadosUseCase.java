package com.arrow.sistema.application.usecases;

import com.arrow.sistema.domain.model.Afectado;
import com.arrow.sistema.domain.ports.AfectadoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GestionAfectadosUseCase {
    private final AfectadoRepository repository;

    public GestionAfectadosUseCase(AfectadoRepository repository) {
        this.repository = repository;
    }

    public Afectado registrar(Afectado afectado) {
        return repository.save(afectado);
    }

    public List<Afectado> consultarTodos() {
        return repository.findAll();
    }
}