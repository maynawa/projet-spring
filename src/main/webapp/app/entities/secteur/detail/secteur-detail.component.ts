import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { ISecteur } from '../secteur.model';

@Component({
  selector: 'jhi-secteur-detail',
  templateUrl: './secteur-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class SecteurDetailComponent {
  secteur = input<ISecteur | null>(null);

  previousState(): void {
    window.history.back();
  }
}
