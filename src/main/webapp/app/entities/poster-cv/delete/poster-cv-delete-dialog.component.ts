import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IPosterCv } from '../poster-cv.model';
import { PosterCvService } from '../service/poster-cv.service';

@Component({
  templateUrl: './poster-cv-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class PosterCvDeleteDialogComponent {
  posterCv?: IPosterCv;

  protected posterCvService = inject(PosterCvService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.posterCvService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
