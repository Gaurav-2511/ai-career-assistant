export interface JobMatchAnalysisResponse {
  matchPercentage: number;
  matchedSkills: string[];
  missingSkills: MissingSkill[];
  relevantExperience: string[];
  strengths: string[];
  improvementSuggestions: string[];
  overallFeedback: string;
}

export interface MissingSkill {
  skillName: string;
  importance: string;
  reason: string;
}
