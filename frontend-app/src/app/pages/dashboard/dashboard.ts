import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { MatToolbarModule } from '@angular/material/toolbar';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { HttpClient } from '@angular/common/http';
import { Relic } from '../../models/relic';
import { MatTableModule } from '@angular/material/table';
import { FormsModule } from '@angular/forms';
import { RelicService } from '../../services/relic.service';
import { ChangeDetectorRef, Component, inject, OnInit } from '@angular/core';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [
    CommonModule,
    MatToolbarModule,
    MatButtonModule,
    MatCardModule,
    MatFormFieldModule,
    MatInputModule,
    MatTableModule,
    FormsModule
  ],
  templateUrl: './dashboard.html',
  styleUrls: ['./dashboard.css']
})
export class DashboardComponent implements OnInit {

  relics: Relic[] = [];

  relic?: Relic;

  nombreRelic: string = '';

  private relicService = inject(RelicService);
  private router = inject(Router);
  private changeDetector = inject(ChangeDetectorRef);


  ngOnInit(): void {

  this.cargarReliquias();

}


cargarReliquias(): void {

  this.relicService
      .obtenerTodas()
      .subscribe({

        next:(data)=>{

          console.log(
            "Reliquias Neon:",
            data
          );

          this.relics = data;

        },

        error:(err)=>{

          console.error(err);

        }

      });

}


  buscar(): void {

    if (!this.nombreRelic.trim()) {
      return;
    }

    this.relicService
      .buscarRelic(this.nombreRelic)
      .subscribe({

        next: (data) => {

          this.relic = data;

          this.changeDetector.detectChanges();

        },

        error: (err) => {

          console.error('Error buscando reliquia:', err);

          this.relic = undefined;

        }

      });

  }


  seleccionar(relic: Relic): void {

    this.relic = relic;

    this.changeDetector.detectChanges();

  }


  logout(): void {

    localStorage.removeItem('token');
    localStorage.removeItem('user');

    this.router.navigate(['/login']);

  }

} 