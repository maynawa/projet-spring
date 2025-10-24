import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import EntrepriseResolve from './route/entreprise-routing-resolve.service';

const entrepriseRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/entreprise.component').then(m => m.EntrepriseComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/entreprise-detail.component').then(m => m.EntrepriseDetailComponent),
    resolve: {
      entreprise: EntrepriseResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/entreprise-update.component').then(m => m.EntrepriseUpdateComponent),
    resolve: {
      entreprise: EntrepriseResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/entreprise-update.component').then(m => m.EntrepriseUpdateComponent),
    resolve: {
      entreprise: EntrepriseResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default entrepriseRoute;
