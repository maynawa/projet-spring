import dayjs from 'dayjs/esm';

import { ICandidature, NewCandidature } from './candidature.model';

export const sampleWithRequiredData: ICandidature = {
  id: 28558,
  cv: "à l'entour de lorsque",
};

export const sampleWithPartialData: ICandidature = {
  id: 13073,
  cv: 'contester',
  lettreMotivation: 'altruiste tellement',
};

export const sampleWithFullData: ICandidature = {
  id: 23153,
  cv: 'rose inciter environ',
  lettreMotivation: 'quelquefois',
  dateCandidature: dayjs('2025-08-03'),
};

export const sampleWithNewData: NewCandidature = {
  cv: 'terne',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
