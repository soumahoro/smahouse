import dayjs from 'dayjs/esm';

import { ILocataire, NewLocataire } from './locataire.model';

export const sampleWithRequiredData: ILocataire = {
  id: 12384,
  idloc: 'who wilderness past',
};

export const sampleWithPartialData: ILocataire = {
  id: 26347,
  idloc: 'for far',
  date: dayjs('2025-08-06T18:33'),
  fonction: 'contrail deeply bran',
  loyer: 25477,
  numpiece: 'brisk',
  observation: 'scarcely versus',
  telephone: '1-422-943-3886 x544',
  typepiece: 'signature intently',
};

export const sampleWithFullData: ILocataire = {
  id: 29993,
  idloc: 'internationalize badly if',
  arriere: 24762,
  date: dayjs('2025-08-06T20:25'),
  datedepart: dayjs('2025-08-07T04:55'),
  fonction: 'without yahoo wafer',
  loyer: 5153,
  motifdepart: 'under exhaust',
  nationalite: 'medium spectacles',
  nom: 'tenderly before',
  numpiece: 'near royal hmph',
  observation: 'an',
  statut: 'wedding',
  telephone: '(526) 551-6265',
  typepiece: 'climb untrue',
};

export const sampleWithNewData: NewLocataire = {
  idloc: 'ethyl geez propound',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
