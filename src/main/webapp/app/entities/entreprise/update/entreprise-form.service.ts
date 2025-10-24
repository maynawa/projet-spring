import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IEntreprise, NewEntreprise } from '../entreprise.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IEntreprise for edit and NewEntrepriseFormGroupInput for create.
 */
type EntrepriseFormGroupInput = IEntreprise | PartialWithRequiredKeyOf<NewEntreprise>;

type EntrepriseFormDefaults = Pick<NewEntreprise, 'id' | 'domaines' | 'secteurs'>;

type EntrepriseFormGroupContent = {
  id: FormControl<IEntreprise['id'] | NewEntreprise['id']>;
  nom: FormControl<IEntreprise['nom']>;
  adresse: FormControl<IEntreprise['adresse']>;
  region: FormControl<IEntreprise['region']>;
  email: FormControl<IEntreprise['email']>;
  motDePasse: FormControl<IEntreprise['motDePasse']>;
  role: FormControl<IEntreprise['role']>;
  domaines: FormControl<IEntreprise['domaines']>;
  secteurs: FormControl<IEntreprise['secteurs']>;
};

export type EntrepriseFormGroup = FormGroup<EntrepriseFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class EntrepriseFormService {
  createEntrepriseFormGroup(entreprise: EntrepriseFormGroupInput = { id: null }): EntrepriseFormGroup {
    const entrepriseRawValue = {
      ...this.getFormDefaults(),
      ...entreprise,
    };
    return new FormGroup<EntrepriseFormGroupContent>({
      id: new FormControl(
        { value: entrepriseRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      nom: new FormControl(entrepriseRawValue.nom, {
        validators: [Validators.required],
      }),
      adresse: new FormControl(entrepriseRawValue.adresse, {
        validators: [Validators.required],
      }),
      region: new FormControl(entrepriseRawValue.region, {
        validators: [Validators.required],
      }),
      email: new FormControl(entrepriseRawValue.email, {
        validators: [Validators.required, Validators.maxLength(191)],
      }),
      motDePasse: new FormControl(entrepriseRawValue.motDePasse, {
        validators: [Validators.required, Validators.maxLength(255)],
      }),
      role: new FormControl(entrepriseRawValue.role, {
        validators: [Validators.required],
      }),
      domaines: new FormControl(entrepriseRawValue.domaines ?? []),
      secteurs: new FormControl(entrepriseRawValue.secteurs ?? []),
    });
  }

  getEntreprise(form: EntrepriseFormGroup): IEntreprise | NewEntreprise {
    return form.getRawValue() as IEntreprise | NewEntreprise;
  }

  resetForm(form: EntrepriseFormGroup, entreprise: EntrepriseFormGroupInput): void {
    const entrepriseRawValue = { ...this.getFormDefaults(), ...entreprise };
    form.reset(
      {
        ...entrepriseRawValue,
        id: { value: entrepriseRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): EntrepriseFormDefaults {
    return {
      id: null,
      domaines: [],
      secteurs: [],
    };
  }
}
