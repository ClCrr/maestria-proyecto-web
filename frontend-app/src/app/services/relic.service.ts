import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { Relic } from '../models/relic';


@Injectable({
  providedIn: 'root'
})
export class RelicService {


  private http = inject(HttpClient);


  private apiUrl =
    'http://localhost:8080/api/relics';



  obtenerTodas(): Observable<Relic[]> {

    return this.http.get<Relic[]>(
      this.apiUrl
    );

  }



  buscarRelic(nombre: string): Observable<Relic> {

    return this.http.get<Relic>(
      `${this.apiUrl}/search?name=${encodeURIComponent(nombre)}`
    );

  }

}