import { ICandidat, NewCandidat } from './candidat.model';

export const sampleWithRequiredData: ICandidat = {
  id: 18880,
  prenom: 'à demi de façon à ce que responsable',
  nom: 'apparemment à demi mairie',
  telephone: '0239677611',
  email: 'Emeric_Lemoine@gmail.com',
  motDePasse: 'concernant',
  role: 'ENTREPRISE',
};

export const sampleWithPartialData: ICandidat = {
  id: 12666,
  prenom: 'rapide',
  nom: 'de peur que',
  telephone: '+33 346200076',
  email: 'Felix_Remy@yahoo.fr',
  motDePasse: 'bof quand pff',
  role: 'CANDIDAT',
};

export const sampleWithFullData: ICandidat = {
  id: 11710,
  prenom: 'dans la mesure où déjà de sorte que',
  nom: 'antagoniste direction',
  telephone: '0253006277',
  email: 'Jacqueline_Durand@gmail.com',
  motDePasse: 'lorsque',
  role: 'ENTREPRISE',
};

export const sampleWithNewData: NewCandidat = {
  prenom: 'ha ha',
  nom: 'même turquoise fonctionnaire',
  telephone: '0436835725',
  email: 'Angeline14@hotmail.fr',
  motDePasse: 'gestionnaire hôte',
  role: 'CANDIDAT',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
