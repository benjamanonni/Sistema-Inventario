import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Producto } from '../Producto';
import { ProductoService } from '../Producto.service';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';

@Component({
  selector: 'app-agregar-producto',
  imports: [FormsModule, RouterLink],
  templateUrl: './agregar-producto.html',
})
export class AgregarProducto {
  producto = new Producto();
  id: number | null = null;
  cargando = signal(false);
  guardando = signal(false);
  error = signal('');
  disponible = signal(true);
  private productoServicio = inject(ProductoService);
  private enrutador = inject(Router);
  private ruta = inject(ActivatedRoute);

  ngOnInit() {
    const param = this.ruta.snapshot.paramMap.get('id');
    if (param === null) return;
    const id = Number(param);
    this.disponible.set(false);
    if (!Number.isInteger(id) || id <= 0) { this.error.set('ID inválido.'); return; }
    this.id = id;
    this.cargando.set(true);
    this.productoServicio.obtenerProductoPorId(id).subscribe({
      next: datos => { this.producto = datos; this.disponible.set(true); this.cargando.set(false); },
      error: () => { this.error.set('No se pudo cargar el producto.'); this.cargando.set(false); }
    });
  }

  onSubmit() {
    if (this.guardando() || !this.disponible()) return;
    if (!this.producto.descripcion?.trim() || !Number.isFinite(this.producto.precio) ||
        this.producto.precio < 0 || !Number.isInteger(this.producto.cantidad) || this.producto.cantidad < 0) {
      this.error.set('Ingresá una descripción, un precio válido y una cantidad entera no negativa.');
      return;
    }
    this.error.set('');
    this.guardando.set(true);
    const peticion = this.id === null
      ? this.productoServicio.agregarProducto(this.producto)
      : this.productoServicio.actualizarProducto(this.id, this.producto);
    peticion.subscribe({
      next: () => { this.guardando.set(false); this.enrutador.navigate(['/productos']); },
      error: () => { this.error.set('No se pudo guardar el producto.'); this.guardando.set(false); }
    });
  }
}
