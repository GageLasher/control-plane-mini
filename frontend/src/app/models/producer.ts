import { Environment } from './common';

export type ProducerStatus = 'ONBOARDING' | 'REGISTERED' | 'RETIRED';

export const PRODUCER_STATUSES: ProducerStatus[] = ['ONBOARDING', 'REGISTERED', 'RETIRED'];

export interface Producer {
  id: string;
  applicationName: string;
  businessOwner: string;
  technicalOwner: string;
  costCenter: string;
  domain: string;
  environment: Environment;
  contactOnCall: string | null;
  status: ProducerStatus;
  createdAt: string;
  updatedAt: string;
}

export interface CreateProducerRequest {
  applicationName: string;
  businessOwner: string;
  technicalOwner: string;
  costCenter: string;
  domain: string;
  environment: Environment;
  contactOnCall?: string | null;
  status?: ProducerStatus;
}

export interface UpdateProducerRequest {
  businessOwner?: string;
  technicalOwner?: string;
  costCenter?: string;
  domain?: string;
  environment?: Environment;
  contactOnCall?: string | null;
  status?: ProducerStatus;
}
