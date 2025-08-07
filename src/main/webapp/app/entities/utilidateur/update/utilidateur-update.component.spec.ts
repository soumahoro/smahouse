import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { UtilidateurService } from '../service/utilidateur.service';
import { IUtilidateur } from '../utilidateur.model';
import { UtilidateurFormService } from './utilidateur-form.service';

import { UtilidateurUpdateComponent } from './utilidateur-update.component';

describe('Utilidateur Management Update Component', () => {
  let comp: UtilidateurUpdateComponent;
  let fixture: ComponentFixture<UtilidateurUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let utilidateurFormService: UtilidateurFormService;
  let utilidateurService: UtilidateurService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [UtilidateurUpdateComponent],
      providers: [
        provideHttpClient(),
        FormBuilder,
        {
          provide: ActivatedRoute,
          useValue: {
            params: from([{}]),
          },
        },
      ],
    })
      .overrideTemplate(UtilidateurUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(UtilidateurUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    utilidateurFormService = TestBed.inject(UtilidateurFormService);
    utilidateurService = TestBed.inject(UtilidateurService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const utilidateur: IUtilidateur = { id: 9174 };

      activatedRoute.data = of({ utilidateur });
      comp.ngOnInit();

      expect(comp.utilidateur).toEqual(utilidateur);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IUtilidateur>>();
      const utilidateur = { id: 403 };
      jest.spyOn(utilidateurFormService, 'getUtilidateur').mockReturnValue(utilidateur);
      jest.spyOn(utilidateurService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ utilidateur });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: utilidateur }));
      saveSubject.complete();

      // THEN
      expect(utilidateurFormService.getUtilidateur).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(utilidateurService.update).toHaveBeenCalledWith(expect.objectContaining(utilidateur));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IUtilidateur>>();
      const utilidateur = { id: 403 };
      jest.spyOn(utilidateurFormService, 'getUtilidateur').mockReturnValue({ id: null });
      jest.spyOn(utilidateurService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ utilidateur: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: utilidateur }));
      saveSubject.complete();

      // THEN
      expect(utilidateurFormService.getUtilidateur).toHaveBeenCalled();
      expect(utilidateurService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IUtilidateur>>();
      const utilidateur = { id: 403 };
      jest.spyOn(utilidateurService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ utilidateur });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(utilidateurService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
