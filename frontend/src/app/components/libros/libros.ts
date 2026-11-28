import { Component, OnInit, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Libro, LibroService } from '../../services/libro';

@Component({
  selector: 'app-libros',
  imports: [FormsModule],
  templateUrl: './libros.html',
  styleUrl: './libros.css'
})
export class Libros implements OnInit {
  libros = signal<Libro[]>([]);
  errores = signal<string[]>([]);
  mensaje = signal('');
  nuevo: Libro = this.vacio();

  constructor(private libroService: LibroService) {}

  ngOnInit(): void {
    this.cargar();
  }

  cargar(): void {
    this.libroService.listar().subscribe(lista => this.libros.set(lista));
  }

  // RN-01 en el formulario
  validar(): string[] {
    const errores: string[] = [];
    if (!this.nuevo.isbn?.trim()) errores.push('El ISBN es obligatorio');
    if (!this.nuevo.titulo?.trim()) errores.push('El título es obligatorio');
    if (!this.nuevo.autor?.trim()) errores.push('El autor es obligatorio');
    if (this.nuevo.ejemplaresDisponibles == null || this.nuevo.ejemplaresDisponibles < 0) {
      errores.push('Los ejemplares no pueden ser negativos');
    }
    return errores;
  }

  registrar(): void {
    this.mensaje.set('');
    this.errores.set(this.validar());
    if (this.errores().length > 0) return;

    this.libroService.registrar(this.nuevo).subscribe({
      next: () => {
        this.mensaje.set('Libro registrado correctamente.');
        this.nuevo = this.vacio();
        this.cargar();
      },
      error: err => this.errores.set([err.error?.mensaje ?? 'No se pudo registrar el libro.'])
    });
  }

  private vacio(): Libro {
    return { isbn: '', titulo: '', autor: '', ejemplaresDisponibles: 0 };
  }
}
