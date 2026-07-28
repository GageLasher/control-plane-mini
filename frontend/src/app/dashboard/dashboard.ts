import { Component, OnInit, inject, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { ProducerService } from '../services/producer.service';
import { ConsumerService } from '../services/consumer.service';

@Component({
  selector: 'app-dashboard',
  imports: [RouterLink],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.scss',
})
export class Dashboard implements OnInit {
  private readonly producerService = inject(ProducerService);
  private readonly consumerService = inject(ConsumerService);

  readonly producerCount = signal<number | null>(null);
  readonly consumerCount = signal<number | null>(null);
  readonly registeredProducerCount = signal<number | null>(null);
  readonly registeredConsumerCount = signal<number | null>(null);

  ngOnInit(): void {
    this.producerService.list().subscribe((producers) => {
      this.producerCount.set(producers.length);
      this.registeredProducerCount.set(producers.filter((p) => p.status === 'REGISTERED').length);
    });
    this.consumerService.list().subscribe((consumers) => {
      this.consumerCount.set(consumers.length);
      this.registeredConsumerCount.set(consumers.filter((c) => c.status === 'REGISTERED').length);
    });
  }
}
