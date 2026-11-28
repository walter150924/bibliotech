import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { Prestamos } from './prestamos';

describe('Prestamos (pantalla /prestamos)', () => {
  it('muestra el mensaje de la regla cuando el backend rechaza', () => {
    TestBed.configureTestingModule({
      imports: [Prestamos],
      providers: [provideHttpClient(), provideHttpClientTesting()]
    });
    const component = TestBed.createComponent(Prestamos).componentInstance;
    const httpMock = TestBed.inject(HttpTestingController);

    component.libroId = 3;
    component.registrarPrestamo();
    httpMock.expectOne(r => r.url === 'http://localhost:8080/api/prestamos')
      .flush({ mensaje: 'Sin ejemplares' }, { status: 400, statusText: 'Bad Request' });

    expect(component.correcto()).toBe(false);
    expect(component.mensaje()).toBe('Sin ejemplares');
    httpMock.verify();
  });
});
