import { Component, inject, signal } from '@angular/core';
import { finalize } from 'rxjs';

import { JobMatchService } from '../../core/services/job-match.service';
import { JobMatchAnalysisResponse } from '../../core/models/job-match.models';

@Component({
  selector: 'app-job-match',
  standalone: true,
  imports: [],
  templateUrl: './job-match.html',
  styleUrl: './job-match.scss',
})
export class JobMatch {

  private readonly jobMatchService = inject(JobMatchService);

  // Form Signals
  selectedFile = signal<File | null>(null);
  jobDescription = signal('');

  // State Signals
  errorMessage = signal('');
  statusMessage = signal('');
  isLoading = signal(false);

  // AI Analysis Result
  analysisData = signal<JobMatchAnalysisResponse | null>(null);

  private readonly maxFileSize = 5 * 1024 * 1024;

  onFileSelected(event: Event): void {
    const input = event.target as HTMLInputElement;
    const file = input.files?.[0];

    if (!file) return;

    this.errorMessage.set('');
    this.statusMessage.set('');
    this.analysisData.set(null);

    const extension = file.name.split('.').pop()?.toLowerCase();

    if (!['pdf', 'docx'].includes(extension ?? '')) {
      this.selectedFile.set(null);
      this.errorMessage.set('Please upload a PDF or DOCX file.');
      input.value = '';
      return;
    }

    if (file.size > this.maxFileSize) {
      this.selectedFile.set(null);
      this.errorMessage.set('File size must not exceed 5 MB.');
      input.value = '';
      return;
    }

    if (file.size === 0) {
      this.selectedFile.set(null);
      this.errorMessage.set('The selected file is empty.');
      input.value = '';
      return;
    }

    this.selectedFile.set(file);
    this.statusMessage.set('Resume uploaded successfully!');
  }

  onJobDescriptionChange(value: string): void {
    this.jobDescription.set(value);
    this.errorMessage.set('');
    this.statusMessage.set('');
    this.analysisData.set(null);
  }

  removeFile(input: HTMLInputElement): void {
    this.selectedFile.set(null);
    input.value = '';
    this.errorMessage.set('');
    this.statusMessage.set('');
    this.analysisData.set(null);
  }

  formatFileSize(size: number): string {
    return size < 1024 * 1024
      ? `${(size / 1024).toFixed(1)} KB`
      : `${(size / (1024 * 1024)).toFixed(2)} MB`;
  }

  analyzeJobMatch(): void {
    this.errorMessage.set('');
    this.statusMessage.set('');
    this.analysisData.set(null);

    const file = this.selectedFile();
    const description = this.jobDescription().trim();

    if (!file) {
      this.errorMessage.set('Please upload your resume first.');
      return;
    }

    if (!description) {
      this.errorMessage.set('Please enter the job description.');
      return;
    }

    this.isLoading.set(true);
    this.statusMessage.set('AI is analyzing your resume against the job description...');

    this.jobMatchService
      .analyzeJobMatch(file, description)
      .pipe(
        finalize(() => this.isLoading.set(false))
      )
      .subscribe({
        next: (response) => {
          if (response.success && response.data) {
            this.analysisData.set(response.data);
            this.statusMessage.set('Job matching analysis completed successfully!');
          } else {
            this.errorMessage.set(
              response.message || 'Unable to analyze job match.'
            );
            this.statusMessage.set('');
          }
        },
        error: (error) => {
          this.errorMessage.set(
            error.error?.message ||
            'Something went wrong while analyzing your job match. Please try again.'
          );
          this.statusMessage.set('');
        },
      });
  }
}
