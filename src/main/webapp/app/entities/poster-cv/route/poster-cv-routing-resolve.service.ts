import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IPosterCv } from '../poster-cv.model';
import { PosterCvService } from '../service/poster-cv.service';

const posterCvResolve = (route: ActivatedRouteSnapshot): Observable<null | IPosterCv> => {
  const id = route.params.id;
  if (id) {
    return inject(PosterCvService)
      .find(id)
      .pipe(
        mergeMap((posterCv: HttpResponse<IPosterCv>) => {
          if (posterCv.body) {
            return of(posterCv.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default posterCvResolve;
