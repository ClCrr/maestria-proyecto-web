import { Reward } from './reward';

export interface Relic {
  id?: number;
  name: string;
  era: string;
  rewards: Reward[];
}