package com.arrow.sistema.infrastructure.adapter;

import com.arrow.sistema.domain.model.Afectado;
import com.arrow.sistema.domain.ports.AfectadoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository 
public class AfectadoRepositoryAdapter implements AfectadoRepository {

    private final SpringDataAfectadoRepository repository;

    public AfectadoRepositoryAdapter(SpringDataAfectadoRepository repository) {
        this.repository = repository;
    }

    @Override
    public Afectado save(Afectado afectado) {

        return afectado; 
    }

    @Override
    public Optional<Afectado> findById(String id) {
        return Optional.empty();
    }

    @Override
    public List<Afectado> findAll() {
        return List.of();
    }
}