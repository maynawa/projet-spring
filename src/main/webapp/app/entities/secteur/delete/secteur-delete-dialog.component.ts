import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { ISecteur } from '../secteur.model';
import { SecteurService } from '../service/secteur.service';

@Component({
  templateUrl: './secteur-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class SecteurDeleteDialogComponent {
  secteur?: ISecteur;

  protected secteurService = inject(SecteurService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.secteurService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
