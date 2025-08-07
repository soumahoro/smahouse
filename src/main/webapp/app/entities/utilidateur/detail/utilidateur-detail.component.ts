import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { FormatMediumDatetimePipe } from 'app/shared/date';
import { IUtilidateur } from '../utilidateur.model';

@Component({
  selector: 'jhi-utilidateur-detail',
  templateUrl: './utilidateur-detail.component.html',
  imports: [SharedModule, RouterModule, FormatMediumDatetimePipe],
})
export class UtilidateurDetailComponent {
  utilidateur = input<IUtilidateur | null>(null);

  previousState(): void {
    window.history.back();
  }
}
