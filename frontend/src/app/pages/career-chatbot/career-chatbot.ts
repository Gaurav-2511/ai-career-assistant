
import { DatePipe } from '@angular/common';
import { Component, ElementRef, ViewChild, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { CareerChatbotService } from '../../core/services/career-chatbot.service';
import { CareerChatbotHistoryMessage } from '../../core/models/career-chatbot.models';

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

  private chatbotService = inject(CareerChatbotService);

  @ViewChild('chatMessages')
  chatMessages!: ElementRef<HTMLDivElement>;

  // Reactive state using Angular Signals
  userMessage = signal('');

  isLoading = signal(false);

  errorMessage = signal('');

  messages = signal<ChatMessage[]>([
    {
      role: 'assistant',
      content:
        'Hello! 👋 I am your AI Career Assistant. Ask me anything about career planning, programming, interviews, resumes, or job preparation.',
      time: new Date(),
    },
  ]);

  suggestedQuestions = [
    'How can I become a Java Full Stack Developer?',
    'What are the most important Spring Boot interview topics?',
    'How should I prepare for my first technical interview?',
    'Which skills are in demand for freshers?',
  ];

  sendMessage(): void {

    const message = this.userMessage().trim();

    if (!message || this.isLoading()) {
      return;
    }

    this.errorMessage.set('');

    // Prepare previous conversation history.
    const conversationHistory: CareerChatbotHistoryMessage[] =
      this.messages()
        .slice(-20)
        .map((msg) => ({
          role: msg.role,
          content: msg.content,
        }));

    // Add user's message.
    this.messages.update((currentMessages) => [
      ...currentMessages,
      {
        role: 'user',
        content: message,
        time: new Date(),
      },
    ]);

    this.userMessage.set('');
    this.isLoading.set(true);

    this.chatbotService.sendMessage({
      message,
      conversationHistory,
    }).subscribe({

      next: (response) => {

        const reply = this.extractReply(response.data?.reply);

        this.messages.update((currentMessages) => [
          ...currentMessages,
          {
            role: 'assistant',
            content: reply,
            time: new Date(),
          },
        ]);

        this.isLoading.set(false);
        this.scrollToBottom();
      },

      error: (error) => {

        console.error('Career chatbot error:', error);

        this.errorMessage.set(
          'Unable to connect to the AI Career Assistant. Please try again.'
        );

        this.messages.update((currentMessages) => [
          ...currentMessages,
          {
            role: 'assistant',
            content:
              'Sorry, I could not generate a response right now. Please try again.',
            time: new Date(),
          },
        ]);

        this.isLoading.set(false);
        this.scrollToBottom();
      },
    });

    this.scrollToBottom();
  }

  private extractReply(reply: string | undefined): string {

    if (!reply || !reply.trim()) {
      return 'Sorry, I received an empty response. Please try again.';
    }

    try {

      const parsed = JSON.parse(reply);

      if (typeof parsed.response === 'string') {
        return parsed.response;
      }

      if (typeof parsed.reply === 'string') {
        return parsed.reply;
      }

    } catch {
      // Return normal text if Gemini does not return JSON.
    }

    return reply;
  }

  askSuggestion(question: string): void {

    this.userMessage.set(question);

    this.sendMessage();
  }

  clearChat(): void {

    this.messages.set([
      {
        role: 'assistant',
        content:
          'Hello again! 👋 Your new conversation has started. How can I help with your career today?',
        time: new Date(),
      },
    ]);

    this.userMessage.set('');
    this.errorMessage.set('');
    this.isLoading.set(false);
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
