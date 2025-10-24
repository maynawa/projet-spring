import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IDomaine } from 'app/entities/domaine/domaine.model';
import { DomaineService } from 'app/entities/domaine/service/domaine.service';
import { ICandidat } from 'app/entities/candidat/candidat.model';
import { CandidatService } from 'app/entities/candidat/service/candidat.service';
import { PosterCvService } from '../service/poster-cv.service';
import { IPosterCv } from '../poster-cv.model';
import { PosterCvFormGroup, PosterCvFormService } from './poster-cv-form.service';

@Component({
  selector: 'jhi-poster-cv-update',
  templateUrl: './poster-cv-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class PosterCvUpdateComponent implements OnInit {
  isSaving = false;
  posterCv: IPosterCv | null = null;

  domainesSharedCollection: IDomaine[] = [];
  candidatsSharedCollection: ICandidat[] = [];

  protected posterCvService = inject(PosterCvService);
  protected posterCvFormService = inject(PosterCvFormService);
  protected domaineService = inject(DomaineService);
  protected candidatService = inject(CandidatService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: PosterCvFormGroup = this.posterCvFormService.createPosterCvFormGroup();

  compareDomaine = (o1: IDomaine | null, o2: IDomaine | null): boolean => this.domaineService.compareDomaine(o1, o2);

  compareCandidat = (o1: ICandidat | null, o2: ICandidat | null): boolean => this.candidatService.compareCandidat(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ posterCv }) => {
      this.posterCv = posterCv;
      if (posterCv) {
        this.updateForm(posterCv);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const posterCv = this.posterCvFormService.getPosterCv(this.editForm);
    if (posterCv.id !== null) {
      this.subscribeToSaveResponse(this.posterCvService.update(posterCv));
    } else {
      this.subscribeToSaveResponse(this.posterCvService.create(posterCv));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IPosterCv>>): void {
    result.pipe(finalize(() => this.onSaveFinalize())).subscribe({
      next: () => this.onSaveSuccess(),
      error: () => this.onSaveError(),
    });
  }

  protected onSaveSuccess(): void {
    this.previousState();
  }

  protected onSaveError(): void {
    // Api for inheritance.
  }

  protected onSaveFinalize(): void {
    this.isSaving = false;
  }

  protected updateForm(posterCv: IPosterCv): void {
    this.posterCv = posterCv;
    this.posterCvFormService.resetForm(this.editForm, posterCv);

    this.domainesSharedCollection = this.domaineService.addDomaineToCollectionIfMissing<IDomaine>(
      this.domainesSharedCollection,
      posterCv.domaine,
    );
    this.candidatsSharedCollection = this.candidatService.addCandidatToCollectionIfMissing<ICandidat>(
      this.candidatsSharedCollection,
      posterCv.candidat,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.domaineService
      .query()
      .pipe(map((res: HttpResponse<IDomaine[]>) => res.body ?? []))
      .pipe(map((domaines: IDomaine[]) => this.domaineService.addDomaineToCollectionIfMissing<IDomaine>(domaines, this.posterCv?.domaine)))
      .subscribe((domaines: IDomaine[]) => (this.domainesSharedCollection = domaines));

    this.candidatService
      .query()
      .pipe(map((res: HttpResponse<ICandidat[]>) => res.body ?? []))
      .pipe(
        map((candidats: ICandidat[]) =>
          this.candidatService.addCandidatToCollectionIfMissing<ICandidat>(candidats, this.posterCv?.candidat),
        ),
      )
      .subscribe((candidats: ICandidat[]) => (this.candidatsSharedCollection = candidats));
  }
}
