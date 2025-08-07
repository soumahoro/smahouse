import { IAdministrateur, NewAdministrateur } from './administrateur.model';

export const sampleWithRequiredData: IAdministrateur = {
  id: 14874,
  code: 'lightly',
};

export const sampleWithPartialData: IAdministrateur = {
  id: 25501,
  code: 'down',
};

export const sampleWithFullData: IAdministrateur = {
  id: 15432,
  code: 'puppet instructor role',
};

export const sampleWithNewData: NewAdministrateur = {
  code: 'hence',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
