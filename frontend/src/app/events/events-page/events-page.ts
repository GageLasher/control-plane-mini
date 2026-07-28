import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { EventService } from '../../services/event.service';

@Component({
  selector: 'app-events-page',
  imports: [FormsModule],
  templateUrl: './events-page.html',
  styleUrl: './events-page.scss',
})
export class EventsPage {
  private readonly eventService = inject(EventService);

  readonly testMessage = signal('hello from the Angular UI');
  readonly log = signal<string[]>([]);
  readonly sendingTest = signal(false);
  readonly sendingOrder = signal(false);
  readonly error = signal<string | null>(null);

  publishTest(): void {
    this.sendingTest.set(true);
    this.error.set(null);
    this.eventService.publishTestMessage(this.testMessage()).subscribe({
      next: (result) => {
        this.appendLog(result);
        this.sendingTest.set(false);
      },
      error: () => {
        this.error.set('Failed to publish test message.');
        this.sendingTest.set(false);
      },
    });
  }

  publishOrderCreated(): void {
    this.sendingOrder.set(true);
    this.error.set(null);
    this.eventService.publishOrderCreatedEvent().subscribe({
      next: (result) => {
        this.appendLog(result);
        this.sendingOrder.set(false);
      },
      error: () => {
        this.error.set('Failed to publish OrderCreated event. Confirm the schema is registered in the Schema Registry.');
        this.sendingOrder.set(false);
      },
    });
  }

  private appendLog(entry: string): void {
    this.log.update((entries) => [`${new Date().toLocaleTimeString()} — ${entry}`, ...entries]);
  }
}
