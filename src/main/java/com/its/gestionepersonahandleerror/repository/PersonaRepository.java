package com.its.gestionepersonahandleerror.repository;

import com.its.gestionepersonahandleerror.entity.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long> {
}