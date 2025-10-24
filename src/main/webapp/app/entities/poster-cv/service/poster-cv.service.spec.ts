import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IPosterCv } from '../poster-cv.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../poster-cv.test-samples';

import { PosterCvService } from './poster-cv.service';

const requireRestSample: IPosterCv = {
  ...sampleWithRequiredData,
};

describe('PosterCv Service', () => {
  let service: PosterCvService;
  let httpMock: HttpTestingController;
  let expectedResult: IPosterCv | IPosterCv[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(PosterCvService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  describe('Service methods', () => {
    it('should find an element', () => {
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.find(123).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should create a PosterCv', () => {
      const posterCv = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(posterCv).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a PosterCv', () => {
      const posterCv = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(posterCv).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a PosterCv', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of PosterCv', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a PosterCv', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addPosterCvToCollectionIfMissing', () => {
      it('should add a PosterCv to an empty array', () => {
        const posterCv: IPosterCv = sampleWithRequiredData;
        expectedResult = service.addPosterCvToCollectionIfMissing([], posterCv);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(posterCv);
      });

      it('should not add a PosterCv to an array that contains it', () => {
        const posterCv: IPosterCv = sampleWithRequiredData;
        const posterCvCollection: IPosterCv[] = [
          {
            ...posterCv,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addPosterCvToCollectionIfMissing(posterCvCollection, posterCv);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a PosterCv to an array that doesn't contain it", () => {
        const posterCv: IPosterCv = sampleWithRequiredData;
        const posterCvCollection: IPosterCv[] = [sampleWithPartialData];
        expectedResult = service.addPosterCvToCollectionIfMissing(posterCvCollection, posterCv);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(posterCv);
      });

      it('should add only unique PosterCv to an array', () => {
        const posterCvArray: IPosterCv[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const posterCvCollection: IPosterCv[] = [sampleWithRequiredData];
        expectedResult = service.addPosterCvToCollectionIfMissing(posterCvCollection, ...posterCvArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const posterCv: IPosterCv = sampleWithRequiredData;
        const posterCv2: IPosterCv = sampleWithPartialData;
        expectedResult = service.addPosterCvToCollectionIfMissing([], posterCv, posterCv2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(posterCv);
        expect(expectedResult).toContain(posterCv2);
      });

      it('should accept null and undefined values', () => {
        const posterCv: IPosterCv = sampleWithRequiredData;
        expectedResult = service.addPosterCvToCollectionIfMissing([], null, posterCv, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(posterCv);
      });

      it('should return initial array if no PosterCv is added', () => {
        const posterCvCollection: IPosterCv[] = [sampleWithRequiredData];
        expectedResult = service.addPosterCvToCollectionIfMissing(posterCvCollection, undefined, null);
        expect(expectedResult).toEqual(posterCvCollection);
      });
    });

    describe('comparePosterCv', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.comparePosterCv(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 5519 };
        const entity2 = null;

        const compareResult1 = service.comparePosterCv(entity1, entity2);
        const compareResult2 = service.comparePosterCv(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 5519 };
        const entity2 = { id: 4772 };

        const compareResult1 = service.comparePosterCv(entity1, entity2);
        const compareResult2 = service.comparePosterCv(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 5519 };
        const entity2 = { id: 5519 };

        const compareResult1 = service.comparePosterCv(entity1, entity2);
        const compareResult2 = service.comparePosterCv(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
