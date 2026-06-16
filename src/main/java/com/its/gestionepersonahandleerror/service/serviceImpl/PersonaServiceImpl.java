package com.its.gestionepersonahandleerror.service.serviceImpl;

import com.its.gestionepersonahandleerror.dto.PersonaDTO;
import com.its.gestionepersonahandleerror.entity.Persona;
import com.its.gestionepersonahandleerror.error.RisorsaNonTrovataException;
import com.its.gestionepersonahandleerror.repository.PersonaRepository;
import com.its.gestionepersonahandleerror.service.PersonaMapper;
import com.its.gestionepersonahandleerror.service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PersonaServiceImpl implements PersonaService {

    @Autowired
    private PersonaRepository personaRepository;

    @Override
    public List<PersonaDTO> ottieniTutte(Long id) {
        List<PersonaDTO> listaPersonaDTO = new ArrayList<>();
        if (id == null) {
            List<Persona> persone = personaRepository.findAll();
            for (Persona p : persone) {
                listaPersonaDTO.add(PersonaMapper.toDTO(p));
            }
        } else {
            Persona per = personaRepository.findById(id)
                    .orElseThrow(() -> new RisorsaNonTrovataException("Persona con ID " + id + " non trovata nel database."));
            listaPersonaDTO.add(PersonaMapper.toDTO(per));
        }
        return listaPersonaDTO;
    }

    @Override
    public PersonaDTO salvaOAggiorna(PersonaDTO dto) {
        // Se nel DTO c'è un ID, significa che stiamo provando a fare un UPDATE
        if (dto.getId() != null) {
            if (!personaRepository.existsById(dto.getId())) {
                throw new RisorsaNonTrovataException("Impossibile modificare: Persona con ID " + dto.getId() + " non trovata nel database.");
            }
        }

        // Regola di business didattica (Minuscolo -> Maiuscolo)
        if (dto.getNome() != null) {
            dto.setNome(dto.getNome().toUpperCase());
        }
        if (dto.getCognome() != null) {
            dto.setCognome(dto.getCognome().toUpperCase());
        }

        Persona p = PersonaMapper.toEntity(dto);
        Persona salvata = personaRepository.save(p);
        return PersonaMapper.toDTO(salvata);
    }

    @Override
    public String delete(Long id) {
        if (!personaRepository.existsById(id)) {
            throw new RisorsaNonTrovataException("Impossibile eliminare: Persona con ID " + id + " non trovata nel database.");
        }
        personaRepository.deleteById(id);
        return "Persona eliminata con successo";
    }
}