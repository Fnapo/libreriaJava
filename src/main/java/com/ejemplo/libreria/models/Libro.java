package com.ejemplo.libreria.models;

import java.time.LocalDate;

public class Libro extends ClaseConId {
  // private long idLibro;
  private String titulo;
  private String autor;
  private LocalDate fechaPublicacion;

  public Libro(long id, String titulo, String autor, LocalDate fechaPublicacion) {
    // this.idLibro = id;
    this.id = id;
    this.titulo = titulo;
    this.autor = autor;
    this.fechaPublicacion = fechaPublicacion;
  }
  /*
   * public long getIdLibro() {
   * return idLibro;
   * }
   */

  public String getTitulo() {
    return titulo;
  }

  public String getAutor() {
    return autor;
  }

  public void setTitulo(String titulo) {
    this.titulo = titulo;
  }

  public void setAutor(String autor) {
    this.autor = autor;
  }

  public void setFechaPublicacion(LocalDate fechaPublicacion) {
    this.fechaPublicacion = fechaPublicacion;
  }

  public LocalDate getFechaPublicacion() {
    return fechaPublicacion;
  }

}
