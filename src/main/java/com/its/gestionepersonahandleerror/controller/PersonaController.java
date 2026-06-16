package com.its.gestionepersonahandleerror.controller;

import com.its.gestionepersonahandleerror.dto.PersonaDTO;
import com.its.gestionepersonahandleerror.service.PersonaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/persone")
@Tag(name = "Persona", description = "API per la gestione delle persone")
public class PersonaController {

    @Autowired
    private PersonaService personaService;


    @GetMapping
    @Operation(summary = "Elenco persone", description = "Recupera la lista di tutte le persone o una singola persona tramite ID opzionale")
    public ResponseEntity<List<PersonaDTO>> getAll(@RequestParam(name = "id", required = false) Long id) {
        return ResponseEntity.ok(personaService.ottieniTutte(id));
    }
    @PostMapping("/salva")
    @Operation(summary = "Salva o Modifica persona", description = "Se passi l'id nel body esegue una modifica, altrimenti crea un nuovo record")
    public ResponseEntity<PersonaDTO> saveOrUpdate(@RequestBody PersonaDTO dto) {
        return ResponseEntity.ok(personaService.salvaOAggiorna(dto));
    }

    @DeleteMapping("/elimina/{id}")
    @Operation(summary = "Elimina persona", description = "Elimina una persona tramite ID")
    public ResponseEntity<String> delete(@PathVariable("id") Long id) {
        return ResponseEntity.ok(personaService.delete(id));
    }
}