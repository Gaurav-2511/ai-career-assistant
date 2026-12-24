export interface CareerChatbotHistoryMessage {
  role: 'user' | 'assistant';
  content: string;
}

export interface CareerChatbotRequest {
  message: string;
  conversationHistory: CareerChatbotHistoryMessage[];
}

export interface CareerChatbotResponse {
  reply: string;
}
