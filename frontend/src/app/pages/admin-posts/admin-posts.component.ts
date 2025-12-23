import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MarkdownPipe } from '../../shared/markdown.pipe';
import { AdminService } from '../../services/admin.service';
import { Post } from '../../models';

@Component({
  selector: 'app-admin-posts',
  standalone: true,
  imports: [CommonModule, MarkdownPipe],
  templateUrl: './admin-posts.component.html',
  styleUrl: './admin-posts.component.css'
})
export class AdminPostsComponent implements OnInit {
  posts: Post[] = [];
  loading = true;
  error = '';
  private deletingPostIds = new Set<number>();

  constructor(private adminService: AdminService) {}

  ngOnInit(): void {
    this.adminService.getAllPosts().subscribe({
      next: (posts) => {
        this.posts = posts;
        this.loading = false;
      },
      error: () => {
        this.error = 'No se pudieron cargar las publicaciones.';
        this.loading = false;
      }
    });
  }

  deletePost(post: Post): void {
    if (!confirm(`Eliminar la publicación "${post.title}"?`)) {
      return;
    }
    this.error = '';
    this.deletingPostIds.add(post.id);
    this.adminService.deletePost(post.id).subscribe({
      next: () => {
        this.posts = this.posts.filter((item) => item.id !== post.id);
        localStorage.removeItem(this.commentStorageKey(post.id));
        this.deletingPostIds.delete(post.id);
      },
      error: () => {
        this.error = 'No se pudo eliminar la publicacion.';
        this.deletingPostIds.delete(post.id);
      }
    });
  }

  deleteComments(post: Post): void {
    if (!confirm(`Eliminar los comentarios de "${post.title}"?`)) {
      return;
    }
    localStorage.removeItem(this.commentStorageKey(post.id));
  }

  isDeletingPost(postId: number): boolean {
    return this.deletingPostIds.has(postId);
  }

  private commentStorageKey(postId: number): string {
    return `post_comments_${postId}`;
  }
}
