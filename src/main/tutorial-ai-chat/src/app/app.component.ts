import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ChatService, Tutorial } from './chat.service';

interface ChatMessage {
  sender: 'user' | 'ai';
  text: string;
  tutorials?: Tutorial[];
}

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [FormsModule],
  template: `
    <div class="chat-container">
      <header class="chat-header">
        <h2>Tutorials AI Assistant</h2>
        <span class="subtitle">Structured JSON & Memory Enabled</span>
      </header>

      <div class="messages-box">
        @for (msg of messages(); track $index) {
          <div class="message" [class.user]="msg.sender === 'user'" [class.ai]="msg.sender === 'ai'">
            <div class="bubble">
              <div>{{ msg.text }}</div>

              @if (msg.tutorials && msg.tutorials.length > 0) {
                <table class="tutorials-table">
                  <thead>
                    <tr>
                      <th>ID</th>
                      <th>Title</th>
                      <th>Description</th>
                      <th>Status</th>
                    </tr>
                  </thead>
                  <tbody>
                    @for (t of msg.tutorials; track t.id) {
                      <tr>
                        <td>{{ t.id }}</td>
                        <td><strong>{{ t.title }}</strong></td>
                        <td>{{ t.description }}</td>
                        <td>
                          <span class="badge" [class.published]="t.published">
                            {{ t.published ? 'Published' : 'Draft' }}
                          </span>
                        </td>
                      </tr>
                    }
                  </tbody>
                </table>
              }
            </div>
          </div>
        }

        @if (loading()) {
          <div class="message ai">
            <div class="bubble typing">Thinking & checking tutorials...</div>
          </div>
        }
      </div>

      <form class="input-area" (ngSubmit)="sendMessage()">
        <input
          type="text"
          [(ngModel)]="promptText"
          name="prompt"
          placeholder="e.g., List all tutorials, then say 'Delete the first one'"
          [disabled]="loading()"
          required
        />
        <button type="submit" [disabled]="loading() || !promptText.trim()">Send</button>
      </form>
    </div>
  `,
  styleUrl: './app.component.css'
})
export class AppComponent {
  private chatService = inject(ChatService);

  promptText = '';
  loading = signal(false);
  messages = signal<ChatMessage[]>([
    { sender: 'ai', text: 'Hi! Ask me to list, search, add, or delete tutorials—I will remember our conversation.' }
  ]);

  sendMessage(): void {
    const prompt = this.promptText.trim();
    if (!prompt || this.loading()) return;

    this.messages.update(msgs => [...msgs, { sender: 'user', text: prompt }]);
    this.promptText = '';
    this.loading.set(true);

    this.chatService.sendPrompt(prompt).subscribe({
      next: (res) => {
        this.messages.update(msgs => [
          ...msgs,
          { sender: 'ai', text: res.message, tutorials: res.tutorials ?? [] }
        ]);
        this.loading.set(false);
      },
      error: (err) => {
        console.error(err);
        this.messages.update(msgs => [
          ...msgs,
          { sender: 'ai', text: 'Error connecting to backend. Check Spring Boot logs.' }
        ]);
        this.loading.set(false);
      }
    });
  }
}
