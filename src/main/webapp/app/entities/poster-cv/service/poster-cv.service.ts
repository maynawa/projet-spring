import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IPosterCv, NewPosterCv } from '../poster-cv.model';

export type PartialUpdatePosterCv = Partial<IPosterCv> & Pick<IPosterCv, 'id'>;

export type EntityResponseType = HttpResponse<IPosterCv>;
export type EntityArrayResponseType = HttpResponse<IPosterCv[]>;

@Injectable({ providedIn: 'root' })
export class PosterCvService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/poster-cvs');

  create(posterCv: NewPosterCv): Observable<EntityResponseType> {
    return this.http.post<IPosterCv>(this.resourceUrl, posterCv, { observe: 'response' });
  }

  update(posterCv: IPosterCv): Observable<EntityResponseType> {
    return this.http.put<IPosterCv>(`${this.resourceUrl}/${this.getPosterCvIdentifier(posterCv)}`, posterCv, { observe: 'response' });
  }

  partialUpdate(posterCv: PartialUpdatePosterCv): Observable<EntityResponseType> {
    return this.http.patch<IPosterCv>(`${this.resourceUrl}/${this.getPosterCvIdentifier(posterCv)}`, posterCv, { observe: 'response' });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IPosterCv>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IPosterCv[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getPosterCvIdentifier(posterCv: Pick<IPosterCv, 'id'>): number {
    return posterCv.id;
  }

  comparePosterCv(o1: Pick<IPosterCv, 'id'> | null, o2: Pick<IPosterCv, 'id'> | null): boolean {
    return o1 && o2 ? this.getPosterCvIdentifier(o1) === this.getPosterCvIdentifier(o2) : o1 === o2;
  }

  addPosterCvToCollectionIfMissing<Type extends Pick<IPosterCv, 'id'>>(
    posterCvCollection: Type[],
    ...posterCvsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const posterCvs: Type[] = posterCvsToCheck.filter(isPresent);
    if (posterCvs.length > 0) {
      const posterCvCollectionIdentifiers = posterCvCollection.map(posterCvItem => this.getPosterCvIdentifier(posterCvItem));
      const posterCvsToAdd = posterCvs.filter(posterCvItem => {
        const posterCvIdentifier = this.getPosterCvIdentifier(posterCvItem);
        if (posterCvCollectionIdentifiers.includes(posterCvIdentifier)) {
          return false;
        }
        posterCvCollectionIdentifiers.push(posterCvIdentifier);
        return true;
      });
      return [...posterCvsToAdd, ...posterCvCollection];
    }
    return posterCvCollection;
  }
}
