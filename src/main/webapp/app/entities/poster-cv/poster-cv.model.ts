import { IDomaine } from 'app/entities/domaine/domaine.model';
import { ICandidat } from 'app/entities/candidat/candidat.model';

export interface IPosterCv {
  id: number;
  cv?: string | null;
  lettreMotivation?: string | null;
  domaine?: Pick<IDomaine, 'id'> | null;
  candidat?: Pick<ICandidat, 'id'> | null;
}

export type NewPosterCv = Omit<IPosterCv, 'id'> & { id: null };
