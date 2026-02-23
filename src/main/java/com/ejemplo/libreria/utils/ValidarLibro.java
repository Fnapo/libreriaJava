package com.ejemplo.libreria.utils;

import org.springframework.stereotype.Component;

@Component
public class ValidarLibro {

  boolean validarTitulo(String titulo) {
    return titulo != null && !titulo.trim().isEmpty();
  }
}
