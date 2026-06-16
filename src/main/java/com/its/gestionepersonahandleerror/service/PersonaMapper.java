package com.its.gestionepersonahandleerror.service;

import com.its.gestionepersonahandleerror.dto.PersonaDTO;
import com.its.gestionepersonahandleerror.entity.Persona;

public class PersonaMapper {

    public static PersonaDTO toDTO(Persona entity) {
        if (entity == null) return null;
        return PersonaDTO.builder()
                .id(entity.getId())
                .nome(entity.getNome())
                .cognome(entity.getCognome())
                .eta(entity.getEta())
                .build();
    }

    public static Persona toEntity(PersonaDTO dto) {
        if (dto == null) return null;
        return Persona.builder()
                .id(dto.getId())
                .nome(dto.getNome())
                .cognome(dto.getCognome())
                .eta(dto.getEta())
                .build();
    }
}