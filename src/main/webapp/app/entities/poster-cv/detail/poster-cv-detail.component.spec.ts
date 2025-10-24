import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { PosterCvDetailComponent } from './poster-cv-detail.component';

describe('PosterCv Management Detail Component', () => {
  let comp: PosterCvDetailComponent;
  let fixture: ComponentFixture<PosterCvDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [PosterCvDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./poster-cv-detail.component').then(m => m.PosterCvDetailComponent),
              resolve: { posterCv: () => of({ id: 5519 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(PosterCvDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(PosterCvDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load posterCv on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', PosterCvDetailComponent);

      // THEN
      expect(instance.posterCv()).toEqual(expect.objectContaining({ id: 5519 }));
    });
  });

  describe('PreviousState', () => {
    it('should navigate to previous state', () => {
      jest.spyOn(window.history, 'back');
      comp.previousState();
      expect(window.history.back).toHaveBeenCalled();
    });
  });
});
