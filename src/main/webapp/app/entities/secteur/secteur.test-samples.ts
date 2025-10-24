import { ISecteur, NewSecteur } from './secteur.model';

export const sampleWithRequiredData: ISecteur = {
  id: 6225,
  nom: 'du fait que',
};

export const sampleWithPartialData: ISecteur = {
  id: 23709,
  nom: 'résulter jeune enfant',
};

export const sampleWithFullData: ISecteur = {
  id: 487,
  nom: 'déjà commis',
};

export const sampleWithNewData: NewSecteur = {
  nom: 'magnifique près',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
