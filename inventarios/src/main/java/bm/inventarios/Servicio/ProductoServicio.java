package bm.inventarios.Servicio;

import bm.inventarios.Excepsion.RecursoNoEncontradoExcepcion;
import bm.inventarios.Repositorio.IProductoRepositorio;
import bm.inventarios.Entidad.Producto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoServicio implements IProductoServicio {
    @Autowired
    private IProductoRepositorio repositorio;
    @Override
    public List<Producto> listarProductos() {
        List<Producto>productos=repositorio.findAll();
        if(productos.isEmpty()){
            return null;
        }
        return productos;
    }
    @Override
    public Producto buscarProductoPorId(Integer idProducto) {
        if (idProducto == null) {
            throw new IllegalArgumentException("id vacio");
        }
        return repositorio.findById(idProducto).orElseThrow(() ->
                        new RecursoNoEncontradoExcepcion("No se encontró el producto con id: " + idProducto));
    }
    @Override
    public Producto guardarProducto(Producto producto) {
        if(producto==null){
            throw new IllegalArgumentException("producto vacio");
        }
        repositorio.save(producto);
        return producto;
    }
    @Override
    public void eliminarProductoPorId(Integer idProducto) {
        Producto producto=buscarProductoPorId(idProducto);
        if(producto==null){
            throw new IllegalArgumentException("no existe producto con ese id");
        }
        repositorio.delete(producto);
    }
}
