import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { environment } from '../../../environments/environment';
import { ApiResponse } from '../models/auth.models';

import {
  CareerChatbotRequest,
  CareerChatbotResponse
} from '../models/career-chatbot.models';

@Injectable({
  providedIn: 'root'
})
export class CareerChatbotService {

  private http = inject(HttpClient);

  private readonly chatbotUrl = `${environment.apiUrl}/chatbot`;

  sendMessage(
    request: CareerChatbotRequest
  ): Observable<ApiResponse<CareerChatbotResponse>> {

    return this.http.post<ApiResponse<CareerChatbotResponse>>(
      `${this.chatbotUrl}/message`,
      request
    );
  }
}
