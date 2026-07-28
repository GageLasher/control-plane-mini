import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule, FormBuilder, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { ENVIRONMENTS } from '../../models/common';
import { PRODUCER_STATUSES } from '../../models/producer';
import { ProducerService } from '../../services/producer.service';

@Component({
  selector: 'app-producer-form',
  imports: [ReactiveFormsModule, RouterLink],
  templateUrl: './producer-form.html',
  styleUrl: './producer-form.scss',
})
export class ProducerForm implements OnInit {
  private readonly fb = inject(FormBuilder);
  private readonly producerService = inject(ProducerService);
  private readonly route = inject(ActivatedRoute);
  private readonly router = inject(Router);

  readonly environments = ENVIRONMENTS;
  readonly statuses = PRODUCER_STATUSES;

  readonly producerId = signal<string | null>(null);
  readonly saving = signal(false);
  readonly error = signal<string | null>(null);

  readonly form = this.fb.nonNullable.group({
    applicationName: ['', Validators.required],
    businessOwner: ['', Validators.required],
    technicalOwner: ['', [Validators.required, Validators.email]],
    costCenter: ['', Validators.required],
    domain: ['', Validators.required],
    environment: ['DEV', Validators.required],
    contactOnCall: [''],
    status: ['ONBOARDING'],
  });

  get isEdit(): boolean {
    return this.producerId() !== null;
  }

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if (!id) {
      return;
    }
    this.producerId.set(id);
    this.form.controls.applicationName.disable();
    this.producerService.getById(id).subscribe({
      next: (producer) => {
        this.form.patchValue({
          applicationName: producer.applicationName,
          businessOwner: producer.businessOwner,
          technicalOwner: producer.technicalOwner,
          costCenter: producer.costCenter,
          domain: producer.domain,
          environment: producer.environment,
          contactOnCall: producer.contactOnCall ?? '',
          status: producer.status,
        });
      },
      error: () => this.error.set('Failed to load producer.'),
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
      ? this.producerService.update(this.producerId()!, {
          businessOwner: value.businessOwner,
          technicalOwner: value.technicalOwner,
          costCenter: value.costCenter,
          domain: value.domain,
          environment: value.environment as any,
          contactOnCall: value.contactOnCall || null,
          status: value.status as any,
        })
      : this.producerService.create({
          applicationName: value.applicationName,
          businessOwner: value.businessOwner,
          technicalOwner: value.technicalOwner,
          costCenter: value.costCenter,
          domain: value.domain,
          environment: value.environment as any,
          contactOnCall: value.contactOnCall || null,
          status: value.status as any,
        });

    request$.subscribe({
      next: () => this.router.navigate(['/producers']),
      error: (err) => {
        this.saving.set(false);
        this.error.set(err?.error?.message ?? 'Failed to save producer.');
      },
    });
  }
}
