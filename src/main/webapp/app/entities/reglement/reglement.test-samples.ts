import dayjs from 'dayjs/esm';

import { IReglement, NewReglement } from './reglement.model';

export const sampleWithRequiredData: IReglement = {
  id: 17187,
  idreg: 9218,
};

export const sampleWithPartialData: IReglement = {
  id: 1678,
  idreg: 28292,
  annee: 11136,
  montant: 18396,
  montantlettres: '../fake-data/blob/hipster.txt',
  motif: 'hence aha complicated',
  observ1: 'heighten impractical',
  reste: 19324,
};

export const sampleWithFullData: IReglement = {
  id: 21658,
  idreg: 8757,
  annee: 31237,
  date: dayjs('2025-08-07T07:03'),
  montant: 3178,
  montantlettres: '../fake-data/blob/hipster.txt',
  motif: 'surprisingly over',
  observ1: 'around ick',
  observ2: 'capitalise well-to-do',
  observ3: 'mmm quintessential',
  reste: 16562,
};

export const sampleWithNewData: NewReglement = {
  idreg: 4754,
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
