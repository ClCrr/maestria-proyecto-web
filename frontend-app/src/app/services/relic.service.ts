import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Relic } from '../models/relic';

@Injectable({
  providedIn: 'root'
})
export class RelicService {

  private http = inject(HttpClient);

  private apiUrl = 'http://localhost:8080/api/relics';

  buscarRelic(nombre: string) {

    return this.http.get<Relic>(
      `${this.apiUrl}?name=${encodeURIComponent(nombre)}`
    );

  }

}