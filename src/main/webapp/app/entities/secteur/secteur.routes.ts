import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import SecteurResolve from './route/secteur-routing-resolve.service';

const secteurRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/secteur.component').then(m => m.SecteurComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/secteur-detail.component').then(m => m.SecteurDetailComponent),
    resolve: {
      secteur: SecteurResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/secteur-update.component').then(m => m.SecteurUpdateComponent),
    resolve: {
      secteur: SecteurResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/secteur-update.component').then(m => m.SecteurUpdateComponent),
    resolve: {
      secteur: SecteurResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default secteurRoute;
