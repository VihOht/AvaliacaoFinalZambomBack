package com.pfJava.app.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import com.pfJava.app.entity.Evento;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateEventoDTO {
  private String titulo;
  private String descricao;
  private LocalDateTime data;

  public Evento toEvento() {
    Evento evento = new Evento();
    evento.setTitulo(this.titulo);
    evento.setDescricao(this.descricao);
    evento.setData(this.data);
    return evento;
  }
}
