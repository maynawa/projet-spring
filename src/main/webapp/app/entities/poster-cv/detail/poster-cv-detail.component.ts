import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IPosterCv } from '../poster-cv.model';

@Component({
  selector: 'jhi-poster-cv-detail',
  templateUrl: './poster-cv-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class PosterCvDetailComponent {
  posterCv = input<IPosterCv | null>(null);

  previousState(): void {
    window.history.back();
  }
}
