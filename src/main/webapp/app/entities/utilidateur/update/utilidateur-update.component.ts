import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { Role } from 'app/entities/enumerations/role.model';
import { IUtilidateur } from '../utilidateur.model';
import { UtilidateurService } from '../service/utilidateur.service';
import { UtilidateurFormGroup, UtilidateurFormService } from './utilidateur-form.service';

@Component({
  selector: 'jhi-utilidateur-update',
  templateUrl: './utilidateur-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class UtilidateurUpdateComponent implements OnInit {
  isSaving = false;
  utilidateur: IUtilidateur | null = null;
  roleValues = Object.keys(Role);

  protected utilidateurService = inject(UtilidateurService);
  protected utilidateurFormService = inject(UtilidateurFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: UtilidateurFormGroup = this.utilidateurFormService.createUtilidateurFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ utilidateur }) => {
      this.utilidateur = utilidateur;
      if (utilidateur) {
        this.updateForm(utilidateur);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const utilidateur = this.utilidateurFormService.getUtilidateur(this.editForm);
    if (utilidateur.id !== null) {
      this.subscribeToSaveResponse(this.utilidateurService.update(utilidateur));
    } else {
      this.subscribeToSaveResponse(this.utilidateurService.create(utilidateur));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IUtilidateur>>): void {
    result.pipe(finalize(() => this.onSaveFinalize())).subscribe({
      next: () => this.onSaveSuccess(),
      error: () => this.onSaveError(),
    });
  }

  protected onSaveSuccess(): void {
    this.previousState();
  }

  protected onSaveError(): void {
    // Api for inheritance.
  }

  protected onSaveFinalize(): void {
    this.isSaving = false;
  }

  protected updateForm(utilidateur: IUtilidateur): void {
    this.utilidateur = utilidateur;
    this.utilidateurFormService.resetForm(this.editForm, utilidateur);
  }
}
