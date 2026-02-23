package com.ejemplo.libreria.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ejemplo.libreria.models.Libro;
import com.ejemplo.libreria.servers.ServicioLibros;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/api/libros")
public class ControladorLibros extends ControladorGenerico<Libro> {

  // private final ServicioLibros servicioLibros;
  // private final RepositorioLibros repositorioLibros;

  private ServicioLibros servicio;

  // Inyectamos el servicio de libros a través del constructor para poder usar su
  // lógica en este controlador.
  public ControladorLibros(ServicioLibros servicioLibros
  // , RepositorioLibros repositorioLibros
  ) {
    super(servicioLibros);
    this.servicio = servicioLibros;
  }

  @GetMapping("/buscar/{titulo}")
  public Map<String, String> buscar(@PathVariable String titulo) {
    return Map.of("mensaje", servicio.buscarPorTitulo(titulo));
  }

  @GetMapping("/buscar")
  public Map<String, String> buscar() {
    return Map.of("mensaje", servicio.buscarPorTitulo(null));
  }
  /*
   * 
   * @GetMapping("/todos")
   * public List<Libro> getTodosLibros() {
   * return servicio.obtenerTodos();
   * }
   * 
   * @GetMapping("/id/{id}")
   * public ResponseEntity<Libro> getPorId(@PathVariable Long id) {
   * Libro libro = servicio.obtenerPorId(id);
   * 
   * if (libro != null) {
   * eturn ResponseEntity.ok(libro);
   * }
   * 
   * return ResponseEntity.notFound().build();
   * }
   * 
   * @GetMapping("/eliminar/{id}")
   * public List<Libro> eliminar(@PathVariable long id) {
   * servicio.eliminar(id);
   * 
   * return servicio.obtenerTodos();
   * }
   * 
   * @GetMapping("/guardar")
   * public List<Libro> guardar() {
   * long nuevoId = servicio.obtenerTodos().getLast().getId() + 1L;
   * Libro nuevoLibro = new Libro("Nuevo Libro", "Autor Desconocido",
   * LocalDate.now(), nuevoId);
   * 
   * return servicio.guardar(nuevoLibro);
   * }
   */

  @Override
  protected Libro crearNuevoElemento(long nuevoId) {
    return new Libro(nuevoId, "Nuevo Libro", "Autor Desconocido", LocalDate.now());
  }
}
