import { IResidence, NewResidence } from './residence.model';

export const sampleWithRequiredData: IResidence = {
  id: 30750,
  idres: 'firsthand depend',
};

export const sampleWithPartialData: IResidence = {
  id: 29822,
  idres: 'oof throughout eek',
  observation: 'unimpressively',
  ville: 'rotten signature',
};

export const sampleWithFullData: IResidence = {
  id: 24979,
  idres: 'whereas inquisitively',
  ilot: 'surge',
  localisation: 'including psst bony',
  observation: 'whether',
  quartier: 'pro promise off',
  ville: 'unnaturally happily fatally',
};

export const sampleWithNewData: NewResidence = {
  idres: 'chromakey via underplay',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
