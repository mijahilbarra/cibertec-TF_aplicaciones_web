import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { BehaviorSubject, Observable, tap } from 'rxjs';
import { API_BASE } from '../config';
import { AuthResponse, User } from '../models';

interface LoginPayload {
  login: string;
  password: string;
}

interface RegisterPayload {
  username: string;
  email: string;
  password: string;
  displayName?: string;
}

interface OAuthPayload {
  provider: string;
  email: string;
  displayName?: string;
}

@Injectable({ providedIn: 'root' })
export class AuthService {
  private readonly tokenKey = 'postapp_token';
  private readonly userKey = 'postapp_user';
  private readonly userSubject = new BehaviorSubject<User | null>(this.loadUser());

  readonly user$ = this.userSubject.asObservable();

  constructor(private http: HttpClient) {}

  login(payload: LoginPayload): Observable<AuthResponse> {
    return this.http
      .post<AuthResponse>(`${API_BASE}/auth/login`, payload)
      .pipe(tap((response) => this.storeSession(response)));
  }

  register(payload: RegisterPayload): Observable<AuthResponse> {
    return this.http
      .post<AuthResponse>(`${API_BASE}/auth/register`, payload)
      .pipe(tap((response) => this.storeSession(response)));
  }

  oauthDemoLogin(): Observable<AuthResponse> {
    const payload: OAuthPayload = {
      provider: 'demo',
      email: 'demo@landing.local',
      displayName: 'Usuario demo'
    };
    return this.http
      .post<AuthResponse>(`${API_BASE}/auth/oauth`, payload)
      .pipe(tap((response) => this.storeSession(response)));
  }

  logout(): void {
    localStorage.removeItem(this.tokenKey);
    localStorage.removeItem(this.userKey);
    this.userSubject.next(null);
  }

  getToken(): string | null {
    return localStorage.getItem(this.tokenKey);
  }

  isLoggedIn(): boolean {
    return Boolean(this.getToken());
  }

  isAdmin(): boolean {
    const user = this.userSubject.value;
    return Boolean(user && user.email && user.email.toLowerCase() === 'mijahilbarra@gmail.com');
  }

  getCurrentUser(): User | null {
    return this.userSubject.value;
  }

  private storeSession(response: AuthResponse): void {
    localStorage.setItem(this.tokenKey, response.token);
    localStorage.setItem(this.userKey, JSON.stringify(response.user));
    this.userSubject.next(response.user);
  }

  private loadUser(): User | null {
    const raw = localStorage.getItem(this.userKey);
    if (!raw) {
      return null;
    }
    try {
      return JSON.parse(raw) as User;
    } catch {
      return null;
    }
  }
}
