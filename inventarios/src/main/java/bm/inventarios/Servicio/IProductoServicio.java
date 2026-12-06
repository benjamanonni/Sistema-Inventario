package bm.inventarios.Servicio;

import bm.inventarios.Entidad.Producto;

import java.util.List;

public interface IProductoServicio {
    List<Producto> listarProductos();
    Producto buscarProductoPorId(Integer idProducto);
    Producto guardarProducto(Producto producto);
    Producto actualizarProducto(Integer idProducto, Producto producto);
    void eliminarProductoPorId(Integer idProducto);
}
