import { DOCUMENT } from '@angular/common';
import { inject, Injectable, signal } from '@angular/core';

export type ThemeMode = 'light' | 'dark';
export type AccentColor = 'purple' | 'blue' | 'green' | 'pink';

@Injectable({ providedIn: 'root' })
export class AppearanceService {
  private readonly document = inject(DOCUMENT);

  readonly theme = signal<ThemeMode>('light');
  readonly accentColor = signal<AccentColor>('purple');

  initialize(): void {
    const savedTheme = this.readPreference('app-theme');
    const savedAccent = this.readPreference('app-accent');

    this.theme.set(savedTheme === 'dark' ? 'dark' : 'light');
    this.accentColor.set(this.isAccentColor(savedAccent) ? savedAccent : 'purple');
    this.applyAppearance();
  }

  setTheme(value: ThemeMode): boolean {
    this.theme.set(value);
    return this.save();
  }

  setAccentColor(value: AccentColor): boolean {
    this.accentColor.set(value);
    return this.save();
  }

  private save(): boolean {
    this.applyAppearance();

    const storage = this.getStorage();
    if (!storage) {
      return false;
    }

    try {
      storage.setItem('app-theme', this.theme());
      storage.setItem('app-accent', this.accentColor());
      return true;
    } catch {
      return false;
    }
  }

  private getStorage(): Storage | null {
    try {
      return this.document.defaultView?.localStorage ?? null;
    } catch {
      return null;
    }
  }

  private readPreference(key: string): string | null {
    try {
      return this.getStorage()?.getItem(key) ?? null;
    } catch {
      return null;
    }
  }

  private isAccentColor(value: string | null): value is AccentColor {
    return (
      value === 'blue' ||
      value === 'green' ||
      value === 'pink' ||
      value === 'purple'
    );
  }

  private applyAppearance(): void {
    const root = this.document.documentElement;
    root.setAttribute('data-theme', this.theme());
    root.setAttribute('data-accent', this.accentColor());
  }
}
