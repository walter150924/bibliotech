import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { Prestamo } from './prestamo';

describe('Prestamo (servicio)', () => {
  let service: Prestamo;
  let httpMock: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()]
    });
    service = TestBed.inject(Prestamo);
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => httpMock.verify());

  it('POST: registra un préstamo con estudianteId y libroId', () => {
    service.registrarPrestamo(1, 2).subscribe(r => expect(r.estado).toBe('ACTIVO'));

    const req = httpMock.expectOne(r =>
      r.url === 'http://localhost:8080/api/prestamos' &&
      r.params.get('estudianteId') === '1' &&
      r.params.get('libroId') === '2'
    );
    expect(req.request.method).toBe('POST');
    req.flush({ id: 5, estado: 'ACTIVO' });
  });

  it('PUT: devuelve un préstamo', () => {
    service.devolverPrestamo(5).subscribe(r => expect(r.estado).toBe('DEVUELTO'));

    const req = httpMock.expectOne('http://localhost:8080/api/prestamos/5/devolucion');
    expect(req.request.method).toBe('PUT');
    req.flush({ id: 5, estado: 'DEVUELTO' });
  });
});
