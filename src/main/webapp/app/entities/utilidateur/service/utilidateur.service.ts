import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable, map } from 'rxjs';

import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IUtilidateur, NewUtilidateur } from '../utilidateur.model';

export type PartialUpdateUtilidateur = Partial<IUtilidateur> & Pick<IUtilidateur, 'id'>;

type RestOf<T extends IUtilidateur | NewUtilidateur> = Omit<T, 'dateDeNaissance'> & {
  dateDeNaissance?: string | null;
};

export type RestUtilidateur = RestOf<IUtilidateur>;

export type NewRestUtilidateur = RestOf<NewUtilidateur>;

export type PartialUpdateRestUtilidateur = RestOf<PartialUpdateUtilidateur>;

export type EntityResponseType = HttpResponse<IUtilidateur>;
export type EntityArrayResponseType = HttpResponse<IUtilidateur[]>;

@Injectable({ providedIn: 'root' })
export class UtilidateurService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/utilidateurs');

  create(utilidateur: NewUtilidateur): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(utilidateur);
    return this.http
      .post<RestUtilidateur>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(utilidateur: IUtilidateur): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(utilidateur);
    return this.http
      .put<RestUtilidateur>(`${this.resourceUrl}/${this.getUtilidateurIdentifier(utilidateur)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(utilidateur: PartialUpdateUtilidateur): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(utilidateur);
    return this.http
      .patch<RestUtilidateur>(`${this.resourceUrl}/${this.getUtilidateurIdentifier(utilidateur)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestUtilidateur>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestUtilidateur[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getUtilidateurIdentifier(utilidateur: Pick<IUtilidateur, 'id'>): number {
    return utilidateur.id;
  }

  compareUtilidateur(o1: Pick<IUtilidateur, 'id'> | null, o2: Pick<IUtilidateur, 'id'> | null): boolean {
    return o1 && o2 ? this.getUtilidateurIdentifier(o1) === this.getUtilidateurIdentifier(o2) : o1 === o2;
  }

  addUtilidateurToCollectionIfMissing<Type extends Pick<IUtilidateur, 'id'>>(
    utilidateurCollection: Type[],
    ...utilidateursToCheck: (Type | null | undefined)[]
  ): Type[] {
    const utilidateurs: Type[] = utilidateursToCheck.filter(isPresent);
    if (utilidateurs.length > 0) {
      const utilidateurCollectionIdentifiers = utilidateurCollection.map(utilidateurItem => this.getUtilidateurIdentifier(utilidateurItem));
      const utilidateursToAdd = utilidateurs.filter(utilidateurItem => {
        const utilidateurIdentifier = this.getUtilidateurIdentifier(utilidateurItem);
        if (utilidateurCollectionIdentifiers.includes(utilidateurIdentifier)) {
          return false;
        }
        utilidateurCollectionIdentifiers.push(utilidateurIdentifier);
        return true;
      });
      return [...utilidateursToAdd, ...utilidateurCollection];
    }
    return utilidateurCollection;
  }

  protected convertDateFromClient<T extends IUtilidateur | NewUtilidateur | PartialUpdateUtilidateur>(utilidateur: T): RestOf<T> {
    return {
      ...utilidateur,
      dateDeNaissance: utilidateur.dateDeNaissance?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restUtilidateur: RestUtilidateur): IUtilidateur {
    return {
      ...restUtilidateur,
      dateDeNaissance: restUtilidateur.dateDeNaissance ? dayjs(restUtilidateur.dateDeNaissance) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestUtilidateur>): HttpResponse<IUtilidateur> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestUtilidateur[]>): HttpResponse<IUtilidateur[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
