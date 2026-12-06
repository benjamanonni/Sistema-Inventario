import { Component, inject, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { Producto } from '../Producto';
import { ProductoService } from '../Producto.service';

@Component({
    selector: 'app-producto-lista',
    standalone: true,
    imports: [RouterLink],
    templateUrl: './producto-lista.component.html'
})
export class ProductoListaComponent {
    productos = signal<Producto[]>([]);
    error = signal('');
    cargando = signal(true);
    private productosServicio = inject(ProductoService);

    ngOnInit() { this.obtenerProductos(); }

    private obtenerProductos(): void {
        this.cargando.set(true);
        this.error.set('');
        this.productosServicio.obtenerProductosLista().subscribe({
            next: datos => { this.productos.set(datos); this.cargando.set(false); },
            error: () => { this.error.set('No se pudieron cargar los productos.'); this.cargando.set(false); }
        });
    }

    eliminarProducto(id: number) {
        this.productosServicio.eliminarProducto(id).subscribe({
            next: () => this.obtenerProductos(),
            error: () => this.error.set('No se pudo eliminar el producto.')
        });
    }
}
