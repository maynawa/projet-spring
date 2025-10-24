import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import PosterCvResolve from './route/poster-cv-routing-resolve.service';

const posterCvRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/poster-cv.component').then(m => m.PosterCvComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/poster-cv-detail.component').then(m => m.PosterCvDetailComponent),
    resolve: {
      posterCv: PosterCvResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/poster-cv-update.component').then(m => m.PosterCvUpdateComponent),
    resolve: {
      posterCv: PosterCvResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/poster-cv-update.component').then(m => m.PosterCvUpdateComponent),
    resolve: {
      posterCv: PosterCvResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default posterCvRoute;
