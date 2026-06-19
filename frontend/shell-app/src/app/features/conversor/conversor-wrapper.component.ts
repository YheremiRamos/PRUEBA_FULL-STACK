import { Component, OnInit, ElementRef, ViewChild, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { loadRemoteModule } from '@angular-architects/native-federation';
import { AuthService } from '../../core/services/auth.service';

@Component({
  selector: 'app-conversor-wrapper',
  standalone: true,
  imports: [CommonModule, RouterLink],
  template: `
    <div class="conversor-page">
      <header class="topbar">
        <div class="brand">
          <span class="brand-logo">BP</span>
          <span>Banco Pichincha</span>
        </div>
        <nav class="nav">
          <a routerLink="/dashboard" class="nav-link">Dashboard</a>
          <a routerLink="/history" class="nav-link">Historial</a>
          <a routerLink="/conversor" class="nav-link active">Conversor</a>
        </nav>
        <div class="user-area">
          <span class="username">{{ username() }}</span>
          <button class="btn btn-outline" (click)="logout()">Salir</button>
        </div>
      </header>
      <main class="content">
        <div class="page-title">
          <h2>Conversor de Moneda</h2>
          <p>Micro-frontend Vue 3 cargado via Module Federation</p>
        </div>
        @if (loading) {
          <div class="loading-mfe">Cargando componente remoto...</div>
        }
        @if (error) {
          <div class="error-mfe">
            <p>No se pudo cargar el conversor.</p>
            <small>Asegúrate que conversor-mfe está corriendo en http://localhost:3001</small>
          </div>
        }
        <div #mfeHost class="mfe-host"></div>
      </main>
    </div>
  `,
  styles: [`
    .conversor-page { min-height: 100vh; display: flex; flex-direction: column; }
    .topbar {
      background: var(--color-primary); color: white;
      padding: 0 32px; height: 64px; display: flex; align-items: center; gap: 32px;
      position: sticky; top: 0; z-index: 100; box-shadow: 0 2px 12px rgba(0,0,0,0.15);
    }
    .brand { display: flex; align-items: center; gap: 10px; font-weight: 700; font-size: 16px; }
    .brand-logo {
      background: var(--color-accent); color: var(--color-primary);
      width: 32px; height: 32px; border-radius: 8px;
      display: flex; align-items: center; justify-content: center; font-size: 12px; font-weight: 800;
    }
    .nav { display: flex; gap: 4px; flex: 1; }
    .nav-link {
      padding: 6px 16px; border-radius: 8px; font-size: 14px; color: rgba(255,255,255,0.7); transition: all 0.2s;
      &:hover, &.active { background: rgba(255,255,255,0.12); color: white; }
    }
    .user-area { display: flex; align-items: center; gap: 12px; }
    .username { font-size: 14px; color: rgba(255,255,255,0.85); }
    .content { flex: 1; padding: 32px; max-width: 900px; margin: 0 auto; width: 100%; }
    .page-title { margin-bottom: 28px; }
    .page-title h2 { font-size: 22px; font-weight: 700; color: var(--color-primary); }
    .page-title p { color: var(--color-text-light); font-size: 14px; margin-top: 4px; }
    .loading-mfe { color: var(--color-text-light); font-size: 14px; padding: 32px 0; text-align: center; }
    .error-mfe {
      background: #fef3c7; border: 1px solid #fde68a; border-radius: 12px; padding: 20px 24px;
      color: #92400e; font-size: 14px;
      small { display: block; margin-top: 6px; opacity: 0.8; }
    }
    .mfe-host { margin-top: 8px; }
  `]
})
export class ConversorWrapperComponent implements OnInit {

  @ViewChild('mfeHost', { static: true }) mfeHost!: ElementRef<HTMLDivElement>;

  private auth = inject(AuthService);
  readonly username = this.auth.currentUser;

  loading = true;
  error = false;

  ngOnInit(): void {
    this.loadConversor();
  }

  logout(): void {
    this.auth.logout();
  }

  private async loadConversor(): Promise<void> {
    try {
      const m = await loadRemoteModule('conversor', './ConversorApp');
      const { mount } = m as { mount: (el: HTMLElement) => void };
      mount(this.mfeHost.nativeElement);
      this.loading = false;
    } catch (e) {
      console.error('MFE load error:', e);
      this.loading = false;
      this.error = true;
    }
  }
}
