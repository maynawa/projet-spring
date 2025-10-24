import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { ISecteur } from '../secteur.model';
import { SecteurService } from '../service/secteur.service';

const secteurResolve = (route: ActivatedRouteSnapshot): Observable<null | ISecteur> => {
  const id = route.params.id;
  if (id) {
    return inject(SecteurService)
      .find(id)
      .pipe(
        mergeMap((secteur: HttpResponse<ISecteur>) => {
          if (secteur.body) {
            return of(secteur.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default secteurResolve;
