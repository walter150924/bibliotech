import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { Libros } from './libros';

describe('Libros (pantalla /libros)', () => {
  let fixture: ComponentFixture<Libros>;
  let component: Libros;
  let httpMock: HttpTestingController;
  const url = 'http://localhost:8080/api/libros';

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Libros],
      providers: [provideHttpClient(), provideHttpClientTesting()]
    }).compileComponents();

    fixture = TestBed.createComponent(Libros);
    component = fixture.componentInstance;
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => httpMock.verify());

  it('muestra la lista de libros del backend', async () => {
    fixture.detectChanges();
    httpMock.expectOne(url).flush([
      { id: 1, isbn: '978-1', titulo: 'Java', autor: 'Deitel', ejemplaresDisponibles: 2, estado: 'DISPONIBLE' },
      { id: 2, isbn: '978-2', titulo: 'BD', autor: 'Date', ejemplaresDisponibles: 0, estado: 'NO DISPONIBLE' }
    ]);
    await fixture.whenStable();

    const filas = fixture.nativeElement.querySelectorAll('[data-cy=fila-libro]');
    expect(filas.length).toBe(2);
  });

  it('no envía el libro si falta el ISBN', () => {
    component.nuevo = { isbn: '', titulo: 'Java', autor: 'Deitel', ejemplaresDisponibles: 1 };

    component.registrar();

    expect(component.errores()).toContain('El ISBN es obligatorio');
    httpMock.expectNone(url);
  });

  it('no envía el libro si los ejemplares son negativos', () => {
    component.nuevo = { isbn: '978-1', titulo: 'Java', autor: 'Deitel', ejemplaresDisponibles: -1 };

    component.registrar();

    expect(component.errores()).toContain('Los ejemplares no pueden ser negativos');
    httpMock.expectNone(url);
  });
});
