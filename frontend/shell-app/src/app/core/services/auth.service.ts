import { Injectable, signal, computed } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { Observable, tap } from 'rxjs';

interface LoginResponse {
  success: boolean;
  data: {
    token: string;
    username: string;
    userId: number;
    expiresIn: number;
  };
}

interface AuthState {
  token: string | null;
  username: string | null;
  userId: number | null;
}

@Injectable({ providedIn: 'root' })
export class AuthService {

  private readonly API = 'http://localhost:8080/api/auth';
  private readonly TOKEN_KEY = 'pb_token';

  private readonly _state = signal<AuthState>({
    token: localStorage.getItem(this.TOKEN_KEY),
    username: localStorage.getItem('pb_username'),
    userId: Number(localStorage.getItem('pb_userId')) || null
  });

  readonly isAuthenticated = computed(() => !!this._state().token);
  readonly currentUser = computed(() => this._state().username);
  readonly currentUserId = computed(() => this._state().userId);
  readonly token = computed(() => this._state().token);

  constructor(private http: HttpClient, private router: Router) {}

  login(username: string, password: string): Observable<LoginResponse> {
    return this.http.post<LoginResponse>(`${this.API}/login`, { username, password }).pipe(
      tap(res => {
        if (res.success) {
          const { token, username: u, userId } = res.data;
          localStorage.setItem(this.TOKEN_KEY, token);
          localStorage.setItem('pb_username', u);
          localStorage.setItem('pb_userId', String(userId));
          this._state.set({ token, username: u, userId });
        }
      })
    );
  }

  logout(): void {
    localStorage.removeItem(this.TOKEN_KEY);
    localStorage.removeItem('pb_username');
    localStorage.removeItem('pb_userId');
    this._state.set({ token: null, username: null, userId: null });
    this.router.navigate(['/login']);
  }
}
