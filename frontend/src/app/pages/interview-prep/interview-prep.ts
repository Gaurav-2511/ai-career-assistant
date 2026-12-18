
import { Component } from '@angular/core';

@Component({
  selector: 'app-interview-prep',
  standalone: true,
  imports: [],
  templateUrl: './interview-prep.html',
  styleUrl: './interview-prep.scss',
})
export class InterviewPrep {
  targetRole = '';
  experienceLevel = '';
  interviewType = '';
  difficulty = '';
  errorMessage = '';
  statusMessage = '';

  startPreparation(): void {
    this.errorMessage = '';
    this.statusMessage = '';

    if (!this.targetRole.trim()) {
      this.errorMessage = 'Please enter your target job role.';
      return;
    }

    if (!this.experienceLevel) {
      this.errorMessage = 'Please select your experience level.';
      return;
    }

    if (!this.interviewType) {
      this.errorMessage = 'Please select interview type.';
      return;
    }

    if (!this.difficulty) {
      this.errorMessage = 'Please select difficulty level.';
      return;
    }

    this.statusMessage =
      'Your interview preferences are ready. AI interview preparation will be connected in the next integration step.';
  }
}
