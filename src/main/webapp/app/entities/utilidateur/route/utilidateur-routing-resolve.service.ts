import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IUtilidateur } from '../utilidateur.model';
import { UtilidateurService } from '../service/utilidateur.service';

const utilidateurResolve = (route: ActivatedRouteSnapshot): Observable<null | IUtilidateur> => {
  const id = route.params.id;
  if (id) {
    return inject(UtilidateurService)
      .find(id)
      .pipe(
        mergeMap((utilidateur: HttpResponse<IUtilidateur>) => {
          if (utilidateur.body) {
            return of(utilidateur.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default utilidateurResolve;
