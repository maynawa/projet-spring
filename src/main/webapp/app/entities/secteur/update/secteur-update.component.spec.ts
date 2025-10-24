import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IEntreprise } from 'app/entities/entreprise/entreprise.model';
import { EntrepriseService } from 'app/entities/entreprise/service/entreprise.service';
import { IOffre } from 'app/entities/offre/offre.model';
import { OffreService } from 'app/entities/offre/service/offre.service';
import { ISecteur } from '../secteur.model';
import { SecteurService } from '../service/secteur.service';
import { SecteurFormService } from './secteur-form.service';

import { SecteurUpdateComponent } from './secteur-update.component';

describe('Secteur Management Update Component', () => {
  let comp: SecteurUpdateComponent;
  let fixture: ComponentFixture<SecteurUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let secteurFormService: SecteurFormService;
  let secteurService: SecteurService;
  let entrepriseService: EntrepriseService;
  let offreService: OffreService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [SecteurUpdateComponent],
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
      .overrideTemplate(SecteurUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(SecteurUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    secteurFormService = TestBed.inject(SecteurFormService);
    secteurService = TestBed.inject(SecteurService);
    entrepriseService = TestBed.inject(EntrepriseService);
    offreService = TestBed.inject(OffreService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Entreprise query and add missing value', () => {
      const secteur: ISecteur = { id: 19689 };
      const entreprises: IEntreprise[] = [{ id: 12022 }];
      secteur.entreprises = entreprises;

      const entrepriseCollection: IEntreprise[] = [{ id: 12022 }];
      jest.spyOn(entrepriseService, 'query').mockReturnValue(of(new HttpResponse({ body: entrepriseCollection })));
      const additionalEntreprises = [...entreprises];
      const expectedCollection: IEntreprise[] = [...additionalEntreprises, ...entrepriseCollection];
      jest.spyOn(entrepriseService, 'addEntrepriseToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ secteur });
      comp.ngOnInit();

      expect(entrepriseService.query).toHaveBeenCalled();
      expect(entrepriseService.addEntrepriseToCollectionIfMissing).toHaveBeenCalledWith(
        entrepriseCollection,
        ...additionalEntreprises.map(expect.objectContaining),
      );
      expect(comp.entreprisesSharedCollection).toEqual(expectedCollection);
    });

    it('should call Offre query and add missing value', () => {
      const secteur: ISecteur = { id: 19689 };
      const offres: IOffre[] = [{ id: 9345 }];
      secteur.offres = offres;

      const offreCollection: IOffre[] = [{ id: 9345 }];
      jest.spyOn(offreService, 'query').mockReturnValue(of(new HttpResponse({ body: offreCollection })));
      const additionalOffres = [...offres];
      const expectedCollection: IOffre[] = [...additionalOffres, ...offreCollection];
      jest.spyOn(offreService, 'addOffreToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ secteur });
      comp.ngOnInit();

      expect(offreService.query).toHaveBeenCalled();
      expect(offreService.addOffreToCollectionIfMissing).toHaveBeenCalledWith(
        offreCollection,
        ...additionalOffres.map(expect.objectContaining),
      );
      expect(comp.offresSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const secteur: ISecteur = { id: 19689 };
      const entreprises: IEntreprise = { id: 12022 };
      secteur.entreprises = [entreprises];
      const offres: IOffre = { id: 9345 };
      secteur.offres = [offres];

      activatedRoute.data = of({ secteur });
      comp.ngOnInit();

      expect(comp.entreprisesSharedCollection).toContainEqual(entreprises);
      expect(comp.offresSharedCollection).toContainEqual(offres);
      expect(comp.secteur).toEqual(secteur);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ISecteur>>();
      const secteur = { id: 24940 };
      jest.spyOn(secteurFormService, 'getSecteur').mockReturnValue(secteur);
      jest.spyOn(secteurService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ secteur });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: secteur }));
      saveSubject.complete();

      // THEN
      expect(secteurFormService.getSecteur).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(secteurService.update).toHaveBeenCalledWith(expect.objectContaining(secteur));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ISecteur>>();
      const secteur = { id: 24940 };
      jest.spyOn(secteurFormService, 'getSecteur').mockReturnValue({ id: null });
      jest.spyOn(secteurService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ secteur: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: secteur }));
      saveSubject.complete();

      // THEN
      expect(secteurFormService.getSecteur).toHaveBeenCalled();
      expect(secteurService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ISecteur>>();
      const secteur = { id: 24940 };
      jest.spyOn(secteurService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ secteur });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(secteurService.update).toHaveBeenCalled();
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
