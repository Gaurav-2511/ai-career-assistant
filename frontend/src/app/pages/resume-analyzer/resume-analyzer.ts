import { Component } from '@angular/core';

@Component({
  selector: 'app-resume-analyzer',
  standalone: true,
  imports: [],
  templateUrl: './resume-analyzer.html',
  styleUrl: './resume-analyzer.scss',
})
export class ResumeAnalyzer {
  selectedFile: File | null = null;
  isDragging = false;
  errorMessage = '';
  statusMessage = '';

  private readonly maxFileSize = 10 * 1024 * 1024;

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
    this.errorMessage = '';
    this.statusMessage = '';

    const extension = file.name.split('.').pop()?.toLowerCase();
    const allowedExtensions = ['pdf', 'doc', 'docx'];

    if (!extension || !allowedExtensions.includes(extension)) {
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
    this.errorMessage = '';
    this.statusMessage = '';
    input.value = '';
  }

  formatFileSize(size: number): string {
    if (size < 1024 * 1024) {
      return `${(size / 1024).toFixed(1)} KB`;
    }

    return `${(size / (1024 * 1024)).toFixed(2)} MB`;
  }

  analyzeResume(): void {
    if (!this.selectedFile) {
      return;
    }

    this.statusMessage =
      'Your resume is ready. AI analysis will be connected in the next integration step.';
  }
}