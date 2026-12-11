import { TestBed } from '@angular/core/testing';

import { Precificacao } from './precificacao';

describe('Precificacao', () => {
  let service: Precificacao;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(Precificacao);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
