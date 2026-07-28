import { Component, OnInit, inject, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { Producer } from '../../models/producer';
import { ProducerService } from '../../services/producer.service';

@Component({
  selector: 'app-producer-list',
  imports: [RouterLink],
  templateUrl: './producer-list.html',
  styleUrl: './producer-list.scss',
})
export class ProducerList implements OnInit {
  private readonly producerService = inject(ProducerService);

  readonly producers = signal<Producer[]>([]);
  readonly loading = signal(true);
  readonly error = signal<string | null>(null);

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    this.loading.set(true);
    this.error.set(null);
    this.producerService.list().subscribe({
      next: (producers) => {
        this.producers.set(producers);
        this.loading.set(false);
      },
      error: () => {
        this.error.set('Failed to load producers. Is the backend running on localhost:8080?');
        this.loading.set(false);
      },
    });
  }

  remove(producer: Producer): void {
    if (!confirm(`Delete producer "${producer.applicationName}"?`)) {
      return;
    }
    this.producerService.delete(producer.id).subscribe({
      next: () => this.producers.update((list) => list.filter((p) => p.id !== producer.id)),
      error: () => this.error.set('Failed to delete producer.'),
    });
  }
}
