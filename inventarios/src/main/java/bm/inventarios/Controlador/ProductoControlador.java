package bm.inventarios.Controlador;

import bm.inventarios.Entidad.Producto;
import bm.inventarios.Servicio.ProductoServicio;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController//para comunicarnos http
@RequestMapping("inventario")
@CrossOrigin(value = "http://localhost:4200")//puerto por default de angular
public class ProductoControlador {
    @Autowired
    private ProductoServicio productoServicio;
    private static final Logger logger = LoggerFactory.getLogger(ProductoControlador.class);

    @GetMapping("/productos")
    public List<Producto> obtenerProductos() {
        List<Producto> productos = productoServicio.listarProductos();
        logger.info("productos obtenidos: ");
        for (Producto p : productos) {
            logger.info(p.toString());
        }
        return productos;
    }
    //es de tipo post url productos
    @PostMapping("/productos")
    //usamos requestBody para decirle que va a recibir un json
    public Producto guardarProducto(@RequestBody Producto producto){
       return  this.productoServicio.guardarProducto(producto);

    }
    @GetMapping("/productos/{id}")
    //retorna producto pero ademas un codigo si es 200 devolvio producto 404 es tipo de error un inyuctor
    public ResponseEntity<Producto> buscarProductoId(@PathVariable Integer id){
        Producto producto = productoServicio.buscarProductoPorId(id);
        return ResponseEntity.ok(producto);
    }
    //eleminar producto
    @DeleteMapping("/productos/{id}")
    public ResponseEntity<Map<String,Boolean>>eliminarProducto(@PathVariable Integer id){
        Producto producto = productoServicio.buscarProductoPorId(id);
        productoServicio.eliminarProductoPorId(producto.getId());
        Map<String, Boolean> respuesta = new HashMap<>();
        respuesta.put("eliminado", Boolean.TRUE);
        return ResponseEntity.ok(respuesta);
    }
}