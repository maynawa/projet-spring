import dayjs from 'dayjs/esm';
import { IEntreprise } from 'app/entities/entreprise/entreprise.model';
import { IDomaine } from 'app/entities/domaine/domaine.model';
import { ISecteur } from 'app/entities/secteur/secteur.model';
import { TypeContrat } from 'app/entities/enumerations/type-contrat.model';
import { NiveauEtude } from 'app/entities/enumerations/niveau-etude.model';

export interface IOffre {
  id: number;
  titre?: string | null;
  photo?: string | null;
  contrat?: keyof typeof TypeContrat | null;
  niveauEtude?: keyof typeof NiveauEtude | null;
  datePublication?: dayjs.Dayjs | null;
  dateExpiration?: dayjs.Dayjs | null;
  entreprise?: Pick<IEntreprise, 'id'> | null;
  domaines?: Pick<IDomaine, 'id'>[] | null;
  secteurs?: Pick<ISecteur, 'id'>[] | null;
}

export type NewOffre = Omit<IOffre, 'id'> & { id: null };
