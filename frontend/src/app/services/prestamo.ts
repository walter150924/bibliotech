import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface PrestamoRespuesta {
  id: number;
  estado: string;
}

@Injectable({ providedIn: 'root' })
export class Prestamo {
  private apiUrl = 'http://localhost:8080/api/prestamos';

  constructor(private http: HttpClient) {}

  registrarPrestamo(estudianteId: number, libroId: number): Observable<PrestamoRespuesta> {
    const params = new HttpParams().set('estudianteId', estudianteId).set('libroId', libroId);
    return this.http.post<PrestamoRespuesta>(this.apiUrl, null, { params });
  }

  devolverPrestamo(prestamoId: number): Observable<PrestamoRespuesta> {
    return this.http.put<PrestamoRespuesta>(`${this.apiUrl}/${prestamoId}/devolucion`, null);
  }
}
