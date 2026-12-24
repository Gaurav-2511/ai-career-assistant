import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { environment } from '../../../environments/environment';
import { ApiResponse } from '../models/auth.models';
import { JobMatchAnalysisResponse } from '../models/job-match.models';

@Injectable({
  providedIn: 'root',
})
export class JobMatchService {
  private http = inject(HttpClient);

  private readonly jobMatchUrl = `${environment.apiUrl}/job-match`;

  analyzeJobMatch(
    file: File,
    jobDescription: string
  ): Observable<ApiResponse<JobMatchAnalysisResponse>> {
    const formData = new FormData();

    formData.append('file', file);

    const request = new Blob(
      [JSON.stringify({ jobDescription })],
      { type: 'application/json' }
    );

    formData.append('request', request);

    return this.http.post<ApiResponse<JobMatchAnalysisResponse>>(
      `${this.jobMatchUrl}/analyze`,
      formData
    );
  }
}
