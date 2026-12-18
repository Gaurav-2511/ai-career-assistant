import { Component } from '@angular/core';

@Component({
  selector: 'app-skill-gap',
  standalone: true,
  imports: [],
  templateUrl: './skill-gap.html',
  styleUrl: './skill-gap.scss',
})
export class SkillGap {
  targetRole = '';
  currentSkills = '';
  experienceLevel = '';
  errorMessage = '';
  statusMessage = '';

  analyzeSkillGap(): void {
    this.errorMessage = '';
    this.statusMessage = '';

    if (!this.targetRole.trim()) {
      this.errorMessage = 'Please enter your target job role.';
      return;
    }

    if (!this.currentSkills.trim()) {
      this.errorMessage = 'Please enter your current skills.';
      return;
    }

    if (!this.experienceLevel) {
      this.errorMessage = 'Please select your experience level.';
      return;
    }

    this.statusMessage =
      'Your details are ready. AI skill gap analysis will be connected in the next integration step.';
  }
}
