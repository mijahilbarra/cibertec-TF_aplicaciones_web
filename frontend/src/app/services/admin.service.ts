import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { API_BASE } from '../config';
import { Post, User } from '../models';

@Injectable({ providedIn: 'root' })
export class AdminService {
  constructor(private http: HttpClient) {}

  getUsers(): Observable<User[]> {
    return this.http.get<User[]>(`${API_BASE}/admin/users`);
  }

  getAllPosts(): Observable<Post[]> {
    return this.http.get<Post[]>(`${API_BASE}/admin/posts`);
  }

  deletePost(postId: number): Observable<void> {
    return this.http.delete<void>(`${API_BASE}/admin/posts/${postId}`);
  }
}
