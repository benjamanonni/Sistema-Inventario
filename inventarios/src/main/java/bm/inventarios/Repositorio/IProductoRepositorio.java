package bm.inventarios.Repositorio;

import bm.inventarios.Entidad.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IProductoRepositorio extends JpaRepository<Producto,Integer>{

}
