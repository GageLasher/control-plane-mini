import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule, FormBuilder, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { ENVIRONMENTS } from '../../models/common';
import { CONSUMER_STATUSES } from '../../models/consumer';
import { ConsumerService } from '../../services/consumer.service';

@Component({
  selector: 'app-consumer-form',
  imports: [ReactiveFormsModule, RouterLink],
  templateUrl: './consumer-form.html',
  styleUrl: './consumer-form.scss',
})
export class ConsumerForm implements OnInit {
  private readonly fb = inject(FormBuilder);
  private readonly consumerService = inject(ConsumerService);
  private readonly route = inject(ActivatedRoute);
  private readonly router = inject(Router);

  readonly environments = ENVIRONMENTS;
  readonly statuses = CONSUMER_STATUSES;

  readonly consumerId = signal<string | null>(null);
  readonly saving = signal(false);
  readonly error = signal<string | null>(null);

  readonly form = this.fb.nonNullable.group({
    applicationName: ['', Validators.required],
    consumerGroupId: ['', Validators.required],
    environment: ['DEV', Validators.required],
    accessDurationDays: [90, [Validators.required, Validators.min(1)]],
    businessOwner: ['', Validators.required],
    technicalOwner: ['', [Validators.required, Validators.email]],
    status: ['ONBOARDING'],
  });

  get isEdit(): boolean {
    return this.consumerId() !== null;
  }

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if (!id) {
      return;
    }
    this.consumerId.set(id);
    // Natural key (applicationName, consumerGroupId, environment) can't be changed after creation.
    this.form.controls.applicationName.disable();
    this.form.controls.consumerGroupId.disable();
    this.form.controls.environment.disable();
    this.consumerService.getById(id).subscribe({
      next: (consumer) => {
        this.form.patchValue({
          applicationName: consumer.applicationName,
          consumerGroupId: consumer.consumerGroupId,
          environment: consumer.environment,
          accessDurationDays: consumer.accessDurationDays,
          businessOwner: consumer.businessOwner,
          technicalOwner: consumer.technicalOwner,
          status: consumer.status,
        });
      },
      error: () => this.error.set('Failed to load consumer.'),
    });
  }

  submit(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    this.saving.set(true);
    this.error.set(null);
    const value = this.form.getRawValue();

    const request$ = this.isEdit
      ? this.consumerService.update(this.consumerId()!, {
          accessDurationDays: value.accessDurationDays,
          businessOwner: value.businessOwner,
          technicalOwner: value.technicalOwner,
          status: value.status as any,
        })
      : this.consumerService.create({
          applicationName: value.applicationName,
          consumerGroupId: value.consumerGroupId,
          environment: value.environment as any,
          accessDurationDays: value.accessDurationDays,
          businessOwner: value.businessOwner,
          technicalOwner: value.technicalOwner,
          status: value.status as any,
        });

    request$.subscribe({
      next: () => this.router.navigate(['/consumers']),
      error: (err) => {
        this.saving.set(false);
        this.error.set(err?.error?.message ?? 'Failed to save consumer.');
      },
    });
  }
}
