import { Component, OnInit, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { AuthService } from '../../core/services/auth.service';
import { ApiService, GoRestUser, OperacionCambio } from '../../core/services/api.service';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.scss']
})
export class DashboardComponent implements OnInit {

  private auth = inject(AuthService);
  private api = inject(ApiService);

  user = signal<GoRestUser | null>(null);
  operaciones = signal<OperacionCambio[]>([]);
  userLoading = signal(true);
  opsLoading = signal(true);

  readonly username = this.auth.currentUser;
  readonly userId = this.auth.currentUserId;

  ngOnInit(): void {
    const uid = this.userId();
    if (uid) {
      this.api.getUser(uid).subscribe({
        next: u => { this.user.set(u); this.userLoading.set(false); },
        error: () => this.userLoading.set(false)
      });

      this.api.getOperacionesByUsuario(uid).subscribe({
        next: ops => {
          this.operaciones.set(ops.slice(0, 5));
          this.opsLoading.set(false);
        },
        error: () => this.opsLoading.set(false)
      });
    } else {
      this.userLoading.set(false);
      this.opsLoading.set(false);
    }
  }

  logout(): void {
    this.auth.logout();
  }

  formatMonto(val: number): string {
    return Number(val).toLocaleString('es-EC', { minimumFractionDigits: 2, maximumFractionDigits: 2 });
  }
}
