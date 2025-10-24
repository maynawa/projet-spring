import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IEntreprise } from 'app/entities/entreprise/entreprise.model';
import { EntrepriseService } from 'app/entities/entreprise/service/entreprise.service';
import { IOffre } from 'app/entities/offre/offre.model';
import { OffreService } from 'app/entities/offre/service/offre.service';
import { IDomaine } from '../domaine.model';
import { DomaineService } from '../service/domaine.service';
import { DomaineFormService } from './domaine-form.service';

import { DomaineUpdateComponent } from './domaine-update.component';

describe('Domaine Management Update Component', () => {
  let comp: DomaineUpdateComponent;
  let fixture: ComponentFixture<DomaineUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let domaineFormService: DomaineFormService;
  let domaineService: DomaineService;
  let entrepriseService: EntrepriseService;
  let offreService: OffreService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [DomaineUpdateComponent],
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
      .overrideTemplate(DomaineUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(DomaineUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    domaineFormService = TestBed.inject(DomaineFormService);
    domaineService = TestBed.inject(DomaineService);
    entrepriseService = TestBed.inject(EntrepriseService);
    offreService = TestBed.inject(OffreService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Entreprise query and add missing value', () => {
      const domaine: IDomaine = { id: 24380 };
      const entreprises: IEntreprise[] = [{ id: 12022 }];
      domaine.entreprises = entreprises;

      const entrepriseCollection: IEntreprise[] = [{ id: 12022 }];
      jest.spyOn(entrepriseService, 'query').mockReturnValue(of(new HttpResponse({ body: entrepriseCollection })));
      const additionalEntreprises = [...entreprises];
      const expectedCollection: IEntreprise[] = [...additionalEntreprises, ...entrepriseCollection];
      jest.spyOn(entrepriseService, 'addEntrepriseToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ domaine });
      comp.ngOnInit();

      expect(entrepriseService.query).toHaveBeenCalled();
      expect(entrepriseService.addEntrepriseToCollectionIfMissing).toHaveBeenCalledWith(
        entrepriseCollection,
        ...additionalEntreprises.map(expect.objectContaining),
      );
      expect(comp.entreprisesSharedCollection).toEqual(expectedCollection);
    });

    it('should call Offre query and add missing value', () => {
      const domaine: IDomaine = { id: 24380 };
      const offres: IOffre[] = [{ id: 9345 }];
      domaine.offres = offres;

      const offreCollection: IOffre[] = [{ id: 9345 }];
      jest.spyOn(offreService, 'query').mockReturnValue(of(new HttpResponse({ body: offreCollection })));
      const additionalOffres = [...offres];
      const expectedCollection: IOffre[] = [...additionalOffres, ...offreCollection];
      jest.spyOn(offreService, 'addOffreToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ domaine });
      comp.ngOnInit();

      expect(offreService.query).toHaveBeenCalled();
      expect(offreService.addOffreToCollectionIfMissing).toHaveBeenCalledWith(
        offreCollection,
        ...additionalOffres.map(expect.objectContaining),
      );
      expect(comp.offresSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const domaine: IDomaine = { id: 24380 };
      const entreprises: IEntreprise = { id: 12022 };
      domaine.entreprises = [entreprises];
      const offres: IOffre = { id: 9345 };
      domaine.offres = [offres];

      activatedRoute.data = of({ domaine });
      comp.ngOnInit();

      expect(comp.entreprisesSharedCollection).toContainEqual(entreprises);
      expect(comp.offresSharedCollection).toContainEqual(offres);
      expect(comp.domaine).toEqual(domaine);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IDomaine>>();
      const domaine = { id: 14497 };
      jest.spyOn(domaineFormService, 'getDomaine').mockReturnValue(domaine);
      jest.spyOn(domaineService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ domaine });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: domaine }));
      saveSubject.complete();

      // THEN
      expect(domaineFormService.getDomaine).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(domaineService.update).toHaveBeenCalledWith(expect.objectContaining(domaine));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IDomaine>>();
      const domaine = { id: 14497 };
      jest.spyOn(domaineFormService, 'getDomaine').mockReturnValue({ id: null });
      jest.spyOn(domaineService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ domaine: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: domaine }));
      saveSubject.complete();

      // THEN
      expect(domaineFormService.getDomaine).toHaveBeenCalled();
      expect(domaineService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IDomaine>>();
      const domaine = { id: 14497 };
      jest.spyOn(domaineService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ domaine });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(domaineService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareEntreprise', () => {
      it('should forward to entrepriseService', () => {
        const entity = { id: 12022 };
        const entity2 = { id: 5923 };
        jest.spyOn(entrepriseService, 'compareEntreprise');
        comp.compareEntreprise(entity, entity2);
        expect(entrepriseService.compareEntreprise).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareOffre', () => {
      it('should forward to offreService', () => {
        const entity = { id: 9345 };
        const entity2 = { id: 8458 };
        jest.spyOn(offreService, 'compareOffre');
        comp.compareOffre(entity, entity2);
        expect(offreService.compareOffre).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
