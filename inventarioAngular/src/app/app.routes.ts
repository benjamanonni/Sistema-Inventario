import { Routes } from '@angular/router';
import { ProductoListaComponent } from './producto-lista/producto-lista.component';
import { AgregarProducto } from './agregar-producto/agregar-producto';
//http://locahost:4200/productos
export const routes: Routes = [
    //archivo que deberia llamarse al inicializar
    {path: "productos",component: ProductoListaComponent},
    //si esta mal la path va redireccionado hacia producto
    {path: "",redirectTo: "productos",pathMatch: "full"},
    {path: "agregar-producto",component: AgregarProducto},
    {path: "editar-producto/:id",component: AgregarProducto}
];
