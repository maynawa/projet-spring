import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../poster-cv.test-samples';

import { PosterCvFormService } from './poster-cv-form.service';

describe('PosterCv Form Service', () => {
  let service: PosterCvFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(PosterCvFormService);
  });

  describe('Service methods', () => {
    describe('createPosterCvFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createPosterCvFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            cv: expect.any(Object),
            lettreMotivation: expect.any(Object),
            domaine: expect.any(Object),
            candidat: expect.any(Object),
          }),
        );
      });

      it('passing IPosterCv should create a new form with FormGroup', () => {
        const formGroup = service.createPosterCvFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            cv: expect.any(Object),
            lettreMotivation: expect.any(Object),
            domaine: expect.any(Object),
            candidat: expect.any(Object),
          }),
        );
      });
    });

    describe('getPosterCv', () => {
      it('should return NewPosterCv for default PosterCv initial value', () => {
        const formGroup = service.createPosterCvFormGroup(sampleWithNewData);

        const posterCv = service.getPosterCv(formGroup) as any;

        expect(posterCv).toMatchObject(sampleWithNewData);
      });

      it('should return NewPosterCv for empty PosterCv initial value', () => {
        const formGroup = service.createPosterCvFormGroup();

        const posterCv = service.getPosterCv(formGroup) as any;

        expect(posterCv).toMatchObject({});
      });

      it('should return IPosterCv', () => {
        const formGroup = service.createPosterCvFormGroup(sampleWithRequiredData);

        const posterCv = service.getPosterCv(formGroup) as any;

        expect(posterCv).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IPosterCv should not enable id FormControl', () => {
        const formGroup = service.createPosterCvFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewPosterCv should disable id FormControl', () => {
        const formGroup = service.createPosterCvFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
