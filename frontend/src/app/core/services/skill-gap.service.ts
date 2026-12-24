import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { environment } from '../../../environments/environment';
import { SkillGapAnalysisResponse } from '../models/skill-gap.models';

@Injectable({
  providedIn: 'root'
})
export class SkillGapService {

  private http = inject(HttpClient);

  private readonly skillGapUrl = `${environment.apiUrl}/skill-gap`;

  analyzeSkillGap(
    targetRole: string,
    currentSkills: string[],
    experienceLevel: string
  ): Observable<SkillGapAnalysisResponse> {

    const request = {
      targetRole,
      currentSkills,
      experienceLevel
    };

    return this.http.post<SkillGapAnalysisResponse>(
      `${this.skillGapUrl}/analyze`,
      request
    );
  }
}