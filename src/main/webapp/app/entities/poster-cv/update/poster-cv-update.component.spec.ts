import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IDomaine } from 'app/entities/domaine/domaine.model';
import { DomaineService } from 'app/entities/domaine/service/domaine.service';
import { ICandidat } from 'app/entities/candidat/candidat.model';
import { CandidatService } from 'app/entities/candidat/service/candidat.service';
import { IPosterCv } from '../poster-cv.model';
import { PosterCvService } from '../service/poster-cv.service';
import { PosterCvFormService } from './poster-cv-form.service';

import { PosterCvUpdateComponent } from './poster-cv-update.component';

describe('PosterCv Management Update Component', () => {
  let comp: PosterCvUpdateComponent;
  let fixture: ComponentFixture<PosterCvUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let posterCvFormService: PosterCvFormService;
  let posterCvService: PosterCvService;
  let domaineService: DomaineService;
  let candidatService: CandidatService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [PosterCvUpdateComponent],
      providers: [
        provideHttpClient(),
        FormBuilder,
        {
          provide: ActivatedRoute,
          useValue: {
            params: from([{}]),
          },
        },
      ],
    })
      .overrideTemplate(PosterCvUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(PosterCvUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    posterCvFormService = TestBed.inject(PosterCvFormService);
    posterCvService = TestBed.inject(PosterCvService);
    domaineService = TestBed.inject(DomaineService);
    candidatService = TestBed.inject(CandidatService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Domaine query and add missing value', () => {
      const posterCv: IPosterCv = { id: 4772 };
      const domaine: IDomaine = { id: 14497 };
      posterCv.domaine = domaine;

      const domaineCollection: IDomaine[] = [{ id: 14497 }];
      jest.spyOn(domaineService, 'query').mockReturnValue(of(new HttpResponse({ body: domaineCollection })));
      const additionalDomaines = [domaine];
      const expectedCollection: IDomaine[] = [...additionalDomaines, ...domaineCollection];
      jest.spyOn(domaineService, 'addDomaineToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ posterCv });
      comp.ngOnInit();

      expect(domaineService.query).toHaveBeenCalled();
      expect(domaineService.addDomaineToCollectionIfMissing).toHaveBeenCalledWith(
        domaineCollection,
        ...additionalDomaines.map(expect.objectContaining),
      );
      expect(comp.domainesSharedCollection).toEqual(expectedCollection);
    });

    it('should call Candidat query and add missing value', () => {
      const posterCv: IPosterCv = { id: 4772 };
      const candidat: ICandidat = { id: 29649 };
      posterCv.candidat = candidat;

      const candidatCollection: ICandidat[] = [{ id: 29649 }];
      jest.spyOn(candidatService, 'query').mockReturnValue(of(new HttpResponse({ body: candidatCollection })));
      const additionalCandidats = [candidat];
      const expectedCollection: ICandidat[] = [...additionalCandidats, ...candidatCollection];
      jest.spyOn(candidatService, 'addCandidatToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ posterCv });
      comp.ngOnInit();

      expect(candidatService.query).toHaveBeenCalled();
      expect(candidatService.addCandidatToCollectionIfMissing).toHaveBeenCalledWith(
        candidatCollection,
        ...additionalCandidats.map(expect.objectContaining),
      );
      expect(comp.candidatsSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const posterCv: IPosterCv = { id: 4772 };
      const domaine: IDomaine = { id: 14497 };
      posterCv.domaine = domaine;
      const candidat: ICandidat = { id: 29649 };
      posterCv.candidat = candidat;

      activatedRoute.data = of({ posterCv });
      comp.ngOnInit();

      expect(comp.domainesSharedCollection).toContainEqual(domaine);
      expect(comp.candidatsSharedCollection).toContainEqual(candidat);
      expect(comp.posterCv).toEqual(posterCv);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IPosterCv>>();
      const posterCv = { id: 5519 };
      jest.spyOn(posterCvFormService, 'getPosterCv').mockReturnValue(posterCv);
      jest.spyOn(posterCvService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ posterCv });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: posterCv }));
      saveSubject.complete();

      // THEN
      expect(posterCvFormService.getPosterCv).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(posterCvService.update).toHaveBeenCalledWith(expect.objectContaining(posterCv));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IPosterCv>>();
      const posterCv = { id: 5519 };
      jest.spyOn(posterCvFormService, 'getPosterCv').mockReturnValue({ id: null });
      jest.spyOn(posterCvService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ posterCv: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: posterCv }));
      saveSubject.complete();

      // THEN
      expect(posterCvFormService.getPosterCv).toHaveBeenCalled();
      expect(posterCvService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IPosterCv>>();
      const posterCv = { id: 5519 };
      jest.spyOn(posterCvService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ posterCv });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(posterCvService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareDomaine', () => {
      it('should forward to domaineService', () => {
        const entity = { id: 14497 };
        const entity2 = { id: 24380 };
        jest.spyOn(domaineService, 'compareDomaine');
        comp.compareDomaine(entity, entity2);
        expect(domaineService.compareDomaine).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareCandidat', () => {
      it('should forward to candidatService', () => {
        const entity = { id: 29649 };
        const entity2 = { id: 17830 };
        jest.spyOn(candidatService, 'compareCandidat');
        comp.compareCandidat(entity, entity2);
        expect(candidatService.compareCandidat).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
