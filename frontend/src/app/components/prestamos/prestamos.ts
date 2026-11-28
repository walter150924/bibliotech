import { Component, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Prestamo } from '../../services/prestamo';

@Component({
  selector: 'app-prestamos',
  imports: [FormsModule],
  templateUrl: './prestamos.html',
  styleUrl: './prestamos.css'
})
export class Prestamos {
  estudianteId: number = 1;
  libroId: number = 1;
  prestamoId: number | null = null;

  mensaje = signal('');
  correcto = signal<boolean | null>(null);

  constructor(private prestamoService: Prestamo) {}

  // RN-03
  registrarPrestamo(): void {
    this.prestamoService.registrarPrestamo(this.estudianteId, this.libroId).subscribe({
      next: p => {
        this.prestamoId = p.id;
        this.mostrar(true, `Préstamo registrado con id ${p.id}.`);
      },
      error: err => this.mostrar(false, err.error?.mensaje ?? 'No se pudo registrar el préstamo.')
    });
  }

  // RN-04
  devolverPrestamo(): void {
    if (this.prestamoId == null) {
      this.mostrar(false, 'Ingrese el id del préstamo.');
      return;
    }
    this.prestamoService.devolverPrestamo(this.prestamoId).subscribe({
      next: p => this.mostrar(true, `Préstamo ${p.id} devuelto.`),
      error: err => this.mostrar(false, err.error?.mensaje ?? 'No se pudo devolver el préstamo.')
    });
  }

  private mostrar(ok: boolean, texto: string): void {
    this.correcto.set(ok);
    this.mensaje.set(texto);
  }
}
