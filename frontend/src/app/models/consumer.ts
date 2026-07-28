import { Environment } from './common';

export type ConsumerStatus = 'ONBOARDING' | 'REGISTERED' | 'EXPIRED' | 'RETIRED';

export const CONSUMER_STATUSES: ConsumerStatus[] = ['ONBOARDING', 'REGISTERED', 'EXPIRED', 'RETIRED'];

export interface Consumer {
  id: string;
  applicationName: string;
  consumerGroupId: string;
  environment: Environment;
  accessDurationDays: number;
  businessOwner: string;
  technicalOwner: string;
  status: ConsumerStatus;
  createdAt: string;
  updatedAt: string;
}

export interface CreateConsumerRequest {
  applicationName: string;
  consumerGroupId: string;
  environment: Environment;
  accessDurationDays: number;
  businessOwner: string;
  technicalOwner: string;
  status?: ConsumerStatus;
}

export interface UpdateConsumerRequest {
  accessDurationDays?: number;
  businessOwner?: string;
  technicalOwner?: string;
  status?: ConsumerStatus;
}
