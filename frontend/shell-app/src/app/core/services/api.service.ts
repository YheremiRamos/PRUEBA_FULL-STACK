import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, map } from 'rxjs';

interface ApiResponse<T> {
  success: boolean;
  message: string;
  data: T;
}

export interface GoRestUser {
  id: number;
  name: string;
  email: string;
  gender: string;
  status: string;
}

export interface OperacionCambio {
  id: number;
  userId: number;
  nombreUsuario: string;
  montoInicial: number;
  montoFinal: number;
  monedaOrigen: string;
  monedaDestino: string;
  tipoCambio: number;
  fechaProceso: string;
}

@Injectable({ providedIn: 'root' })
export class ApiService {

  private readonly EXPERIENCIA = 'http://localhost:8080/api';

  constructor(private http: HttpClient) {}

  getUser(userId: number): Observable<GoRestUser> {
    return this.http.get<ApiResponse<GoRestUser>>(`${this.EXPERIENCIA}/users/${userId}`)
      .pipe(map(r => r.data));
  }

  getOperaciones(): Observable<OperacionCambio[]> {
    return this.http.get<ApiResponse<OperacionCambio[]>>(`${this.EXPERIENCIA}/operaciones`)
      .pipe(map(r => r.data));
  }

  getOperacionesByUsuario(userId: number): Observable<OperacionCambio[]> {
    return this.http.get<ApiResponse<OperacionCambio[]>>(`${this.EXPERIENCIA}/operaciones/usuario/${userId}`)
      .pipe(map(r => r.data));
  }
}
