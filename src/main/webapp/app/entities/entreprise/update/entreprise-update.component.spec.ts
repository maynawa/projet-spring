import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IDomaine } from 'app/entities/domaine/domaine.model';
import { DomaineService } from 'app/entities/domaine/service/domaine.service';
import { ISecteur } from 'app/entities/secteur/secteur.model';
import { SecteurService } from 'app/entities/secteur/service/secteur.service';
import { IEntreprise } from '../entreprise.model';
import { EntrepriseService } from '../service/entreprise.service';
import { EntrepriseFormService } from './entreprise-form.service';

import { EntrepriseUpdateComponent } from './entreprise-update.component';

describe('Entreprise Management Update Component', () => {
  let comp: EntrepriseUpdateComponent;
  let fixture: ComponentFixture<EntrepriseUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let entrepriseFormService: EntrepriseFormService;
  let entrepriseService: EntrepriseService;
  let domaineService: DomaineService;
  let secteurService: SecteurService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [EntrepriseUpdateComponent],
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
      .overrideTemplate(EntrepriseUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(EntrepriseUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    entrepriseFormService = TestBed.inject(EntrepriseFormService);
    entrepriseService = TestBed.inject(EntrepriseService);
    domaineService = TestBed.inject(DomaineService);
    secteurService = TestBed.inject(SecteurService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Domaine query and add missing value', () => {
      const entreprise: IEntreprise = { id: 5923 };
      const domaines: IDomaine[] = [{ id: 14497 }];
      entreprise.domaines = domaines;

      const domaineCollection: IDomaine[] = [{ id: 14497 }];
      jest.spyOn(domaineService, 'query').mockReturnValue(of(new HttpResponse({ body: domaineCollection })));
      const additionalDomaines = [...domaines];
      const expectedCollection: IDomaine[] = [...additionalDomaines, ...domaineCollection];
      jest.spyOn(domaineService, 'addDomaineToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ entreprise });
      comp.ngOnInit();

      expect(domaineService.query).toHaveBeenCalled();
      expect(domaineService.addDomaineToCollectionIfMissing).toHaveBeenCalledWith(
        domaineCollection,
        ...additionalDomaines.map(expect.objectContaining),
      );
      expect(comp.domainesSharedCollection).toEqual(expectedCollection);
    });

    it('should call Secteur query and add missing value', () => {
      const entreprise: IEntreprise = { id: 5923 };
      const secteurs: ISecteur[] = [{ id: 24940 }];
      entreprise.secteurs = secteurs;

      const secteurCollection: ISecteur[] = [{ id: 24940 }];
      jest.spyOn(secteurService, 'query').mockReturnValue(of(new HttpResponse({ body: secteurCollection })));
      const additionalSecteurs = [...secteurs];
      const expectedCollection: ISecteur[] = [...additionalSecteurs, ...secteurCollection];
      jest.spyOn(secteurService, 'addSecteurToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ entreprise });
      comp.ngOnInit();

      expect(secteurService.query).toHaveBeenCalled();
      expect(secteurService.addSecteurToCollectionIfMissing).toHaveBeenCalledWith(
        secteurCollection,
        ...additionalSecteurs.map(expect.objectContaining),
      );
      expect(comp.secteursSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const entreprise: IEntreprise = { id: 5923 };
      const domaines: IDomaine = { id: 14497 };
      entreprise.domaines = [domaines];
      const secteurs: ISecteur = { id: 24940 };
      entreprise.secteurs = [secteurs];

      activatedRoute.data = of({ entreprise });
      comp.ngOnInit();

      expect(comp.domainesSharedCollection).toContainEqual(domaines);
      expect(comp.secteursSharedCollection).toContainEqual(secteurs);
      expect(comp.entreprise).toEqual(entreprise);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEntreprise>>();
      const entreprise = { id: 12022 };
      jest.spyOn(entrepriseFormService, 'getEntreprise').mockReturnValue(entreprise);
      jest.spyOn(entrepriseService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ entreprise });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: entreprise }));
      saveSubject.complete();

      // THEN
      expect(entrepriseFormService.getEntreprise).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(entrepriseService.update).toHaveBeenCalledWith(expect.objectContaining(entreprise));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEntreprise>>();
      const entreprise = { id: 12022 };
      jest.spyOn(entrepriseFormService, 'getEntreprise').mockReturnValue({ id: null });
      jest.spyOn(entrepriseService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ entreprise: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: entreprise }));
      saveSubject.complete();

      // THEN
      expect(entrepriseFormService.getEntreprise).toHaveBeenCalled();
      expect(entrepriseService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEntreprise>>();
      const entreprise = { id: 12022 };
      jest.spyOn(entrepriseService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ entreprise });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(entrepriseService.update).toHaveBeenCalled();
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
