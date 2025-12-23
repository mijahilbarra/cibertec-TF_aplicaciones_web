import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { API_BASE } from '../config';
import { Label, Post, RankingPost, RankingUser } from '../models';

interface PostPayload {
  title: string;
  content: string;
  labelId?: number | null;
  labelName?: string | null;
}

@Injectable({ providedIn: 'root' })
export class PostService {
  constructor(private http: HttpClient) {}

  getPublicPosts(): Observable<Post[]> {
    return this.http.get<Post[]>(`${API_BASE}/posts/public`);
  }

  getLabels(): Observable<Label[]> {
    return this.http.get<Label[]>(`${API_BASE}/labels`);
  }

  getPublicPost(postId: number): Observable<Post> {
    return this.http.get<Post>(`${API_BASE}/posts/public/${postId}`);
  }

  getMyPosts(): Observable<Post[]> {
    return this.http.get<Post[]>(`${API_BASE}/posts`);
  }

  createPost(payload: PostPayload): Observable<Post> {
    return this.http.post<Post>(`${API_BASE}/posts`, payload);
  }

  updatePost(postId: number, payload: PostPayload): Observable<Post> {
    return this.http.put<Post>(`${API_BASE}/posts/${postId}`, payload);
  }

  deletePost(postId: number): Observable<void> {
    return this.http.delete<void>(`${API_BASE}/posts/${postId}`);
  }

  likePost(postId: number): Observable<Post> {
    return this.http.post<Post>(`${API_BASE}/posts/${postId}/like`, {});
  }

  getRankingByLikes(): Observable<RankingPost[]> {
    return this.http.get<RankingPost[]>(`${API_BASE}/dashboard/ranking/likes`);
  }

  getRankingByUsers(): Observable<RankingUser[]> {
    return this.http.get<RankingUser[]>(`${API_BASE}/dashboard/ranking/users`);
  }
}
