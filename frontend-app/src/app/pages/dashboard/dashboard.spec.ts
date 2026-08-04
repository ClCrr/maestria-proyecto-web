import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { CommonModule } from '@angular/common';
import { Relic } from '../../models/relic';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './dashboard.html'
})
export class DashboardComponent implements OnInit {

  relic?: Relic;

  constructor(private http: HttpClient) {}

  ngOnInit(): void {

    this.http
  .get<Relic>('http://localhost:8080/api/relics?name=Lith A1')
  .subscribe({
    next: (data) => {
      console.log('Respuesta:', data);
      this.relic = data;
    },
    error: (err) => {
      console.error('Error HTTP:', err);
    }
  });

  }

}