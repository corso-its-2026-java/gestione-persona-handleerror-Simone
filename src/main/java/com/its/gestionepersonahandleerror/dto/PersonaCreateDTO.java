package com.its.gestionepersonahandleerror.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PersonaCreateDTO {
    private String nome;
    private String cognome;
    private Integer eta;
}