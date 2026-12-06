package bm.inventarios.Servicio;

import bm.inventarios.Excepsion.RecursoNoEncontradoExcepcion;
import bm.inventarios.Excepsion.ProductoInvalidoExcepcion;
import bm.inventarios.Repositorio.IProductoRepositorio;
import bm.inventarios.Entidad.Producto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ProductoServicio implements IProductoServicio {
    private final IProductoRepositorio repositorio;

    public ProductoServicio(IProductoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public List<Producto> listarProductos() {
        return repositorio.findAll();
    }

    @Override
    public Producto buscarProductoPorId(Integer idProducto) {
        if (idProducto == null) throw new ProductoInvalidoExcepcion("ID obligatorio");
        return repositorio.findById(idProducto).orElseThrow(() ->
            new RecursoNoEncontradoExcepcion("No se encontró el producto con id: " + idProducto));
    }

    @Override
    public Producto guardarProducto(Producto producto) {
        validar(producto);
        return repositorio.save(new Producto(null, producto.getDescripcion().trim(),
            producto.getPrecio(), producto.getCantidad()));
    }

    @Override
    @Transactional
    public Producto actualizarProducto(Integer idProducto, Producto producto) {
        validar(producto);
        buscarProductoPorId(idProducto);
        return repositorio.save(new Producto(idProducto, producto.getDescripcion().trim(),
            producto.getPrecio(), producto.getCantidad()));
    }

    @Override
    @Transactional
    public void eliminarProductoPorId(Integer idProducto) {
        repositorio.delete(buscarProductoPorId(idProducto));
    }

    private void validar(Producto producto) {
        if (producto == null || producto.getDescripcion() == null ||
            producto.getDescripcion().isBlank() || producto.getDescripcion().trim().length() > 255 ||
            !Double.isFinite(producto.getPrecio()) || producto.getPrecio() < 0 ||
            producto.getCantidad() < 0) {
            throw new ProductoInvalidoExcepcion("Descripción, precio o cantidad inválidos");
        }
    }
}
