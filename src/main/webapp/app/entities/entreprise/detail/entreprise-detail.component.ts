import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IEntreprise } from '../entreprise.model';

@Component({
  selector: 'jhi-entreprise-detail',
  templateUrl: './entreprise-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class EntrepriseDetailComponent {
  entreprise = input<IEntreprise | null>(null);

  previousState(): void {
    window.history.back();
  }
}
