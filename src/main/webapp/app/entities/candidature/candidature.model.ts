import dayjs from 'dayjs/esm';
import { IOffre } from 'app/entities/offre/offre.model';
import { ICandidat } from 'app/entities/candidat/candidat.model';
import { IEntreprise } from 'app/entities/entreprise/entreprise.model';

export interface ICandidature {
  id: number;
  cv?: string | null;
  lettreMotivation?: string | null;
  dateCandidature?: dayjs.Dayjs | null;
  offre?: Pick<IOffre, 'id'> | null;
  candidat?: Pick<ICandidat, 'id'> | null;
  entreprise?: Pick<IEntreprise, 'id'> | null;
}

export type NewCandidature = Omit<ICandidature, 'id'> & { id: null };
