package com.arrow.sistema.infrastructure.adapter;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataAfectadoRepository extends JpaRepository<AfectadoEntity, String> {
}