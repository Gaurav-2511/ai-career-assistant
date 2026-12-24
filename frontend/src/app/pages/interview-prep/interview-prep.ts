import { Component, inject, signal } from '@angular/core';
import { finalize } from 'rxjs';

import { InterviewService } from '../../core/services/interview.service';

import {
  InterviewQuestion,
  InterviewQuestionResponse,
  InterviewAnswerEvaluationResponse
} from '../../core/models/interview.models';

@Component({
  selector: 'app-interview-prep',
  standalone: true,
  imports: [],
  templateUrl: './interview-prep.html',
  styleUrl: './interview-prep.scss',
})
export class InterviewPrep {

  private interviewService = inject(InterviewService);

  // Interview preferences
  targetRole = signal('');
  experienceLevel = signal('');
  interviewType = signal('');
  difficulty = signal('');

  // Messages
  errorMessage = signal('');
  statusMessage = signal('');

  // Loading states
  isGenerating = signal(false);
  isEvaluating = signal(false);

  // Generated questions
  interviewData = signal<InterviewQuestionResponse | null>(null);

  // Selected question
  selectedQuestionIndex = signal(0);
  candidateAnswer = signal('');

  // Evaluation result
  evaluationData = signal<InterviewAnswerEvaluationResponse | null>(null);

  // Generate interview questions
  startPreparation(): void {

    this.errorMessage.set('');
    this.statusMessage.set('');

    this.interviewData.set(null);
    this.evaluationData.set(null);
    this.candidateAnswer.set('');
    this.selectedQuestionIndex.set(0);

    if (!this.targetRole().trim()) {
      this.errorMessage.set('Please enter your target job role.');
      return;
    }

    if (!this.experienceLevel()) {
      this.errorMessage.set('Please select your experience level.');
      return;
    }

    if (!this.interviewType()) {
      this.errorMessage.set('Please select interview type.');
      return;
    }

    if (!this.difficulty()) {
      this.errorMessage.set('Please select difficulty level.');
      return;
    }

    const request = {
      targetRole: this.targetRole().trim(),
      experienceLevel: this.experienceLevel(),
      interviewType: this.interviewType(),
      difficulty: this.difficulty()
    };

    this.isGenerating.set(true);

    this.interviewService.generateQuestions(request)
      .pipe(
        finalize(() => this.isGenerating.set(false))
      )
      .subscribe({

        next: (response) => {

          this.interviewData.set(response.data);

          this.statusMessage.set(
            'Interview questions generated successfully!'
          );

        },

        error: () => {

          this.errorMessage.set(
            'Unable to generate interview questions. Please try again.'
          );

        }

      });
  }

  // Get selected question
  get selectedQuestion(): InterviewQuestion | null {

    const questions = this.interviewData()?.questions;

    if (!questions || questions.length === 0) {
      return null;
    }

    return questions[this.selectedQuestionIndex()] ?? null;
  }

  // Select another question
  selectQuestion(index: number): void {

    this.selectedQuestionIndex.set(index);
    this.candidateAnswer.set('');
    this.evaluationData.set(null);
    this.errorMessage.set('');
    this.statusMessage.set('');

  }

  // Evaluate candidate answer
  evaluateAnswer(): void {

    this.errorMessage.set('');
    this.statusMessage.set('');
    this.evaluationData.set(null);

    const question = this.selectedQuestion;

    if (!question) {
      this.errorMessage.set('Please select an interview question.');
      return;
    }

    if (!this.candidateAnswer().trim()) {
      this.errorMessage.set('Please enter your answer first.');
      return;
    }

    const request = {
      targetRole: this.targetRole().trim(),
      experienceLevel: this.experienceLevel(),
      difficulty: this.difficulty(),
      question: question.question,
      candidateAnswer: this.candidateAnswer().trim()
    };

    this.isEvaluating.set(true);

    this.interviewService.evaluateAnswer(request)
      .pipe(
        finalize(() => this.isEvaluating.set(false))
      )
      .subscribe({

        next: (response) => {

          this.evaluationData.set(response.data);

          this.statusMessage.set(
            'Your answer has been evaluated successfully!'
          );

        },

        error: () => {

          this.errorMessage.set(
            'Unable to evaluate your answer. Please try again.'
          );

        }

      });
  }

}