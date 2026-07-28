import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Consumer, CreateConsumerRequest, UpdateConsumerRequest } from '../models/consumer';

@Injectable({ providedIn: 'root' })
export class ConsumerService {
  private readonly http = inject(HttpClient);
  private readonly baseUrl = `${environment.apiBaseUrl}/consumers`;

  list(): Observable<Consumer[]> {
    return this.http.get<Consumer[]>(this.baseUrl);
  }

  getById(id: string): Observable<Consumer> {
    return this.http.get<Consumer>(`${this.baseUrl}/${id}`);
  }

  create(request: CreateConsumerRequest): Observable<Consumer> {
    return this.http.post<Consumer>(this.baseUrl, request);
  }

  update(id: string, request: UpdateConsumerRequest): Observable<Consumer> {
    return this.http.patch<Consumer>(`${this.baseUrl}/${id}`, request);
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }
}
