
import { Component, inject, signal } from '@angular/core';
import { finalize } from 'rxjs';

import { SkillGapService } from '../../core/services/skill-gap.service';
import { SkillGapAnalysisResponse } from '../../core/models/skill-gap.models';

@Component({
  selector: 'app-skill-gap',
  standalone: true,
  imports: [],
  templateUrl: './skill-gap.html',
  styleUrl: './skill-gap.scss',
})
export class SkillGap {

  private skillGapService = inject(SkillGapService);

  targetRole = signal('');
  currentSkills = signal('');
  experienceLevel = signal('');

  errorMessage = signal('');
  statusMessage = signal('');

  isLoading = signal(false);

  analysisData = signal<SkillGapAnalysisResponse | null>(null);

  analyzeSkillGap(): void {

    this.errorMessage.set('');
    this.statusMessage.set('');
    this.analysisData.set(null);

    const targetRole = this.targetRole().trim();
    const currentSkills = this.currentSkills().trim();
    const experienceLevel = this.experienceLevel();

    if (!targetRole) {
      this.errorMessage.set('Please enter your target job role.');
      return;
    }

    if (!currentSkills) {
      this.errorMessage.set('Please enter your current skills.');
      return;
    }

    if (!experienceLevel) {
      this.errorMessage.set('Please select your experience level.');
      return;
    }

    const skills = currentSkills
      .split(',')
      .map(skill => skill.trim())
      .filter(skill => skill.length > 0);

    if (skills.length === 0) {
      this.errorMessage.set('Please enter at least one valid skill.');
      return;
    }

    this.isLoading.set(true);

    this.skillGapService
      .analyzeSkillGap(targetRole, skills, experienceLevel)
      .pipe(
        finalize(() => {
          this.isLoading.set(false);
        })
      )
      .subscribe({
        next: (response) => {
          this.analysisData.set(response);
          this.statusMessage.set('Your AI skill gap analysis is ready!');
        },
        error: (error) => {
          console.error('Skill gap analysis failed:', error);

          this.errorMessage.set(
            error?.error?.message ||
            'Unable to analyze your skill gap. Please try again.'
          );
        }
      });
  }
}
