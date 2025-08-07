import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IUtilidateur, NewUtilidateur } from '../utilidateur.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IUtilidateur for edit and NewUtilidateurFormGroupInput for create.
 */
type UtilidateurFormGroupInput = IUtilidateur | PartialWithRequiredKeyOf<NewUtilidateur>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IUtilidateur | NewUtilidateur> = Omit<T, 'dateDeNaissance'> & {
  dateDeNaissance?: string | null;
};

type UtilidateurFormRawValue = FormValueOf<IUtilidateur>;

type NewUtilidateurFormRawValue = FormValueOf<NewUtilidateur>;

type UtilidateurFormDefaults = Pick<NewUtilidateur, 'id' | 'dateDeNaissance'>;

type UtilidateurFormGroupContent = {
  id: FormControl<UtilidateurFormRawValue['id'] | NewUtilidateur['id']>;
  iduser: FormControl<UtilidateurFormRawValue['iduser']>;
  login: FormControl<UtilidateurFormRawValue['login']>;
  nom: FormControl<UtilidateurFormRawValue['nom']>;
  prenom: FormControl<UtilidateurFormRawValue['prenom']>;
  dateDeNaissance: FormControl<UtilidateurFormRawValue['dateDeNaissance']>;
  motdepasse: FormControl<UtilidateurFormRawValue['motdepasse']>;
  email: FormControl<UtilidateurFormRawValue['email']>;
  photo: FormControl<UtilidateurFormRawValue['photo']>;
  pwd: FormControl<UtilidateurFormRawValue['pwd']>;
  role: FormControl<UtilidateurFormRawValue['role']>;
};

export type UtilidateurFormGroup = FormGroup<UtilidateurFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class UtilidateurFormService {
  createUtilidateurFormGroup(utilidateur: UtilidateurFormGroupInput = { id: null }): UtilidateurFormGroup {
    const utilidateurRawValue = this.convertUtilidateurToUtilidateurRawValue({
      ...this.getFormDefaults(),
      ...utilidateur,
    });
    return new FormGroup<UtilidateurFormGroupContent>({
      id: new FormControl(
        { value: utilidateurRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      iduser: new FormControl(utilidateurRawValue.iduser, {
        validators: [Validators.required],
      }),
      login: new FormControl(utilidateurRawValue.login, {
        validators: [Validators.required],
      }),
      nom: new FormControl(utilidateurRawValue.nom),
      prenom: new FormControl(utilidateurRawValue.prenom),
      dateDeNaissance: new FormControl(utilidateurRawValue.dateDeNaissance),
      motdepasse: new FormControl(utilidateurRawValue.motdepasse),
      email: new FormControl(utilidateurRawValue.email),
      photo: new FormControl(utilidateurRawValue.photo),
      pwd: new FormControl(utilidateurRawValue.pwd),
      role: new FormControl(utilidateurRawValue.role, {
        validators: [Validators.required],
      }),
    });
  }

  getUtilidateur(form: UtilidateurFormGroup): IUtilidateur | NewUtilidateur {
    return this.convertUtilidateurRawValueToUtilidateur(form.getRawValue() as UtilidateurFormRawValue | NewUtilidateurFormRawValue);
  }

  resetForm(form: UtilidateurFormGroup, utilidateur: UtilidateurFormGroupInput): void {
    const utilidateurRawValue = this.convertUtilidateurToUtilidateurRawValue({ ...this.getFormDefaults(), ...utilidateur });
    form.reset(
      {
        ...utilidateurRawValue,
        id: { value: utilidateurRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): UtilidateurFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      dateDeNaissance: currentTime,
    };
  }

  private convertUtilidateurRawValueToUtilidateur(
    rawUtilidateur: UtilidateurFormRawValue | NewUtilidateurFormRawValue,
  ): IUtilidateur | NewUtilidateur {
    return {
      ...rawUtilidateur,
      dateDeNaissance: dayjs(rawUtilidateur.dateDeNaissance, DATE_TIME_FORMAT),
    };
  }

  private convertUtilidateurToUtilidateurRawValue(
    utilidateur: IUtilidateur | (Partial<NewUtilidateur> & UtilidateurFormDefaults),
  ): UtilidateurFormRawValue | PartialWithRequiredKeyOf<NewUtilidateurFormRawValue> {
    return {
      ...utilidateur,
      dateDeNaissance: utilidateur.dateDeNaissance ? utilidateur.dateDeNaissance.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
