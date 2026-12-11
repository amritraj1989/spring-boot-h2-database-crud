import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Tutorial {
  id: number;
  title: string;
  description: string;
  published: boolean;
}

export interface ChatResponse {
  message: string;
  tutorials: Tutorial[];
}

@Injectable({
  providedIn: 'root'
})
export class ChatService {
  private http = inject(HttpClient);
  private apiUrl = 'http://localhost:8080/api/ai/chat';
  private conversationId = crypto.randomUUID();

  sendPrompt(prompt: string): Observable<ChatResponse> {
    const headers = new HttpHeaders({
      'X-Conversation-Id': this.conversationId
    });
    return this.http.post<ChatResponse>(this.apiUrl, { prompt }, { headers });
  }
}
