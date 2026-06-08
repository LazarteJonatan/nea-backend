package com.nea.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nea.backend.entity.Paciente;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {

}