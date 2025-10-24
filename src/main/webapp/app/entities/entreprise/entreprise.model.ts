import { IDomaine } from 'app/entities/domaine/domaine.model';
import { ISecteur } from 'app/entities/secteur/secteur.model';
import { Role } from 'app/entities/enumerations/role.model';

export interface IEntreprise {
  id: number;
  nom?: string | null;
  adresse?: string | null;
  region?: string | null;
  email?: string | null;
  motDePasse?: string | null;
  role?: keyof typeof Role | null;
  domaines?: Pick<IDomaine, 'id'>[] | null;
  secteurs?: Pick<ISecteur, 'id'>[] | null;
}

export type NewEntreprise = Omit<IEntreprise, 'id'> & { id: null };
