import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { MarkdownPipe } from '../../shared/markdown.pipe';
import { PostService } from '../../services/post.service';
import { AuthService } from '../../services/auth.service';
import { Post } from '../../models';

interface PostComment {
  id: string;
  authorName: string;
  content: string;
  createdAt: string;
}

@Component({
  selector: 'app-post-detail',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink, MarkdownPipe],
  templateUrl: './post-detail.component.html',
  styleUrl: './post-detail.component.css'
})
export class PostDetailComponent implements OnInit {
  post: Post | null = null;
  loading = true;
  error = '';
  commentText = '';
  comments: PostComment[] = [];

  constructor(
    private postService: PostService,
    public authService: AuthService,
    private route: ActivatedRoute
  ) {}

  ngOnInit(): void {
    const idParam = this.route.snapshot.paramMap.get('id');
    const postId = Number(idParam);
    if (!idParam || Number.isNaN(postId)) {
      this.loading = false;
      this.error = 'Publicacion no encontrada.';
      return;
    }
    this.loadPost(postId);
  }

  submitComment(): void {
    if (!this.post) {
      return;
    }
    const trimmed = this.commentText.trim();
    if (!trimmed) {
      return;
    }
    const user = this.authService.getCurrentUser();
    if (!user) {
      return;
    }
    const newComment: PostComment = {
      id: `${Date.now()}-${Math.random().toString(16).slice(2)}`,
      authorName: user.displayName || user.username,
      content: trimmed,
      createdAt: new Date().toISOString()
    };
    this.comments = [newComment, ...this.comments];
    this.commentText = '';
    this.saveComments(this.post.id);
  }

  private loadPost(postId: number): void {
    this.loading = true;
    this.postService.getPublicPost(postId).subscribe({
      next: (post) => {
        this.post = post;
        this.loadComments(post.id);
        this.loading = false;
        this.error = '';
      },
      error: () => {
        this.error = 'No se pudo cargar la publicacion.';
        this.loading = false;
      }
    });
  }

  private loadComments(postId: number): void {
    const raw = localStorage.getItem(this.commentStorageKey(postId));
    if (!raw) {
      this.comments = [];
      return;
    }
    try {
      const parsed = JSON.parse(raw) as PostComment[];
      this.comments = Array.isArray(parsed) ? parsed : [];
    } catch {
      this.comments = [];
    }
  }

  private saveComments(postId: number): void {
    localStorage.setItem(this.commentStorageKey(postId), JSON.stringify(this.comments));
  }

  private commentStorageKey(postId: number): string {
    return `post_comments_${postId}`;
  }
}
