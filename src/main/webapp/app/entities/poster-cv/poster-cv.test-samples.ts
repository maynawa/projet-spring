import { IPosterCv, NewPosterCv } from './poster-cv.model';

export const sampleWithRequiredData: IPosterCv = {
  id: 25254,
  cv: 'partenaire équipe',
};

export const sampleWithPartialData: IPosterCv = {
  id: 4710,
  cv: 'plus enlever frotter',
};

export const sampleWithFullData: IPosterCv = {
  id: 5699,
  cv: 'de manière à ce que ouille porte-parole',
  lettreMotivation: 'hormis rédaction',
};

export const sampleWithNewData: NewPosterCv = {
  cv: 'aïe beaucoup',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
