import { Routes } from '@angular/router';
import { Dashboard } from './dashboard/dashboard';
import { ProducerList } from './producers/producer-list/producer-list';
import { ProducerForm } from './producers/producer-form/producer-form';
import { ConsumerList } from './consumers/consumer-list/consumer-list';
import { ConsumerForm } from './consumers/consumer-form/consumer-form';
import { EventsPage } from './events/events-page/events-page';

export const routes: Routes = [
  { path: '', component: Dashboard },
  { path: 'producers', component: ProducerList },
  { path: 'producers/new', component: ProducerForm },
  { path: 'producers/:id/edit', component: ProducerForm },
  { path: 'consumers', component: ConsumerList },
  { path: 'consumers/new', component: ConsumerForm },
  { path: 'consumers/:id/edit', component: ConsumerForm },
  { path: 'events', component: EventsPage },
  { path: '**', redirectTo: '' },
];
