package com.pfJava.app.controller;

import com.pfJava.app.entity.Evento;
import com.pfJava.app.entity.CreateEventoDTO;
import com.pfJava.app.service.EventoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/eventos")
@CrossOrigin(origins = "*")
public class EventoController {
  private static final String NAMESPACE = "https://social-insper.com/";


  @Autowired
  EventoService EventoService;

  @GetMapping("")
  @ResponseStatus(HttpStatus.CREATED)
  public List<Evento> listEventos() {
    return EventoService.listEventos();
  }

  @GetMapping("/{id}")
  public Evento getEvento(@PathVariable Long id) {
    return EventoService.getEvento(id);
  }

  @DeleteMapping("/{id}")
  public void deleteEvento(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
    checkAdmin(jwt);
    EventoService.deleteEvento(id);
  }

  @PostMapping("") 
  public Evento createEvento(@AuthenticationPrincipal Jwt jwt, @RequestBody CreateEventoDTO createEventoDTO) {
    String email = jwt.getClaimAsString(NAMESPACE + "email");
    return EventoService.createEvento(createEventoDTO, email);
  }

  private void checkAdmin(Jwt jwt) {
    List<String> roles = jwt.getClaimAsStringList(NAMESPACE + "roles");
        if (roles == null || !roles.contains("ADMIN")) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                    "Apenas ADMIN pode executar esta ação");
        }
  }
}

