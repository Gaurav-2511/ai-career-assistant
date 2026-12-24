export interface InterviewQuestionRequest {
  targetRole: string;
  experienceLevel: string;
  interviewType: string;
  difficulty: string;
}

export interface InterviewQuestion {
  questionNumber: number;
  category: string;
  question: string;
  answerGuidance: string;
  keyPoints: string[];
}

export interface InterviewQuestionResponse {
  targetRole: string;
  experienceLevel: string;
  interviewType: string;
  difficulty: string;
  questions: InterviewQuestion[];
}

export interface InterviewAnswerEvaluationRequest {
  targetRole: string;
  experienceLevel: string;
  difficulty: string;
  question: string;
  candidateAnswer: string;
}

export interface InterviewAnswerEvaluationResponse {
  score: number;
  scoreLabel: string;
  strengths: string[];
  improvements: string[];
  improvedAnswer: string;
  overallFeedback: string;
}