import { IEntreprise } from 'app/entities/entreprise/entreprise.model';
import { IOffre } from 'app/entities/offre/offre.model';

export interface ISecteur {
  id: number;
  nom?: string | null;
  entreprises?: Pick<IEntreprise, 'id'>[] | null;
  offres?: Pick<IOffre, 'id'>[] | null;
}

export type NewSecteur = Omit<ISecteur, 'id'> & { id: null };
