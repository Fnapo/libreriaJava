package com.ejemplo.libreria.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.ejemplo.libreria.models.ClaseConId;
import com.ejemplo.libreria.servers.ServicioGenerico;

public abstract class ControladorGenerico<T extends ClaseConId> {
  // Esta clase podría contener métodos genéricos para manejar las solicitudes
  // HTTP
  // comunes a todas las entidades, como obtener todos los registros, obtener un
  // registro por ID, crear un nuevo registro, actualizar un registro existente,
  // eliminar un registro, etc. Luego, los controladores específicos como
  // ControladorLibros podrían extender esta clase para heredar esa lógica común y
  // agregar su propia lógica específica para libros.

  protected final ServicioGenerico<T> servicio;

  public ControladorGenerico(ServicioGenerico<T> servicio) {
    this.servicio = servicio;
  }

  @GetMapping("/todos")
  public List<T> getTodos() {
    return servicio.obtenerTodos();
  }

  @GetMapping("/id/{id}")
  public ResponseEntity<T> getPorId(@PathVariable Long id) {
    T entidad = servicio.obtenerPorId(id);

    if (entidad != null) {
      return ResponseEntity.ok(entidad);
    }

    return ResponseEntity.notFound().build();
  }

  @DeleteMapping("/eliminar/{id}")
  public ResponseEntity<Void> eliminar(@PathVariable long id) {
    servicio.eliminar(id);
    /*
     * if (entidadEliminada != null) {
     * return ResponseEntity.ok(entidadEliminada);
     * }
     * 
     * return ResponseEntity.notFound().build();
     */

    return ResponseEntity.noContent().build();
  }

  @PostMapping("/crear")
  public ResponseEntity<T> crear(@RequestBody T entidad) {
    // List<T> entidades = servicio.obtenerTodos();
    // long nuevoId = entidades.size() > 0 ? entidades.getLast().getId() + 1 : 1L;
    // T nuevoElemento = crearNuevoElemento(nuevoId);

    return ResponseEntity.ok(servicio.guardar(entidad));
  }

  protected abstract T crearNuevoElemento(long nuevoId);
}
