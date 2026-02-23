package com.ejemplo.libreria.servers;

import java.util.List;

import com.ejemplo.libreria.repos.RepositorioGenerico;

public class ServicioGenerico<T> {
  // Esta clase podría contener métodos genéricos para manejar la lógica de
  // negocio común a todas las entidades, como validaciones, manejo de errores,
  // etc. Luego, los servicios específicos como ServicioLibros podrían extender
  // esta clase para heredar esa lógica común y agregar su propia lógica
  // específica para libros.

  private final RepositorioGenerico<T> repositorio;

  public ServicioGenerico(RepositorioGenerico<T> repositorio) {
    this.repositorio = repositorio;
  }

  public List<T> obtenerTodos() {
    return repositorio.obtenerTodos();
  }

  public T obtenerPorId(long id) {
    return repositorio.buscarPorId(id);
  }

  public T guardar(T entidad) {
    return repositorio.guardar(entidad);
  }

  public T eliminar(long id) {
    return repositorio.eliminar(id);
  }
}
