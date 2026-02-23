
package com.ejemplo.libreria.repos;

import java.util.List;

public abstract class RepositorioGenerico<T> {
  /*
   * Esta clase podría contener métodos genéricos para manejar la interacción con
   * la base de datos común a todas las entidades, como guardar, eliminar, obtener
   * todos los registros, obtener un registro por ID, etc. Luego, los repositorios
   * específicos como RepositorioLibros podrían extender esta clase para heredar
   * esa lógica común y agregar su propia lógica específica para libros.
   */
  public abstract T guardar(T entidad);

  // public abstract void actualizar(T entidad);

  public abstract T eliminar(long id);

  public abstract List<T> obtenerTodos();

  public abstract T buscarPorId(long id);

}