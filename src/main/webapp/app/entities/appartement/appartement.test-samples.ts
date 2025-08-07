import { IAppartement, NewAppartement } from './appartement.model';

export const sampleWithRequiredData: IAppartement = {
  id: 224,
  idapp: 'though',
};

export const sampleWithPartialData: IAppartement = {
  id: 31522,
  idapp: 'criminal functional partridge',
  loyer: 858,
  nbrepieces: 20579,
};

export const sampleWithFullData: IAppartement = {
  id: 15398,
  idapp: 'mechanically whereas pro',
  libelle: 'whisper maintainer bashfully',
  loyer: 24217,
  nbrepieces: 13822,
  taux: 10868,
};

export const sampleWithNewData: NewAppartement = {
  idapp: 'formula carefully',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
