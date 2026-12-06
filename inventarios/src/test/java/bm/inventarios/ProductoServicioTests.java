package bm.inventarios;

import bm.inventarios.Entidad.Producto;
import bm.inventarios.Excepsion.ProductoInvalidoExcepcion;
import bm.inventarios.Excepsion.RecursoNoEncontradoExcepcion;
import bm.inventarios.Repositorio.IProductoRepositorio;
import bm.inventarios.Servicio.ProductoServicio;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductoServicioTests {
    private final IProductoRepositorio repositorio = mock(IProductoRepositorio.class);
    private final ProductoServicio servicio = new ProductoServicio(repositorio);

    @Test void listaVacia() {
        when(repositorio.findAll()).thenReturn(List.of());
        assertTrue(servicio.listarProductos().isEmpty());
    }

    @Test void rechazaPrecioNegativo() {
        assertThrows(ProductoInvalidoExcepcion.class,
            () -> servicio.guardarProducto(new Producto(null, "Ejemplo", -1, 1)));
        verifyNoInteractions(repositorio);
    }

    @Test void rechazaEdicionDeProductoInexistente() {
        when(repositorio.findById(42)).thenReturn(Optional.empty());
        assertThrows(RecursoNoEncontradoExcepcion.class,
            () -> servicio.actualizarProducto(42, new Producto(null, "Ejemplo", 10, 1)));
        verify(repositorio, never()).save(any());
    }
}
