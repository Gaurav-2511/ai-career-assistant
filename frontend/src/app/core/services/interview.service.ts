import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { environment } from '../../../environments/environment';
import { ApiResponse } from '../models/auth.models';

import {
  InterviewQuestionRequest,
  InterviewQuestionResponse,
  InterviewAnswerEvaluationRequest,
  InterviewAnswerEvaluationResponse
} from '../models/interview.models';

@Injectable({
  providedIn: 'root'
})
export class InterviewService {

  private http = inject(HttpClient);

  private readonly interviewUrl =
    `${environment.apiUrl}/interview-prep`;

  generateQuestions(
    request: InterviewQuestionRequest
  ): Observable<ApiResponse<InterviewQuestionResponse>> {

    return this.http.post<ApiResponse<InterviewQuestionResponse>>(
      `${this.interviewUrl}/questions`,
      request
    );
  }

  evaluateAnswer(
    request: InterviewAnswerEvaluationRequest
  ): Observable<ApiResponse<InterviewAnswerEvaluationResponse>> {

    return this.http.post<ApiResponse<InterviewAnswerEvaluationResponse>>(
      `${this.interviewUrl}/evaluate`,
      request
    );
  }
}