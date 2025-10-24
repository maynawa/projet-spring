import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IEntreprise } from 'app/entities/entreprise/entreprise.model';
import { EntrepriseService } from 'app/entities/entreprise/service/entreprise.service';
import { IOffre } from 'app/entities/offre/offre.model';
import { OffreService } from 'app/entities/offre/service/offre.service';
import { DomaineService } from '../service/domaine.service';
import { IDomaine } from '../domaine.model';
import { DomaineFormGroup, DomaineFormService } from './domaine-form.service';

@Component({
  selector: 'jhi-domaine-update',
  templateUrl: './domaine-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class DomaineUpdateComponent implements OnInit {
  isSaving = false;
  domaine: IDomaine | null = null;

  entreprisesSharedCollection: IEntreprise[] = [];
  offresSharedCollection: IOffre[] = [];

  protected domaineService = inject(DomaineService);
  protected domaineFormService = inject(DomaineFormService);
  protected entrepriseService = inject(EntrepriseService);
  protected offreService = inject(OffreService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: DomaineFormGroup = this.domaineFormService.createDomaineFormGroup();

  compareEntreprise = (o1: IEntreprise | null, o2: IEntreprise | null): boolean => this.entrepriseService.compareEntreprise(o1, o2);

  compareOffre = (o1: IOffre | null, o2: IOffre | null): boolean => this.offreService.compareOffre(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ domaine }) => {
      this.domaine = domaine;
      if (domaine) {
        this.updateForm(domaine);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const domaine = this.domaineFormService.getDomaine(this.editForm);
    if (domaine.id !== null) {
      this.subscribeToSaveResponse(this.domaineService.update(domaine));
    } else {
      this.subscribeToSaveResponse(this.domaineService.create(domaine));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IDomaine>>): void {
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

  protected updateForm(domaine: IDomaine): void {
    this.domaine = domaine;
    this.domaineFormService.resetForm(this.editForm, domaine);

    this.entreprisesSharedCollection = this.entrepriseService.addEntrepriseToCollectionIfMissing<IEntreprise>(
      this.entreprisesSharedCollection,
      ...(domaine.entreprises ?? []),
    );
    this.offresSharedCollection = this.offreService.addOffreToCollectionIfMissing<IOffre>(
      this.offresSharedCollection,
      ...(domaine.offres ?? []),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.entrepriseService
      .query()
      .pipe(map((res: HttpResponse<IEntreprise[]>) => res.body ?? []))
      .pipe(
        map((entreprises: IEntreprise[]) =>
          this.entrepriseService.addEntrepriseToCollectionIfMissing<IEntreprise>(entreprises, ...(this.domaine?.entreprises ?? [])),
        ),
      )
      .subscribe((entreprises: IEntreprise[]) => (this.entreprisesSharedCollection = entreprises));

    this.offreService
      .query()
      .pipe(map((res: HttpResponse<IOffre[]>) => res.body ?? []))
      .pipe(map((offres: IOffre[]) => this.offreService.addOffreToCollectionIfMissing<IOffre>(offres, ...(this.domaine?.offres ?? []))))
      .subscribe((offres: IOffre[]) => (this.offresSharedCollection = offres));
  }
}
