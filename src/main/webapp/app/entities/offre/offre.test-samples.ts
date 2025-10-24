import dayjs from 'dayjs/esm';

import { IOffre, NewOffre } from './offre.model';

export const sampleWithRequiredData: IOffre = {
  id: 11043,
  titre: 'vouh verger abandonner',
  contrat: 'CDI',
  datePublication: dayjs('2025-08-02'),
  dateExpiration: dayjs('2025-08-03'),
};

export const sampleWithPartialData: IOffre = {
  id: 30762,
  titre: 'vu que atchoum',
  contrat: 'CDI',
  datePublication: dayjs('2025-08-03'),
  dateExpiration: dayjs('2025-08-03'),
};

export const sampleWithFullData: IOffre = {
  id: 14500,
  titre: 'raser vu que bzzz',
  photo: 'spécialiste hebdomadaire',
  contrat: 'CDD',
  niveauEtude: 'BAC',
  datePublication: dayjs('2025-08-02'),
  dateExpiration: dayjs('2025-08-02'),
};

export const sampleWithNewData: NewOffre = {
  titre: 'tellement',
  contrat: 'STAGE',
  datePublication: dayjs('2025-08-03'),
  dateExpiration: dayjs('2025-08-02'),
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
