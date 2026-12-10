package com.pfJava.app.service;

import com.pfJava.app.entity.Evento;
import com.pfJava.app.repository.EventoRepository;
import com.pfJava.app.entity.CreateEventoDTO;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EventoService {
  @Autowired
  EventoRepository eventoRepository;

  public List<Evento> listEventos() {
    return eventoRepository.findAllByDeletedFalse();
  }

  public Evento getEvento(Long id) {
    return eventoRepository.findByIdAndDeletedFalse(id).orElseThrow(() -> new EntityNotFoundException("Evento not found"));
  }

  public void deleteEvento(Long id) {
    Evento evento = eventoRepository.findByIdAndDeletedFalse(id).orElseThrow(() -> new EntityNotFoundException("Evento not found"));
    evento.setDeleted(true);
    eventoRepository.save(evento);
  }

  public Evento createEvento(CreateEventoDTO createEventoDTO, String email) {
    Evento evento = createEventoDTO.toEvento();
    evento.setEmailCriador(email);
    eventoRepository.save(evento);
    return evento;
  }
}

