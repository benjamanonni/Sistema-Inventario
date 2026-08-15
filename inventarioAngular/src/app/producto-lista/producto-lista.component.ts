
import { Component, inject } from '@angular/core';
import { Producto } from '../Producto';
import { ProductoService } from '../Producto.service';

@Component({
    selector: 'app-producto-lista',
    standalone: true,
    imports: [],
    templateUrl: './producto-lista.component.html'
})
export class ProductoListaComponent {
    productos!: Producto[];
    private productosServicio = inject(ProductoService);
    //metodo para cargar productos al inicializar
    ngOnInit() {
        //cargamos los productos
        this.obtenerProductos();

    }
    private obtenerProductos(): void {
        this.productosServicio.obtenerProductosLista().subscribe({
            //cuando llegue un valor correcto guardalo
            next: (datos) => {
                this.productos = datos;
            },
            // next: datos => {
            //     console.log("Datos recibidos:", datos);
            //     this.productos = datos;
            // },
            error: (error) => {
                console.error("Error al obtener los productos", error);
            }
        });
    }
    eliminarProducto(id: number) {
        this.productosServicio.eliminarProducto(id).subscribe(
            {
                next: (datos) => this.obtenerProductos(),
                error: (errores) => console.log(errores)
            }
        );
    }

}