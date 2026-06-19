import { Component, OnInit, inject, signal, computed } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { AuthService } from '../../core/services/auth.service';
import { ApiService, OperacionCambio } from '../../core/services/api.service';

@Component({
  selector: 'app-history',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './history.component.html',
  styleUrls: ['./history.component.scss']
})
export class HistoryComponent implements OnInit {

  private auth = inject(AuthService);
  private api = inject(ApiService);

  operaciones = signal<OperacionCambio[]>([]);
  loading = signal(true);
  filterMoneda = signal<string>('ALL');

  readonly username = this.auth.currentUser;
  readonly userId = this.auth.currentUserId;

  readonly monedas = ['ALL', 'USD', 'PEN', 'EUR', 'COP', 'MXN', 'BRL', 'GBP'];

  filtradas = computed(() => {
    const f = this.filterMoneda();
    const all = this.operaciones();
    return f === 'ALL' ? all : all.filter(op => op.monedaOrigen === f || op.monedaDestino === f);
  });

  ngOnInit(): void {
    const uid = this.userId();
    if (uid) {
      this.api.getOperacionesByUsuario(uid).subscribe({
        next: ops => { this.operaciones.set(ops); this.loading.set(false); },
        error: () => this.loading.set(false)
      });
    } else {
      this.loading.set(false);
    }
  }

  setFilter(f: string): void {
    this.filterMoneda.set(f);
  }

  logout(): void {
    this.auth.logout();
  }

  formatMonto(val: number): string {
    return Number(val).toLocaleString('es-EC', { minimumFractionDigits: 2, maximumFractionDigits: 2 });
  }
}
