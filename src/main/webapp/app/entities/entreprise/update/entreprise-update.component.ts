import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IDomaine } from 'app/entities/domaine/domaine.model';
import { DomaineService } from 'app/entities/domaine/service/domaine.service';
import { ISecteur } from 'app/entities/secteur/secteur.model';
import { SecteurService } from 'app/entities/secteur/service/secteur.service';
import { Role } from 'app/entities/enumerations/role.model';
import { EntrepriseService } from '../service/entreprise.service';
import { IEntreprise } from '../entreprise.model';
import { EntrepriseFormGroup, EntrepriseFormService } from './entreprise-form.service';

@Component({
  selector: 'jhi-entreprise-update',
  templateUrl: './entreprise-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class EntrepriseUpdateComponent implements OnInit {
  isSaving = false;
  entreprise: IEntreprise | null = null;
  roleValues = Object.keys(Role);

  domainesSharedCollection: IDomaine[] = [];
  secteursSharedCollection: ISecteur[] = [];

  protected entrepriseService = inject(EntrepriseService);
  protected entrepriseFormService = inject(EntrepriseFormService);
  protected domaineService = inject(DomaineService);
  protected secteurService = inject(SecteurService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: EntrepriseFormGroup = this.entrepriseFormService.createEntrepriseFormGroup();

  compareDomaine = (o1: IDomaine | null, o2: IDomaine | null): boolean => this.domaineService.compareDomaine(o1, o2);

  compareSecteur = (o1: ISecteur | null, o2: ISecteur | null): boolean => this.secteurService.compareSecteur(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ entreprise }) => {
      this.entreprise = entreprise;
      if (entreprise) {
        this.updateForm(entreprise);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const entreprise = this.entrepriseFormService.getEntreprise(this.editForm);
    if (entreprise.id !== null) {
      this.subscribeToSaveResponse(this.entrepriseService.update(entreprise));
    } else {
      this.subscribeToSaveResponse(this.entrepriseService.create(entreprise));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IEntreprise>>): void {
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

  protected updateForm(entreprise: IEntreprise): void {
    this.entreprise = entreprise;
    this.entrepriseFormService.resetForm(this.editForm, entreprise);

    this.domainesSharedCollection = this.domaineService.addDomaineToCollectionIfMissing<IDomaine>(
      this.domainesSharedCollection,
      ...(entreprise.domaines ?? []),
    );
    this.secteursSharedCollection = this.secteurService.addSecteurToCollectionIfMissing<ISecteur>(
      this.secteursSharedCollection,
      ...(entreprise.secteurs ?? []),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.domaineService
      .query()
      .pipe(map((res: HttpResponse<IDomaine[]>) => res.body ?? []))
      .pipe(
        map((domaines: IDomaine[]) =>
          this.domaineService.addDomaineToCollectionIfMissing<IDomaine>(domaines, ...(this.entreprise?.domaines ?? [])),
        ),
      )
      .subscribe((domaines: IDomaine[]) => (this.domainesSharedCollection = domaines));

    this.secteurService
      .query()
      .pipe(map((res: HttpResponse<ISecteur[]>) => res.body ?? []))
      .pipe(
        map((secteurs: ISecteur[]) =>
          this.secteurService.addSecteurToCollectionIfMissing<ISecteur>(secteurs, ...(this.entreprise?.secteurs ?? [])),
        ),
      )
      .subscribe((secteurs: ISecteur[]) => (this.secteursSharedCollection = secteurs));
  }
}
