import { Component, OnInit, inject, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { Consumer } from '../../models/consumer';
import { ConsumerService } from '../../services/consumer.service';

@Component({
  selector: 'app-consumer-list',
  imports: [RouterLink],
  templateUrl: './consumer-list.html',
  styleUrl: './consumer-list.scss',
})
export class ConsumerList implements OnInit {
  private readonly consumerService = inject(ConsumerService);

  readonly consumers = signal<Consumer[]>([]);
  readonly loading = signal(true);
  readonly error = signal<string | null>(null);

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    this.loading.set(true);
    this.error.set(null);
    this.consumerService.list().subscribe({
      next: (consumers) => {
        this.consumers.set(consumers);
        this.loading.set(false);
      },
      error: () => {
        this.error.set('Failed to load consumers. Is the backend running on localhost:8080?');
        this.loading.set(false);
      },
    });
  }

  remove(consumer: Consumer): void {
    if (!confirm(`Delete consumer "${consumer.applicationName}"?`)) {
      return;
    }
    this.consumerService.delete(consumer.id).subscribe({
      next: () => this.consumers.update((list) => list.filter((c) => c.id !== consumer.id)),
      error: () => this.error.set('Failed to delete consumer.'),
    });
  }
}
