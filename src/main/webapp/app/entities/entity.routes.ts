import { Routes } from '@angular/router';

const routes: Routes = [
  {
    path: 'authority',
    data: { pageTitle: 'employmentApp.adminAuthority.home.title' },
    loadChildren: () => import('./admin/authority/authority.routes'),
  },
  {
    path: 'candidat',
    data: { pageTitle: 'employmentApp.candidat.home.title' },
    loadChildren: () => import('./candidat/candidat.routes'),
  },
  {
    path: 'entreprise',
    data: { pageTitle: 'employmentApp.entreprise.home.title' },
    loadChildren: () => import('./entreprise/entreprise.routes'),
  },
  {
    path: 'secteur',
    data: { pageTitle: 'employmentApp.secteur.home.title' },
    loadChildren: () => import('./secteur/secteur.routes'),
  },
  {
    path: 'domaine',
    data: { pageTitle: 'employmentApp.domaine.home.title' },
    loadChildren: () => import('./domaine/domaine.routes'),
  },
  {
    path: 'offre',
    data: { pageTitle: 'employmentApp.offre.home.title' },
    loadChildren: () => import('./offre/offre.routes'),
  },
  {
    path: 'poster-cv',
    data: { pageTitle: 'employmentApp.posterCv.home.title' },
    loadChildren: () => import('./poster-cv/poster-cv.routes'),
  },
  {
    path: 'candidature',
    data: { pageTitle: 'employmentApp.candidature.home.title' },
    loadChildren: () => import('./candidature/candidature.routes'),
  },
  /* jhipster-needle-add-entity-route - JHipster will add entity modules routes here */
];

export default routes;
