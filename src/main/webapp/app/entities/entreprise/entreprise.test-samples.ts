import { IEntreprise, NewEntreprise } from './entreprise.model';

export const sampleWithRequiredData: IEntreprise = {
  id: 31509,
  nom: 'après-demain rédaction',
  adresse: 'loin dessus atchoum',
  region: 'hors de',
  email: 'Celestin_Julien97@gmail.com',
  motDePasse: 'du fait que',
  role: 'ENTREPRISE',
};

export const sampleWithPartialData: IEntreprise = {
  id: 18853,
  nom: 'population du Québec personnel professionnel de manière à ce que',
  adresse: 'ouch',
  region: 'commissionnaire vanter',
  email: 'Athenais.Leroux@gmail.com',
  motDePasse: 'lors marron autrement',
  role: 'ADMIN',
};

export const sampleWithFullData: IEntreprise = {
  id: 20837,
  nom: 'devoir proche de avant que',
  adresse: 'personnel outre foule',
  region: 'à défaut de assigner terne',
  email: 'Roger_Dumont82@gmail.com',
  motDePasse: 'préparer',
  role: 'ENTREPRISE',
};

export const sampleWithNewData: NewEntreprise = {
  nom: 'vu que tant',
  adresse: 'dorénavant',
  region: "direction à l'encontre de",
  email: 'Valere.Dasilva25@hotmail.fr',
  motDePasse: 'au cas où concentrer',
  role: 'ADMIN',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
