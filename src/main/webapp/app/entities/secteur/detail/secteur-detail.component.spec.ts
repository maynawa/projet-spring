import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { SecteurDetailComponent } from './secteur-detail.component';

describe('Secteur Management Detail Component', () => {
  let comp: SecteurDetailComponent;
  let fixture: ComponentFixture<SecteurDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SecteurDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./secteur-detail.component').then(m => m.SecteurDetailComponent),
              resolve: { secteur: () => of({ id: 24940 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(SecteurDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(SecteurDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load secteur on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', SecteurDetailComponent);

      // THEN
      expect(instance.secteur()).toEqual(expect.objectContaining({ id: 24940 }));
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
