import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { ICandidature, NewCandidature } from '../candidature.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ICandidature for edit and NewCandidatureFormGroupInput for create.
 */
type CandidatureFormGroupInput = ICandidature | PartialWithRequiredKeyOf<NewCandidature>;

type CandidatureFormDefaults = Pick<NewCandidature, 'id'>;

type CandidatureFormGroupContent = {
  id: FormControl<ICandidature['id'] | NewCandidature['id']>;
  cv: FormControl<ICandidature['cv']>;
  lettreMotivation: FormControl<ICandidature['lettreMotivation']>;
  dateCandidature: FormControl<ICandidature['dateCandidature']>;
  offre: FormControl<ICandidature['offre']>;
  candidat: FormControl<ICandidature['candidat']>;
  entreprise: FormControl<ICandidature['entreprise']>;
};

export type CandidatureFormGroup = FormGroup<CandidatureFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class CandidatureFormService {
  createCandidatureFormGroup(candidature: CandidatureFormGroupInput = { id: null }): CandidatureFormGroup {
    const candidatureRawValue = {
      ...this.getFormDefaults(),
      ...candidature,
    };
    return new FormGroup<CandidatureFormGroupContent>({
      id: new FormControl(
        { value: candidatureRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      cv: new FormControl(candidatureRawValue.cv, {
        validators: [Validators.required],
      }),
      lettreMotivation: new FormControl(candidatureRawValue.lettreMotivation),
      dateCandidature: new FormControl(candidatureRawValue.dateCandidature),
      offre: new FormControl(candidatureRawValue.offre, {
        validators: [Validators.required],
      }),
      candidat: new FormControl(candidatureRawValue.candidat, {
        validators: [Validators.required],
      }),
      entreprise: new FormControl(candidatureRawValue.entreprise, {
        validators: [Validators.required],
      }),
    });
  }

  getCandidature(form: CandidatureFormGroup): ICandidature | NewCandidature {
    return form.getRawValue() as ICandidature | NewCandidature;
  }

  resetForm(form: CandidatureFormGroup, candidature: CandidatureFormGroupInput): void {
    const candidatureRawValue = { ...this.getFormDefaults(), ...candidature };
    form.reset(
      {
        ...candidatureRawValue,
        id: { value: candidatureRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): CandidatureFormDefaults {
    return {
      id: null,
    };
  }
}
