import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { environment } from '../../../environments/environment';
import { ApiResponse } from '../models/auth.models';
import { ResumeAnalysisResponse } from '../models/resume.models';

@Injectable({
  providedIn: 'root'
})
export class ResumeService {

  private http = inject(HttpClient);

  private readonly resumeUrl = `${environment.apiUrl}/resume`;

  uploadAndAnalyzeResume(
    file: File
  ): Observable<ApiResponse<ResumeAnalysisResponse>> {

    const formData = new FormData();

    formData.append('file', file);

    return this.http.post<ApiResponse<ResumeAnalysisResponse>>(
      `${this.resumeUrl}/upload-and-analyze`,
      formData
    );
  }
}
