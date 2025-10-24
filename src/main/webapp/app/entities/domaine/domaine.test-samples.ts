import { IDomaine, NewDomaine } from './domaine.model';

export const sampleWithRequiredData: IDomaine = {
  id: 4899,
  nom: 'hebdomadaire',
};

export const sampleWithPartialData: IDomaine = {
  id: 12693,
  nom: 'collègue proche de',
};

export const sampleWithFullData: IDomaine = {
  id: 3417,
  nom: 'marcher',
};

export const sampleWithNewData: NewDomaine = {
  nom: 'ensemble porte-parole',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
