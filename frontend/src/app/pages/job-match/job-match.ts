import { Component } from '@angular/core';

@Component({
  selector: 'app-job-match',
  standalone: true,
  imports: [],
  templateUrl: './job-match.html',
  styleUrl: './job-match.scss',
})
export class JobMatch {
  selectedFile: File | null = null;
  jobDescription = '';
  errorMessage = '';
  statusMessage = '';

  private readonly maxFileSize = 10 * 1024 * 1024;

  onFileSelected(event: Event): void {
    const input = event.target as HTMLInputElement;
    const file = input.files?.[0];

    if (!file) return;

    this.errorMessage = '';
    this.statusMessage = '';

    const extension = file.name.split('.').pop()?.toLowerCase();

    if (!['pdf', 'doc', 'docx'].includes(extension ?? '')) {
      this.selectedFile = null;
      this.errorMessage = 'Please upload a PDF, DOC or DOCX file.';
      return;
    }

    if (file.size > this.maxFileSize) {
      this.selectedFile = null;
      this.errorMessage = 'File size must be less than 10 MB.';
      return;
    }

    if (file.size === 0) {
      this.selectedFile = null;
      this.errorMessage = 'The selected file is empty.';
      return;
    }

    this.selectedFile = file;
  }

  removeFile(input: HTMLInputElement): void {
    this.selectedFile = null;
    input.value = '';
    this.errorMessage = '';
    this.statusMessage = '';
  }

  formatFileSize(size: number): string {
    return size < 1024 * 1024
      ? `${(size / 1024).toFixed(1)} KB`
      : `${(size / (1024 * 1024)).toFixed(2)} MB`;
  }

  analyzeJobMatch(): void {
    this.errorMessage = '';
    this.statusMessage = '';

    if (!this.selectedFile) {
      this.errorMessage = 'Please upload your resume first.';
      return;
    }

    if (!this.jobDescription.trim()) {
      this.errorMessage = 'Please enter the job description.';
      return;
    }

    this.statusMessage =
      'Your resume and job description are ready. AI matching will be connected in the next integration step.';
  }
}