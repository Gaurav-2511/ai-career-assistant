import { Routes } from '@angular/router';
import { DashboardLayout } from './layout/dashboard-layout/dashboard-layout';

export const routes: Routes = [
  {
    path: '',
    component: DashboardLayout,
    children: [
      {
        path: '',
        redirectTo: 'dashboard',
        pathMatch: 'full'
      },
      {
        path: 'dashboard',
        loadComponent: () =>
          import('./pages/dashboard/dashboard').then(
            (m) => m.Dashboard
          )
      },
      {
        path: 'resume-analyzer',
        loadComponent: () =>
          import('./pages/resume-analyzer/resume-analyzer').then(
            (m) => m.ResumeAnalyzer
          )
      },
      {
        path: 'job-match',
        loadComponent: () =>
          import('./pages/job-match/job-match').then(
            (m) => m.JobMatch
          )
      },
      {
        path: 'skill-gap',
        loadComponent: () =>
          import('./pages/skill-gap/skill-gap').then(
            (m) => m.SkillGap
          )
      },
      {
        path: 'interview-prep',
        loadComponent: () =>
          import('./pages/interview-prep/interview-prep').then(
            (m) => m.InterviewPrep
          )
      },
      {
        path: 'career-chatbot',
        loadComponent: () =>
          import('./pages/career-chatbot/career-chatbot').then(
            (m) => m.CareerChatbot
          )
      }
    ]
  },
  {
    path: '**',
    redirectTo: 'dashboard'
  }
];
