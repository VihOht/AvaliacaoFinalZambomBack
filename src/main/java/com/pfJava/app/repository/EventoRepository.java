package com.pfJava.app.repository;

import com.pfJava.app.entity.Evento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EventoRepository extends JpaRepository<Evento, Long> {
  List<Evento> findAllByDeletedFalse();
  Optional<Evento> findByIdAndDeletedFalse(Long id);
}
