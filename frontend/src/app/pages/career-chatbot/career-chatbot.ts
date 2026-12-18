
import { DatePipe } from '@angular/common';
import { Component, ElementRef, ViewChild } from '@angular/core';
import { FormsModule } from '@angular/forms';

interface ChatMessage {
  role: 'user' | 'assistant';
  content: string;
  time: Date;
}

@Component({
  selector: 'app-career-chatbot',
  standalone: true,
  imports: [FormsModule, DatePipe],
  templateUrl: './career-chatbot.html',
  styleUrl: './career-chatbot.scss',
})
export class CareerChatbot {
  @ViewChild('chatMessages') chatMessages!: ElementRef<HTMLDivElement>;

  userMessage = '';
  isLoading = false;

  messages: ChatMessage[] = [
    {
      role: 'assistant',
      content:
        'Hello! 👋 I am your AI Career Assistant. Ask me anything about career planning, programming, interviews, resumes, or job preparation.',
      time: new Date(),
    },
  ];

  suggestedQuestions = [
    'How can I become a Java Full Stack Developer?',
    'What are the most important Spring Boot interview topics?',
    'How should I prepare for my first technical interview?',
    'Which skills are in demand for freshers?',
  ];

  sendMessage(): void {
    const message = this.userMessage.trim();

    if (!message || this.isLoading) return;

    this.messages.push({
      role: 'user',
      content: message,
      time: new Date(),
    });

    this.userMessage = '';
    this.isLoading = true;

    // Temporary response until backend AI integration.
    setTimeout(() => {
      this.messages.push({
        role: 'assistant',
        content:
          'Thanks for your question! AI-powered career guidance will be connected through the backend in the next integration phase.',
        time: new Date(),
      });

      this.isLoading = false;
      this.scrollToBottom();
    }, 800);

    this.scrollToBottom();
  }

  askSuggestion(question: string): void {
    this.userMessage = question;
    this.sendMessage();
  }

  clearChat(): void {
    this.messages = [
      {
        role: 'assistant',
        content:
          'Hello again! 👋 Your new conversation has started. How can I help with your career today?',
        time: new Date(),
      },
    ];
  }

  private scrollToBottom(): void {
    setTimeout(() => {
      if (this.chatMessages) {
        const element = this.chatMessages.nativeElement;
        element.scrollTop = element.scrollHeight;
      }
    }, 50);
  }
}
