import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { ISecteur, NewSecteur } from '../secteur.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ISecteur for edit and NewSecteurFormGroupInput for create.
 */
type SecteurFormGroupInput = ISecteur | PartialWithRequiredKeyOf<NewSecteur>;

type SecteurFormDefaults = Pick<NewSecteur, 'id' | 'entreprises' | 'offres'>;

type SecteurFormGroupContent = {
  id: FormControl<ISecteur['id'] | NewSecteur['id']>;
  nom: FormControl<ISecteur['nom']>;
  entreprises: FormControl<ISecteur['entreprises']>;
  offres: FormControl<ISecteur['offres']>;
};

export type SecteurFormGroup = FormGroup<SecteurFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class SecteurFormService {
  createSecteurFormGroup(secteur: SecteurFormGroupInput = { id: null }): SecteurFormGroup {
    const secteurRawValue = {
      ...this.getFormDefaults(),
      ...secteur,
    };
    return new FormGroup<SecteurFormGroupContent>({
      id: new FormControl(
        { value: secteurRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      nom: new FormControl(secteurRawValue.nom, {
        validators: [Validators.required],
      }),
      entreprises: new FormControl(secteurRawValue.entreprises ?? []),
      offres: new FormControl(secteurRawValue.offres ?? []),
    });
  }

  getSecteur(form: SecteurFormGroup): ISecteur | NewSecteur {
    return form.getRawValue() as ISecteur | NewSecteur;
  }

  resetForm(form: SecteurFormGroup, secteur: SecteurFormGroupInput): void {
    const secteurRawValue = { ...this.getFormDefaults(), ...secteur };
    form.reset(
      {
        ...secteurRawValue,
        id: { value: secteurRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): SecteurFormDefaults {
    return {
      id: null,
      entreprises: [],
      offres: [],
    };
  }
}
