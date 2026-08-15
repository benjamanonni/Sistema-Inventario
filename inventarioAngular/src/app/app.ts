import { Component, signal } from '@angular/core';
import { ProductoListaComponent } from './producto-lista/producto-lista.component';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterModule],
  templateUrl: './app.html',
})
export class App {
  protected readonly title = signal('inventario');
}
