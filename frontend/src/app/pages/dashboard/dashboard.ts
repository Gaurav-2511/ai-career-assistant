
import { NgClass } from '@angular/common';
import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-dashboard',
  imports: [NgClass, RouterLink],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.scss',
})
export class Dashboard {

  // Dashboard Statistics
  stats = [
    {
      title: 'Resume Score',
      value: '85%',
      change: '+12%',
      description: 'Compared to last analysis',
      icon: 'bi-file-earmark-person',
      color: 'purple'
    },
    {
      title: 'Jobs Matched',
      value: '24',
      change: '+8',
      description: 'Relevant job opportunities',
      icon: 'bi-briefcase',
      color: 'blue'
    },
    {
      title: 'Skills Identified',
      value: '18',
      change: '+4',
      description: 'Skills found in your resume',
      icon: 'bi-lightning-charge',
      color: 'orange'
    },
    {
      title: 'Interviews Practiced',
      value: '12',
      change: '+3',
      description: 'Practice sessions completed',
      icon: 'bi-chat-square-text',
      color: 'green'
    }
  ];

  // Skills Overview
  skills = [
    { name: 'Java', percentage: 90, color: 'purple' },
    { name: 'Spring Boot', percentage: 80, color: 'blue' },
    { name: 'Angular', percentage: 75, color: 'orange' },
    { name: 'SQL', percentage: 65, color: 'green' }
  ];

  // Recent Activities
  activities = [
    {
      title: 'Resume Analysis Completed',
      description: 'Your resume received a score of 85%.',
      time: '2 hours ago',
      icon: 'bi-file-earmark-check',
      color: 'purple'
    },
    {
      title: 'New Job Matches Found',
      description: '8 new jobs match your profile.',
      time: 'Yesterday',
      icon: 'bi-briefcase',
      color: 'blue'
    },
    {
      title: 'Skill Gap Analysis',
      description: 'Your skill gap report is ready.',
      time: '2 days ago',
      icon: 'bi-bar-chart-line',
      color: 'orange'
    }
  ];

  // Quick AI Tools
  aiTools = [
    {
      title: 'Resume Analyzer',
      description: 'Analyze your resume and improve your ATS score.',
      icon: 'bi-file-earmark-person',
      color: 'purple',
      label: 'Analyze Resume',
      route: '/resume-analyzer'
    },
    {
      title: 'Job Match',
      description: 'Find jobs that match your skills and experience.',
      icon: 'bi-briefcase',
      color: 'blue',
      label: 'Find Jobs',
      route: '/job-match'
    },
    {
      title: 'Skill Gap Analyzer',
      description: 'Discover missing skills and improve your profile.',
      icon: 'bi-graph-up-arrow',
      color: 'orange',
      label: 'Analyze Skills',
      route: '/skill-gap'
    },
    {
      title: 'Interview Preparation',
      description: 'Practice interview questions with AI assistance.',
      icon: 'bi-chat-square-text',
      color: 'green',
      label: 'Start Practice',
      route: '/interview-prep'
    }
  ];

}
