import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { Libro, LibroService } from './libro';

describe('LibroService', () => {
  let service: LibroService;
  let httpMock: HttpTestingController;
  const url = 'http://localhost:8080/api/libros';

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()]
    });
    service = TestBed.inject(LibroService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => httpMock.verify());

  it('GET: lista los libros del backend', () => {
    const libros: Libro[] = [
      { id: 1, isbn: '978-1', titulo: 'Java', autor: 'Deitel', ejemplaresDisponibles: 2, estado: 'DISPONIBLE' }
    ];

    service.listar().subscribe(resultado => expect(resultado).toEqual(libros));

    const req = httpMock.expectOne(url);
    expect(req.request.method).toBe('GET');
    req.flush(libros);
  });

  it('POST: registra un libro nuevo', () => {
    const nuevo: Libro = { isbn: '978-2', titulo: 'Angular', autor: 'Equipo', ejemplaresDisponibles: 3 };

    service.registrar(nuevo).subscribe(resultado => expect(resultado.id).toBe(7));

    const req = httpMock.expectOne(url);
    expect(req.request.method).toBe('POST');
    expect(req.request.body).toEqual(nuevo);
    req.flush({ ...nuevo, id: 7, estado: 'DISPONIBLE' });
  });
});
