import { IEntreprise } from 'app/entities/entreprise/entreprise.model';
import { IOffre } from 'app/entities/offre/offre.model';

export interface IDomaine {
  id: number;
  nom?: string | null;
  entreprises?: Pick<IEntreprise, 'id'>[] | null;
  offres?: Pick<IOffre, 'id'>[] | null;
}

export type NewDomaine = Omit<IDomaine, 'id'> & { id: null };
