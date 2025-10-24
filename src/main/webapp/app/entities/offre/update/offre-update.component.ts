import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IEntreprise } from 'app/entities/entreprise/entreprise.model';
import { EntrepriseService } from 'app/entities/entreprise/service/entreprise.service';
import { IDomaine } from 'app/entities/domaine/domaine.model';
import { DomaineService } from 'app/entities/domaine/service/domaine.service';
import { ISecteur } from 'app/entities/secteur/secteur.model';
import { SecteurService } from 'app/entities/secteur/service/secteur.service';
import { TypeContrat } from 'app/entities/enumerations/type-contrat.model';
import { NiveauEtude } from 'app/entities/enumerations/niveau-etude.model';
import { OffreService } from '../service/offre.service';
import { IOffre } from '../offre.model';
import { OffreFormGroup, OffreFormService } from './offre-form.service';

@Component({
  selector: 'jhi-offre-update',
  templateUrl: './offre-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class OffreUpdateComponent implements OnInit {
  isSaving = false;
  offre: IOffre | null = null;
  typeContratValues = Object.keys(TypeContrat);
  niveauEtudeValues = Object.keys(NiveauEtude);

  entreprisesSharedCollection: IEntreprise[] = [];
  domainesSharedCollection: IDomaine[] = [];
  secteursSharedCollection: ISecteur[] = [];

  protected offreService = inject(OffreService);
  protected offreFormService = inject(OffreFormService);
  protected entrepriseService = inject(EntrepriseService);
  protected domaineService = inject(DomaineService);
  protected secteurService = inject(SecteurService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: OffreFormGroup = this.offreFormService.createOffreFormGroup();

  compareEntreprise = (o1: IEntreprise | null, o2: IEntreprise | null): boolean => this.entrepriseService.compareEntreprise(o1, o2);

  compareDomaine = (o1: IDomaine | null, o2: IDomaine | null): boolean => this.domaineService.compareDomaine(o1, o2);

  compareSecteur = (o1: ISecteur | null, o2: ISecteur | null): boolean => this.secteurService.compareSecteur(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ offre }) => {
      this.offre = offre;
      if (offre) {
        this.updateForm(offre);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const offre = this.offreFormService.getOffre(this.editForm);
    if (offre.id !== null) {
      this.subscribeToSaveResponse(this.offreService.update(offre));
    } else {
      this.subscribeToSaveResponse(this.offreService.create(offre));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IOffre>>): void {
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

  protected updateForm(offre: IOffre): void {
    this.offre = offre;
    this.offreFormService.resetForm(this.editForm, offre);

    this.entreprisesSharedCollection = this.entrepriseService.addEntrepriseToCollectionIfMissing<IEntreprise>(
      this.entreprisesSharedCollection,
      offre.entreprise,
    );
    this.domainesSharedCollection = this.domaineService.addDomaineToCollectionIfMissing<IDomaine>(
      this.domainesSharedCollection,
      ...(offre.domaines ?? []),
    );
    this.secteursSharedCollection = this.secteurService.addSecteurToCollectionIfMissing<ISecteur>(
      this.secteursSharedCollection,
      ...(offre.secteurs ?? []),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.entrepriseService
      .query()
      .pipe(map((res: HttpResponse<IEntreprise[]>) => res.body ?? []))
      .pipe(
        map((entreprises: IEntreprise[]) =>
          this.entrepriseService.addEntrepriseToCollectionIfMissing<IEntreprise>(entreprises, this.offre?.entreprise),
        ),
      )
      .subscribe((entreprises: IEntreprise[]) => (this.entreprisesSharedCollection = entreprises));

    this.domaineService
      .query()
      .pipe(map((res: HttpResponse<IDomaine[]>) => res.body ?? []))
      .pipe(
        map((domaines: IDomaine[]) =>
          this.domaineService.addDomaineToCollectionIfMissing<IDomaine>(domaines, ...(this.offre?.domaines ?? [])),
        ),
      )
      .subscribe((domaines: IDomaine[]) => (this.domainesSharedCollection = domaines));

    this.secteurService
      .query()
      .pipe(map((res: HttpResponse<ISecteur[]>) => res.body ?? []))
      .pipe(
        map((secteurs: ISecteur[]) =>
          this.secteurService.addSecteurToCollectionIfMissing<ISecteur>(secteurs, ...(this.offre?.secteurs ?? [])),
        ),
      )
      .subscribe((secteurs: ISecteur[]) => (this.secteursSharedCollection = secteurs));
  }
}
