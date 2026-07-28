import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';

@Injectable({ providedIn: 'root' })
export class EventService {
  private readonly http = inject(HttpClient);
  private readonly baseUrl = `${environment.apiBaseUrl}/dev`;

  publishTestMessage(message: string): Observable<string> {
    return this.http.post(`${this.baseUrl}/publish-test`, message, {
      headers: { 'Content-Type': 'text/plain' },
      responseType: 'text',
    });
  }

  publishOrderCreatedEvent(): Observable<string> {
    return this.http.post(`${this.baseUrl}/publish-event`, null, { responseType: 'text' });
  }
}
