package com.its.gestionepersonahandleerror.service;

import com.its.gestionepersonahandleerror.dto.PersonaDTO;
import java.util.List;

public interface PersonaService {

    List<PersonaDTO> ottieniTutte(Long id);

    PersonaDTO salvaOAggiorna(PersonaDTO dto);

    String delete(Long id);
}