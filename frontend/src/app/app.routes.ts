import { Routes } from '@angular/router';
import { Libros } from './components/libros/libros';
import { Prestamos } from './components/prestamos/prestamos';

export const routes: Routes = [
  { path: '', redirectTo: 'libros', pathMatch: 'full' },
  { path: 'libros', component: Libros },
  { path: 'prestamos', component: Prestamos }
];
