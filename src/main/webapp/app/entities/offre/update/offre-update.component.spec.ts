import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IEntreprise } from 'app/entities/entreprise/entreprise.model';
import { EntrepriseService } from 'app/entities/entreprise/service/entreprise.service';
import { IDomaine } from 'app/entities/domaine/domaine.model';
import { DomaineService } from 'app/entities/domaine/service/domaine.service';
import { ISecteur } from 'app/entities/secteur/secteur.model';
import { SecteurService } from 'app/entities/secteur/service/secteur.service';
import { IOffre } from '../offre.model';
import { OffreService } from '../service/offre.service';
import { OffreFormService } from './offre-form.service';

import { OffreUpdateComponent } from './offre-update.component';

describe('Offre Management Update Component', () => {
  let comp: OffreUpdateComponent;
  let fixture: ComponentFixture<OffreUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let offreFormService: OffreFormService;
  let offreService: OffreService;
  let entrepriseService: EntrepriseService;
  let domaineService: DomaineService;
  let secteurService: SecteurService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [OffreUpdateComponent],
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
      .overrideTemplate(OffreUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(OffreUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    offreFormService = TestBed.inject(OffreFormService);
    offreService = TestBed.inject(OffreService);
    entrepriseService = TestBed.inject(EntrepriseService);
    domaineService = TestBed.inject(DomaineService);
    secteurService = TestBed.inject(SecteurService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Entreprise query and add missing value', () => {
      const offre: IOffre = { id: 8458 };
      const entreprise: IEntreprise = { id: 12022 };
      offre.entreprise = entreprise;

      const entrepriseCollection: IEntreprise[] = [{ id: 12022 }];
      jest.spyOn(entrepriseService, 'query').mockReturnValue(of(new HttpResponse({ body: entrepriseCollection })));
      const additionalEntreprises = [entreprise];
      const expectedCollection: IEntreprise[] = [...additionalEntreprises, ...entrepriseCollection];
      jest.spyOn(entrepriseService, 'addEntrepriseToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ offre });
      comp.ngOnInit();

      expect(entrepriseService.query).toHaveBeenCalled();
      expect(entrepriseService.addEntrepriseToCollectionIfMissing).toHaveBeenCalledWith(
        entrepriseCollection,
        ...additionalEntreprises.map(expect.objectContaining),
      );
      expect(comp.entreprisesSharedCollection).toEqual(expectedCollection);
    });

    it('should call Domaine query and add missing value', () => {
      const offre: IOffre = { id: 8458 };
      const domaines: IDomaine[] = [{ id: 14497 }];
      offre.domaines = domaines;

      const domaineCollection: IDomaine[] = [{ id: 14497 }];
      jest.spyOn(domaineService, 'query').mockReturnValue(of(new HttpResponse({ body: domaineCollection })));
      const additionalDomaines = [...domaines];
      const expectedCollection: IDomaine[] = [...additionalDomaines, ...domaineCollection];
      jest.spyOn(domaineService, 'addDomaineToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ offre });
      comp.ngOnInit();

      expect(domaineService.query).toHaveBeenCalled();
      expect(domaineService.addDomaineToCollectionIfMissing).toHaveBeenCalledWith(
        domaineCollection,
        ...additionalDomaines.map(expect.objectContaining),
      );
      expect(comp.domainesSharedCollection).toEqual(expectedCollection);
    });

    it('should call Secteur query and add missing value', () => {
      const offre: IOffre = { id: 8458 };
      const secteurs: ISecteur[] = [{ id: 24940 }];
      offre.secteurs = secteurs;

      const secteurCollection: ISecteur[] = [{ id: 24940 }];
      jest.spyOn(secteurService, 'query').mockReturnValue(of(new HttpResponse({ body: secteurCollection })));
      const additionalSecteurs = [...secteurs];
      const expectedCollection: ISecteur[] = [...additionalSecteurs, ...secteurCollection];
      jest.spyOn(secteurService, 'addSecteurToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ offre });
      comp.ngOnInit();

      expect(secteurService.query).toHaveBeenCalled();
      expect(secteurService.addSecteurToCollectionIfMissing).toHaveBeenCalledWith(
        secteurCollection,
        ...additionalSecteurs.map(expect.objectContaining),
      );
      expect(comp.secteursSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const offre: IOffre = { id: 8458 };
      const entreprise: IEntreprise = { id: 12022 };
      offre.entreprise = entreprise;
      const domaines: IDomaine = { id: 14497 };
      offre.domaines = [domaines];
      const secteurs: ISecteur = { id: 24940 };
      offre.secteurs = [secteurs];

      activatedRoute.data = of({ offre });
      comp.ngOnInit();

      expect(comp.entreprisesSharedCollection).toContainEqual(entreprise);
      expect(comp.domainesSharedCollection).toContainEqual(domaines);
      expect(comp.secteursSharedCollection).toContainEqual(secteurs);
      expect(comp.offre).toEqual(offre);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IOffre>>();
      const offre = { id: 9345 };
      jest.spyOn(offreFormService, 'getOffre').mockReturnValue(offre);
      jest.spyOn(offreService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ offre });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: offre }));
      saveSubject.complete();

      // THEN
      expect(offreFormService.getOffre).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(offreService.update).toHaveBeenCalledWith(expect.objectContaining(offre));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IOffre>>();
      const offre = { id: 9345 };
      jest.spyOn(offreFormService, 'getOffre').mockReturnValue({ id: null });
      jest.spyOn(offreService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ offre: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: offre }));
      saveSubject.complete();

      // THEN
      expect(offreFormService.getOffre).toHaveBeenCalled();
      expect(offreService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IOffre>>();
      const offre = { id: 9345 };
      jest.spyOn(offreService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ offre });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(offreService.update).toHaveBeenCalled();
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

    describe('compareDomaine', () => {
      it('should forward to domaineService', () => {
        const entity = { id: 14497 };
        const entity2 = { id: 24380 };
        jest.spyOn(domaineService, 'compareDomaine');
        comp.compareDomaine(entity, entity2);
        expect(domaineService.compareDomaine).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareSecteur', () => {
      it('should forward to secteurService', () => {
        const entity = { id: 24940 };
        const entity2 = { id: 19689 };
        jest.spyOn(secteurService, 'compareSecteur');
        comp.compareSecteur(entity, entity2);
        expect(secteurService.compareSecteur).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
