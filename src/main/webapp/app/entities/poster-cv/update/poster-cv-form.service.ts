import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IPosterCv, NewPosterCv } from '../poster-cv.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IPosterCv for edit and NewPosterCvFormGroupInput for create.
 */
type PosterCvFormGroupInput = IPosterCv | PartialWithRequiredKeyOf<NewPosterCv>;

type PosterCvFormDefaults = Pick<NewPosterCv, 'id'>;

type PosterCvFormGroupContent = {
  id: FormControl<IPosterCv['id'] | NewPosterCv['id']>;
  cv: FormControl<IPosterCv['cv']>;
  lettreMotivation: FormControl<IPosterCv['lettreMotivation']>;
  domaine: FormControl<IPosterCv['domaine']>;
  candidat: FormControl<IPosterCv['candidat']>;
};

export type PosterCvFormGroup = FormGroup<PosterCvFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class PosterCvFormService {
  createPosterCvFormGroup(posterCv: PosterCvFormGroupInput = { id: null }): PosterCvFormGroup {
    const posterCvRawValue = {
      ...this.getFormDefaults(),
      ...posterCv,
    };
    return new FormGroup<PosterCvFormGroupContent>({
      id: new FormControl(
        { value: posterCvRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      cv: new FormControl(posterCvRawValue.cv, {
        validators: [Validators.required],
      }),
      lettreMotivation: new FormControl(posterCvRawValue.lettreMotivation),
      domaine: new FormControl(posterCvRawValue.domaine, {
        validators: [Validators.required],
      }),
      candidat: new FormControl(posterCvRawValue.candidat, {
        validators: [Validators.required],
      }),
    });
  }

  getPosterCv(form: PosterCvFormGroup): IPosterCv | NewPosterCv {
    return form.getRawValue() as IPosterCv | NewPosterCv;
  }

  resetForm(form: PosterCvFormGroup, posterCv: PosterCvFormGroupInput): void {
    const posterCvRawValue = { ...this.getFormDefaults(), ...posterCv };
    form.reset(
      {
        ...posterCvRawValue,
        id: { value: posterCvRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): PosterCvFormDefaults {
    return {
      id: null,
    };
  }
}
