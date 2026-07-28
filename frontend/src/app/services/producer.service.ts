import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { CreateProducerRequest, Producer, UpdateProducerRequest } from '../models/producer';

@Injectable({ providedIn: 'root' })
export class ProducerService {
  private readonly http = inject(HttpClient);
  private readonly baseUrl = `${environment.apiBaseUrl}/producers`;

  list(): Observable<Producer[]> {
    return this.http.get<Producer[]>(this.baseUrl);
  }

  getById(id: string): Observable<Producer> {
    return this.http.get<Producer>(`${this.baseUrl}/${id}`);
  }

  create(request: CreateProducerRequest): Observable<Producer> {
    return this.http.post<Producer>(this.baseUrl, request);
  }

  update(id: string, request: UpdateProducerRequest): Observable<Producer> {
    return this.http.patch<Producer>(`${this.baseUrl}/${id}`, request);
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }
}
