package com.arrow.sistema.domain.ports;

import com.arrow.sistema.domain.model.Afectado;
import java.util.List;
import java.util.Optional;

public interface AfectadoRepository {
    Afectado save(Afectado afectado);
    Optional<Afectado> findById(String id);
    List<Afectado> findAll();
}