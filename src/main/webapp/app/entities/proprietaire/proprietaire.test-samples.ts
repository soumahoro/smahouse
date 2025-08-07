import dayjs from 'dayjs/esm';

import { IProprietaire, NewProprietaire } from './proprietaire.model';

export const sampleWithRequiredData: IProprietaire = {
  id: 22087,
  idpro: 'past tightly',
};

export const sampleWithPartialData: IProprietaire = {
  id: 4813,
  idpro: 'impeccable',
  date: dayjs('2025-08-06T17:08'),
};

export const sampleWithFullData: IProprietaire = {
  id: 9125,
  idpro: 'psst',
  date: dayjs('2025-08-06T09:59'),
  nom: 'quaintly instead',
  residenceName: 'for best sermon',
  tel: 'how er',
};

export const sampleWithNewData: NewProprietaire = {
  idpro: 'honestly whose',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
