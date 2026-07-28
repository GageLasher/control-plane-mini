export type Environment = 'DEV' | 'TEST' | 'PROD';

export const ENVIRONMENTS: Environment[] = ['DEV', 'TEST', 'PROD'];

export interface ApiError {
  code: string;
  message: string;
}
