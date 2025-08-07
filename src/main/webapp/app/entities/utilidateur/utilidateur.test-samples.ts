import dayjs from 'dayjs/esm';

import { IUtilidateur, NewUtilidateur } from './utilidateur.model';

export const sampleWithRequiredData: IUtilidateur = {
  id: 8254,
  iduser: 'bowed unto wisely',
  login: 'clinch oh',
  role: 'ADMIN',
};

export const sampleWithPartialData: IUtilidateur = {
  id: 25544,
  iduser: 'key psst and',
  login: 'abaft adumbrate bewail',
  nom: 'than only elevator',
  motdepasse: 'until',
  pwd: 'yuck',
  role: 'USER',
};

export const sampleWithFullData: IUtilidateur = {
  id: 2547,
  iduser: 'openly',
  login: 'till',
  nom: 'but until carouse',
  prenom: 'redact vivaciously',
  dateDeNaissance: dayjs('2025-08-07T04:21'),
  motdepasse: 'importance zowie',
  email: 'Romaine73@hotmail.com',
  photo: 'what',
  pwd: 'between mobility',
  role: 'ADMIN',
};

export const sampleWithNewData: NewUtilidateur = {
  iduser: 'motionless',
  login: 'toward',
  role: 'USER',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
