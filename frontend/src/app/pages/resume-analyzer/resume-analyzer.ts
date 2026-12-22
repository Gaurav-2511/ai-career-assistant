import { Component, inject, signal } from '@angular/core';

import { ResumeService } from '../../core/services/resume.service';
import { ResumeAnalysisResponse } from '../../core/models/resume.models';

@Component({
  selector: 'app-resume-analyzer',
  standalone: true,
  imports: [],
  templateUrl: './resume-analyzer.html',
  styleUrl: './resume-analyzer.scss',
})
export class ResumeAnalyzer {

  private resumeService = inject(ResumeService);

  selectedFile: File | null = null;
  isDragging = false;

  // Angular Signals
  isLoading = signal(false);
  errorMessage = signal('');
  statusMessage = signal('');
  analysisData = signal<ResumeAnalysisResponse | null>(null);

  private readonly maxFileSize = 5 * 1024 * 1024;

  onFileSelected(event: Event): void {
    const input = event.target as HTMLInputElement;
    const file = input.files?.[0];

    if (file) {
      this.validateAndSetFile(file);
    }
  }

  onDragOver(event: DragEvent): void {
    event.preventDefault();
    this.isDragging = true;
  }

  onDragLeave(event: DragEvent): void {
    event.preventDefault();
    this.isDragging = false;
  }

  onDrop(event: DragEvent): void {
    event.preventDefault();
    this.isDragging = false;

    const file = event.dataTransfer?.files[0];

    if (file) {
      this.validateAndSetFile(file);
    }
  }

  private validateAndSetFile(file: File): void {

    this.errorMessage.set('');
    this.statusMessage.set('');
    this.analysisData.set(null);

    const extension = file.name.split('.').pop()?.toLowerCase();
    const allowedExtensions = ['pdf', 'docx'];

    if (!extension || !allowedExtensions.includes(extension)) {
      this.selectedFile = null;
      this.errorMessage.set('Only PDF and DOCX files are allowed.');
      return;
    }

    if (file.size > this.maxFileSize) {
      this.selectedFile = null;
      this.errorMessage.set('File size must not exceed 5 MB.');
      return;
    }

    if (file.size === 0) {
      this.selectedFile = null;
      this.errorMessage.set('The selected file is empty.');
      return;
    }

    this.selectedFile = file;
  }

  removeFile(input: HTMLInputElement): void {

    this.selectedFile = null;
    this.errorMessage.set('');
    this.statusMessage.set('');
    this.analysisData.set(null);

    input.value = '';
  }

  formatFileSize(size: number): string {

    if (size < 1024 * 1024) {
      return `${(size / 1024).toFixed(1)} KB`;
    }

    return `${(size / (1024 * 1024)).toFixed(2)} MB`;
  }

  analyzeResume(): void {

    if (!this.selectedFile || this.isLoading()) {
      return;
    }

    this.isLoading.set(true);
    this.errorMessage.set('');
    this.statusMessage.set('');
    this.analysisData.set(null);

    this.resumeService.uploadAndAnalyzeResume(this.selectedFile).subscribe({

      next: (response) => {

        this.isLoading.set(false);

        if (response.success) {

          this.analysisData.set(response.data);
          this.statusMessage.set(response.message);

        } else {

          this.errorMessage.set(response.message);

        }
      },

      error: (error) => {

        this.isLoading.set(false);

        this.errorMessage.set(
          error.error?.message ||
          'Unable to analyze resume. Please try again.'
        );
      }
    });
  }
}
