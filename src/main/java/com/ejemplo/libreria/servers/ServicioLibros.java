package com.ejemplo.libreria.servers;

import org.springframework.stereotype.Service;

import com.ejemplo.libreria.models.Libro;
import com.ejemplo.libreria.repos.RepositorioLibros;

@Service
// Esta clase se encargará de la lógica de negocio relacionada con los libros
// Aquí podríamos tener métodos para agregar, eliminar, actualizar y buscar
// libros
// Y se usará para inyectar esta lógica en los controladores que la necesiten,
// como el controlador de libros.
public class ServicioLibros extends ServicioGenerico<Libro> {
  // private final RepositorioLibros repositorioLibros;

  public ServicioLibros(RepositorioLibros repositorioLibros) {
    super(repositorioLibros);
    // this.repositorioLibros = repositorioLibros;
  }

  public String buscarPorTitulo(String titulo) {
    if (titulo == null || titulo.isEmpty()) {
      return "Buscando un libro sin título.";
    }
    // Aquí iría la lógica para buscar un libro por su título en la base de
    // datos
    // Por ahora, solo devolvemos un mensaje de ejemplo
    boolean encontrado = obtenerTodos().stream()
        .anyMatch(libro -> libro.getTitulo().equalsIgnoreCase(titulo));

    return "Buscando libro con título: " + titulo + (encontrado ? " (encontrado)" : " (no encontrado)");
  }
  /*
   * public Libro obtenerPorId(long id) {
   * // Aquí iría la lógica para buscar un libro por su ID en la base de datos
   * // Por ahora, solo devolvemos un Optional vacío como ejemplo
   * Libro libro = repositorioLibros.buscarPorId(id);
   * 
   * return libro;
   * }
   * 
   * public List<Libro> obtenerTodos() {
   * return repositorioLibros.obtenerTodos();
   * }
   */
}
