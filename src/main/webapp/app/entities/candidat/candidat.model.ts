import { Role } from 'app/entities/enumerations/role.model';

export interface ICandidat {
  id: number;
  prenom?: string | null;
  nom?: string | null;
  telephone?: string | null;
  email?: string | null;
  motDePasse?: string | null;
  role?: keyof typeof Role | null;
}

export type NewCandidat = Omit<ICandidat, 'id'> & { id: null };
