import { Routes } from '@angular/router';

const routes: Routes = [
  {
    path: 'authority',
    data: { pageTitle: 'smahouseApp.adminAuthority.home.title' },
    loadChildren: () => import('./admin/authority/authority.routes'),
  },
  {
    path: 'administrateur',
    data: { pageTitle: 'smahouseApp.administrateur.home.title' },
    loadChildren: () => import('./administrateur/administrateur.routes'),
  },
  {
    path: 'annee',
    data: { pageTitle: 'smahouseApp.annee.home.title' },
    loadChildren: () => import('./annee/annee.routes'),
  },
  {
    path: 'appartement',
    data: { pageTitle: 'smahouseApp.appartement.home.title' },
    loadChildren: () => import('./appartement/appartement.routes'),
  },
  {
    path: 'locataire',
    data: { pageTitle: 'smahouseApp.locataire.home.title' },
    loadChildren: () => import('./locataire/locataire.routes'),
  },
  {
    path: 'moi',
    data: { pageTitle: 'smahouseApp.moi.home.title' },
    loadChildren: () => import('./moi/moi.routes'),
  },
  {
    path: 'proprietaire',
    data: { pageTitle: 'smahouseApp.proprietaire.home.title' },
    loadChildren: () => import('./proprietaire/proprietaire.routes'),
  },
  {
    path: 'reglement',
    data: { pageTitle: 'smahouseApp.reglement.home.title' },
    loadChildren: () => import('./reglement/reglement.routes'),
  },
  {
    path: 'residence',
    data: { pageTitle: 'smahouseApp.residence.home.title' },
    loadChildren: () => import('./residence/residence.routes'),
  },
  {
    path: 'utilidateur',
    data: { pageTitle: 'smahouseApp.utilidateur.home.title' },
    loadChildren: () => import('./utilidateur/utilidateur.routes'),
  },
  /* jhipster-needle-add-entity-route - JHipster will add entity modules routes here */
];

export default routes;
