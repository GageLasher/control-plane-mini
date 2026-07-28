import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ConsumerForm } from './consumer-form';

describe('ConsumerForm', () => {
  let component: ConsumerForm;
  let fixture: ComponentFixture<ConsumerForm>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ConsumerForm],
    }).compileComponents();

    fixture = TestBed.createComponent(ConsumerForm);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
