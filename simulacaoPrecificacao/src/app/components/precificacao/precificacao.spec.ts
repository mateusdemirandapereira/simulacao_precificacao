import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Precificacao } from './precificacao';

describe('Precificacao', () => {
  let component: Precificacao;
  let fixture: ComponentFixture<Precificacao>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Precificacao],
    }).compileComponents();

    fixture = TestBed.createComponent(Precificacao);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
