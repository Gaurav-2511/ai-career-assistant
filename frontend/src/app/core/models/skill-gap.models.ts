export interface SkillGapAnalysisResponse {
  targetRole: string;
  experienceLevel: string;
  currentSkills: string[];
  requiredSkills: string[];
  matchedSkills: string[];
  missingSkills: MissingSkill[];
  learningRecommendations: LearningRecommendation[];
  learningRoadmap: LearningRoadmapStep[];
  careerReadiness: string;
}

export interface MissingSkill {
  skillName: string;
  priority: string;
  reason: string;
}

export interface LearningRecommendation {
  skillName: string;
  learningObjective: string;
  estimatedDuration: string;
  priority: string;
}

export interface LearningRoadmapStep {
  phase: string;
  duration: string;
  topics: string[];
  expectedOutcome: string;
}