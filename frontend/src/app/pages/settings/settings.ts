
import { Component, signal, inject, OnInit } from '@angular/core';
import { AuthService } from '../../core/services/auth.service';
import {
  AppearanceService,
  type AccentColor,
  type ThemeMode
} from '../../core/services/appearance.service';

@Component({
  selector: 'app-settings',
  imports: [],
  templateUrl: './settings.html',
  styleUrl: './settings.scss',
})
export class Settings implements OnInit {

  private authService = inject(AuthService);
  private appearanceService = inject(AppearanceService);

  activeSection = signal('profile');

  name = signal('');
  email = signal('');

  isLoading = signal(false);
  isSaving = signal(false);

  successMessage = signal('');
  errorMessage = signal('');

  // Appearance Settings
  theme = this.appearanceService.theme;
  accentColor = this.appearanceService.accentColor;

  appearanceSuccessMessage = signal('');

  themeOptions = [
    { id: 'light', label: 'Light Mode', icon: 'bi-sun' },
    { id: 'dark', label: 'Dark Mode', icon: 'bi-moon-stars' },
  ];

  accentColorOptions = [
    { id: 'purple', label: 'Purple', color: '#6c3ce9' },
    { id: 'blue', label: 'Blue', color: '#2563eb' },
    { id: 'green', label: 'Green', color: '#059669' },
    { id: 'pink', label: 'Pink', color: '#db2777' },
  ];

  settingsSections = [
    { id: 'profile', label: 'Profile Information', icon: 'bi-person' },
    { id: 'security', label: 'Account & Security', icon: 'bi-shield-lock' },
    { id: 'appearance', label: 'Appearance', icon: 'bi-palette' },
    { id: 'ai', label: 'AI Preferences', icon: 'bi-robot' },
    { id: 'notifications', label: 'Notifications', icon: 'bi-bell' },
  ];

  ngOnInit(): void {
    this.loadProfile();
  }

  setActiveSection(section: string): void {
    this.activeSection.set(section);
    this.successMessage.set('');
    this.errorMessage.set('');
    this.appearanceSuccessMessage.set('');
  }

  // Profile Settings

  loadProfile(): void {
    this.isLoading.set(true);

    this.authService.getCurrentUser().subscribe({
      next: (response) => {
        if (response.success && response.data) {
          this.name.set(response.data.name);
          this.email.set(response.data.email);
        }

        this.isLoading.set(false);
      },
      error: () => {
        this.errorMessage.set('Unable to load profile. Please try again.');
        this.isLoading.set(false);
      }
    });
  }

  updateName(value: string): void {
    this.name.set(value);
  }

  updateEmail(value: string): void {
    this.email.set(value);
  }

  saveProfile(): void {
    this.successMessage.set('');
    this.errorMessage.set('');

    if (!this.name().trim() || !this.email().trim()) {
      this.errorMessage.set('Name and email are required.');
      return;
    }

    this.isSaving.set(true);

    this.authService.updateProfile({
      name: this.name().trim(),
      email: this.email().trim()
    }).subscribe({
      next: (response) => {
        if (response.success) {
          this.name.set(response.data.name);
          this.email.set(response.data.email);
          this.successMessage.set('Profile updated successfully!');
        }

        this.isSaving.set(false);
      },
      error: (error) => {
        this.errorMessage.set(
          error.error?.message || 'Unable to update profile. Please try again.'
        );

        this.isSaving.set(false);
      }
    });
  }

  // Appearance Settings

  setTheme(value: ThemeMode): void {
    this.saveAppearance(this.appearanceService.setTheme(value));
  }

  setAccentColor(value: AccentColor): void {
    this.saveAppearance(this.appearanceService.setAccentColor(value));
  }

  private saveAppearance(saved: boolean): void {
    if (saved) {
      this.appearanceSuccessMessage.set(
        'Appearance settings saved successfully!'
      );
    } else {
      this.appearanceSuccessMessage.set(
        'Unable to save appearance settings.'
      );
    }
  }
}
