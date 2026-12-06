package bm.inventarios.Controlador;

import bm.inventarios.Entidad.Producto;
import bm.inventarios.Excepsion.ProductoInvalidoExcepcion;
import bm.inventarios.Servicio.IProductoServicio;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("inventario")
@CrossOrigin("http://localhost:4200")
public class ProductoControlador {
    private final IProductoServicio productoServicio;

    public ProductoControlador(IProductoServicio productoServicio) {
        this.productoServicio = productoServicio;
    }

    @GetMapping("/productos")
    public List<Producto> obtenerProductos() {
        return productoServicio.listarProductos();
    }

    @PostMapping("/productos")
    @ResponseStatus(HttpStatus.CREATED)
    public Producto guardarProducto(@RequestBody ProductoEntrada entrada) {
        return productoServicio.guardarProducto(entrada.toProducto());
    }

    @GetMapping("/productos/{id}")
    public Producto buscarProductoId(@PathVariable Integer id) {
        return productoServicio.buscarProductoPorId(id);
    }

    @PutMapping("/productos/{id}")
    public Producto actualizarProducto(@PathVariable Integer id, @RequestBody ProductoEntrada entrada) {
        return productoServicio.actualizarProducto(id, entrada.toProducto());
    }

    @DeleteMapping("/productos/{id}")
    public Map<String, Boolean> eliminarProducto(@PathVariable Integer id) {
        productoServicio.eliminarProductoPorId(id);
        return Map.of("eliminado", true);
    }

    public record ProductoEntrada(String descripcion, Double precio, Integer cantidad) {
        Producto toProducto() {
            if (precio == null || cantidad == null)
                throw new ProductoInvalidoExcepcion("Precio y cantidad son obligatorios");
            return new Producto(null, descripcion, precio, cantidad);
        }
    }
}
