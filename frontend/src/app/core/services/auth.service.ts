import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, tap } from 'rxjs';

import { environment } from '../../../environments/environment';

import {
  ApiResponse,
  RegisterRequest,
  LoginRequest,
  UserResponse,
  LoginResponse
} from '../models/auth.models';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private http = inject(HttpClient);

  private readonly authUrl = `${environment.apiUrl}/auth`;

  // User Registration
  register(request: RegisterRequest): Observable<ApiResponse<UserResponse>> {
    return this.http.post<ApiResponse<UserResponse>>(
      `${this.authUrl}/register`,
      request
    );
  }

  // User Login
  login(request: LoginRequest): Observable<ApiResponse<LoginResponse>> {
    return this.http
      .post<ApiResponse<LoginResponse>>(
        `${this.authUrl}/login`,
        request
      )
      .pipe(
        tap(response => {
          if (response.success && response.data.token) {
            sessionStorage.setItem('access_token', response.data.token);
          }
        })
      );
  }

  // Get Logged-in User
  getCurrentUser(): Observable<ApiResponse<UserResponse>> {
    return this.http.get<ApiResponse<UserResponse>>(
      `${this.authUrl}/me`
    );
  }

  // Update User Profile
  updateProfile(request: { name: string; email: string }): Observable<ApiResponse<LoginResponse>> {
    return this.http
      .put<ApiResponse<LoginResponse>>(
        `${this.authUrl}/profile`,
        request
      )
      .pipe(
        tap(response => {
          if (response.success && response.data.token) {
            sessionStorage.setItem('access_token', response.data.token);
          }
        })
      );
  }

  // Logout
  logout(): void {
    sessionStorage.removeItem('access_token');
  }

  // Check Login Status
  isLoggedIn(): boolean {
    return !!sessionStorage.getItem('access_token');
  }
}