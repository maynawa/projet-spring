import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IOffre, NewOffre } from '../offre.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IOffre for edit and NewOffreFormGroupInput for create.
 */
type OffreFormGroupInput = IOffre | PartialWithRequiredKeyOf<NewOffre>;

type OffreFormDefaults = Pick<NewOffre, 'id' | 'domaines' | 'secteurs'>;

type OffreFormGroupContent = {
  id: FormControl<IOffre['id'] | NewOffre['id']>;
  titre: FormControl<IOffre['titre']>;
  photo: FormControl<IOffre['photo']>;
  contrat: FormControl<IOffre['contrat']>;
  niveauEtude: FormControl<IOffre['niveauEtude']>;
  datePublication: FormControl<IOffre['datePublication']>;
  dateExpiration: FormControl<IOffre['dateExpiration']>;
  entreprise: FormControl<IOffre['entreprise']>;
  domaines: FormControl<IOffre['domaines']>;
  secteurs: FormControl<IOffre['secteurs']>;
};

export type OffreFormGroup = FormGroup<OffreFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class OffreFormService {
  createOffreFormGroup(offre: OffreFormGroupInput = { id: null }): OffreFormGroup {
    const offreRawValue = {
      ...this.getFormDefaults(),
      ...offre,
    };
    return new FormGroup<OffreFormGroupContent>({
      id: new FormControl(
        { value: offreRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      titre: new FormControl(offreRawValue.titre, {
        validators: [Validators.required],
      }),
      photo: new FormControl(offreRawValue.photo),
      contrat: new FormControl(offreRawValue.contrat, {
        validators: [Validators.required],
      }),
      niveauEtude: new FormControl(offreRawValue.niveauEtude),
      datePublication: new FormControl(offreRawValue.datePublication, {
        validators: [Validators.required],
      }),
      dateExpiration: new FormControl(offreRawValue.dateExpiration, {
        validators: [Validators.required],
      }),
      entreprise: new FormControl(offreRawValue.entreprise, {
        validators: [Validators.required],
      }),
      domaines: new FormControl(offreRawValue.domaines ?? []),
      secteurs: new FormControl(offreRawValue.secteurs ?? []),
    });
  }

  getOffre(form: OffreFormGroup): IOffre | NewOffre {
    return form.getRawValue() as IOffre | NewOffre;
  }

  resetForm(form: OffreFormGroup, offre: OffreFormGroupInput): void {
    const offreRawValue = { ...this.getFormDefaults(), ...offre };
    form.reset(
      {
        ...offreRawValue,
        id: { value: offreRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): OffreFormDefaults {
    return {
      id: null,
      domaines: [],
      secteurs: [],
    };
  }
}
