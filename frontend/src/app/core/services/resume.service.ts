import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { environment } from '../../../environments/environment';
import { ApiResponse } from '../models/auth.models';
import { ResumeUploadResponse } from '../models/resume.models';

@Injectable({
  providedIn: 'root'
})
export class ResumeService {

  private http = inject(HttpClient);

  private readonly resumeUrl = `${environment.apiUrl}/resume`;

  uploadResume(file: File): Observable<ApiResponse<ResumeUploadResponse>> {

    const formData = new FormData();

    formData.append('file', file);

    return this.http.post<ApiResponse<ResumeUploadResponse>>(
      `${this.resumeUrl}/upload`,
      formData
    );
  }
}
