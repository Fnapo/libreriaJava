package com.ejemplo.libreria.repos;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.ejemplo.libreria.models.Libro;

@Repository
public class RepositorioLibros extends RepositorioGenerico<Libro> {
  // En un repositorio real, esta clase se encargaría de interactuar con la base
  // de datos
  // para obtener, guardar, actualizar o eliminar libros. Aquí usaremos una lista
  // en memoria.
  // private final String urlBase = "http://localhost:8080/api/libros";
  private final List<Libro> libros = new ArrayList<>();

  public RepositorioLibros() {
    // Agregamos algunos libros de ejemplo al repositorio
    libros.add(new Libro(1L, "El Quijote", "Miguel de Cervantes", LocalDate.of(1605, 1, 16)));
    libros
        .add(new Libro(2L, "Cien años de soledad", "Gabriel García Márquez", LocalDate.of(1967, 5, 30)));
    libros.add(new Libro(3L, "La sombra del viento", "Carlos Ruiz Zafón", LocalDate.of(2001, 4, 12)));
    libros.add(new Libro(4L, "Don Juan Tenorio", "José Zorrilla", LocalDate.of(1844, 10, 28)));
  }

  @Override
  public List<Libro> obtenerTodos() {
    return libros;
  }

  @Override
  public Libro buscarPorId(long id) {
    return libros.stream()
        .filter(libro -> libro.getId() == id)
        .findFirst()
        .orElse(null);

    // Otra opción usando Optional<Libro>
    // return libros.stream().filter(libro -> libro.getIdLibro() == id).findFirst();
  }

  @Override
  public Libro guardar(Libro libro) {
    Libro libroExistente = buscarPorId(libro.getId());

    if (libroExistente != null) {
      libros.remove(libroExistente);
    }

    libros.add(libro);

    return libro;
  }

  @Override
  public Libro eliminar(long id) {
    Libro libroExistente = buscarPorId(id);

    if (libroExistente != null) {
      libros.remove(libroExistente);
    }

    return libroExistente;
  }
}
