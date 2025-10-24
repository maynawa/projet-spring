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
import { SecteurService } from '../service/secteur.service';
import { ISecteur } from '../secteur.model';
import { SecteurFormGroup, SecteurFormService } from './secteur-form.service';

@Component({
  selector: 'jhi-secteur-update',
  templateUrl: './secteur-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class SecteurUpdateComponent implements OnInit {
  isSaving = false;
  secteur: ISecteur | null = null;

  entreprisesSharedCollection: IEntreprise[] = [];
  offresSharedCollection: IOffre[] = [];

  protected secteurService = inject(SecteurService);
  protected secteurFormService = inject(SecteurFormService);
  protected entrepriseService = inject(EntrepriseService);
  protected offreService = inject(OffreService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: SecteurFormGroup = this.secteurFormService.createSecteurFormGroup();

  compareEntreprise = (o1: IEntreprise | null, o2: IEntreprise | null): boolean => this.entrepriseService.compareEntreprise(o1, o2);

  compareOffre = (o1: IOffre | null, o2: IOffre | null): boolean => this.offreService.compareOffre(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ secteur }) => {
      this.secteur = secteur;
      if (secteur) {
        this.updateForm(secteur);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const secteur = this.secteurFormService.getSecteur(this.editForm);
    if (secteur.id !== null) {
      this.subscribeToSaveResponse(this.secteurService.update(secteur));
    } else {
      this.subscribeToSaveResponse(this.secteurService.create(secteur));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<ISecteur>>): void {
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

  protected updateForm(secteur: ISecteur): void {
    this.secteur = secteur;
    this.secteurFormService.resetForm(this.editForm, secteur);

    this.entreprisesSharedCollection = this.entrepriseService.addEntrepriseToCollectionIfMissing<IEntreprise>(
      this.entreprisesSharedCollection,
      ...(secteur.entreprises ?? []),
    );
    this.offresSharedCollection = this.offreService.addOffreToCollectionIfMissing<IOffre>(
      this.offresSharedCollection,
      ...(secteur.offres ?? []),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.entrepriseService
      .query()
      .pipe(map((res: HttpResponse<IEntreprise[]>) => res.body ?? []))
      .pipe(
        map((entreprises: IEntreprise[]) =>
          this.entrepriseService.addEntrepriseToCollectionIfMissing<IEntreprise>(entreprises, ...(this.secteur?.entreprises ?? [])),
        ),
      )
      .subscribe((entreprises: IEntreprise[]) => (this.entreprisesSharedCollection = entreprises));

    this.offreService
      .query()
      .pipe(map((res: HttpResponse<IOffre[]>) => res.body ?? []))
      .pipe(map((offres: IOffre[]) => this.offreService.addOffreToCollectionIfMissing<IOffre>(offres, ...(this.secteur?.offres ?? []))))
      .subscribe((offres: IOffre[]) => (this.offresSharedCollection = offres));
  }
}
