import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import UtilidateurResolve from './route/utilidateur-routing-resolve.service';

const utilidateurRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/utilidateur.component').then(m => m.UtilidateurComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/utilidateur-detail.component').then(m => m.UtilidateurDetailComponent),
    resolve: {
      utilidateur: UtilidateurResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/utilidateur-update.component').then(m => m.UtilidateurUpdateComponent),
    resolve: {
      utilidateur: UtilidateurResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/utilidateur-update.component').then(m => m.UtilidateurUpdateComponent),
    resolve: {
      utilidateur: UtilidateurResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default utilidateurRoute;
