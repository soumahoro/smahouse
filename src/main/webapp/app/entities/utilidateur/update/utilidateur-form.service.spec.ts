import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../utilidateur.test-samples';

import { UtilidateurFormService } from './utilidateur-form.service';

describe('Utilidateur Form Service', () => {
  let service: UtilidateurFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(UtilidateurFormService);
  });

  describe('Service methods', () => {
    describe('createUtilidateurFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createUtilidateurFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            iduser: expect.any(Object),
            login: expect.any(Object),
            nom: expect.any(Object),
            prenom: expect.any(Object),
            dateDeNaissance: expect.any(Object),
            motdepasse: expect.any(Object),
            email: expect.any(Object),
            photo: expect.any(Object),
            pwd: expect.any(Object),
            role: expect.any(Object),
          }),
        );
      });

      it('passing IUtilidateur should create a new form with FormGroup', () => {
        const formGroup = service.createUtilidateurFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            iduser: expect.any(Object),
            login: expect.any(Object),
            nom: expect.any(Object),
            prenom: expect.any(Object),
            dateDeNaissance: expect.any(Object),
            motdepasse: expect.any(Object),
            email: expect.any(Object),
            photo: expect.any(Object),
            pwd: expect.any(Object),
            role: expect.any(Object),
          }),
        );
      });
    });

    describe('getUtilidateur', () => {
      it('should return NewUtilidateur for default Utilidateur initial value', () => {
        const formGroup = service.createUtilidateurFormGroup(sampleWithNewData);

        const utilidateur = service.getUtilidateur(formGroup) as any;

        expect(utilidateur).toMatchObject(sampleWithNewData);
      });

      it('should return NewUtilidateur for empty Utilidateur initial value', () => {
        const formGroup = service.createUtilidateurFormGroup();

        const utilidateur = service.getUtilidateur(formGroup) as any;

        expect(utilidateur).toMatchObject({});
      });

      it('should return IUtilidateur', () => {
        const formGroup = service.createUtilidateurFormGroup(sampleWithRequiredData);

        const utilidateur = service.getUtilidateur(formGroup) as any;

        expect(utilidateur).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IUtilidateur should not enable id FormControl', () => {
        const formGroup = service.createUtilidateurFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewUtilidateur should disable id FormControl', () => {
        const formGroup = service.createUtilidateurFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
