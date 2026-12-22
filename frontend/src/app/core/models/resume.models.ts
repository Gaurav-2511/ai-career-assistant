export interface ResumeUploadResponse {
  fileName: string;
  contentType: string;
  fileSize: number;
  extractedText: string;
}

export interface ResumeAnalysisResponse {
  experienceLevel: string;
  technicalSkills: TechnicalSkills;
  strengths: string[];
  weaknessesAndSkillGaps: string[];
  recommendedSkills: RecommendedSkill[];
  resumeImprovementSuggestions: string[];
  overallFeedback: string;
  jobReadiness: string;
}

export interface TechnicalSkills {
  programmingLanguages: string[];
  backendTechnologies: string[];
  frontendTechnologies: string[];
  databases: string[];
  toolsAndPlatforms: string[];
  testingTechnologies: string[];
  otherRelevantSkills: string[];
}

export interface RecommendedSkill {
  skillName: string;
  priority: 'High' | 'Medium' | 'Low';
  reason: string;
}
