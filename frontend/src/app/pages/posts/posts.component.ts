import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MarkdownPipe } from '../../shared/markdown.pipe';
import { PostService } from '../../services/post.service';
import { Label, Post } from '../../models';

@Component({
  selector: 'app-posts',
  standalone: true,
  imports: [CommonModule, FormsModule, MarkdownPipe],
  templateUrl: './posts.component.html',
  styleUrl: './posts.component.css'
})
export class PostsComponent implements OnInit {
  posts: Post[] = [];
  labels: Label[] = [];
  title = '';
  content = '';
  selectedLabelId: number | null = null;
  newLabel = '';
  editingId: number | null = null;
  loading = true;
  labelsLoading = true;
  saving = false;
  error = '';

  constructor(private postService: PostService) {}

  ngOnInit(): void {
    this.loadPosts();
    this.loadLabels();
  }

  loadPosts(): void {
    this.loading = true;
    this.postService.getMyPosts().subscribe({
      next: (posts) => {
        this.posts = posts;
        this.error = '';
        this.loading = false;
      },
      error: () => {
        this.error = 'No se pudieron cargar tus publicaciones.';
        this.loading = false;
      }
    });
  }

  loadLabels(): void {
    this.labelsLoading = true;
    this.postService.getLabels().subscribe({
      next: (labels) => {
        this.labels = labels;
        this.labelsLoading = false;
      },
      error: () => {
        this.labelsLoading = false;
      }
    });
  }

  submit(): void {
    this.error = '';
    this.saving = true;

    const trimmedLabel = this.newLabel.trim();
    const hasNewLabel = trimmedLabel.length > 0;
    if (!hasNewLabel && this.selectedLabelId === null) {
      this.error = 'Selecciona una etiqueta o crea una nueva.';
      this.saving = false;
      return;
    }

    const payload = {
      title: this.title,
      content: this.content,
      labelId: hasNewLabel ? null : this.selectedLabelId,
      labelName: hasNewLabel ? trimmedLabel : null
    };
    const request = this.editingId
      ? this.postService.updatePost(this.editingId, payload)
      : this.postService.createPost(payload);

    const editingId = this.editingId;
    request.subscribe({
      next: (savedPost) => {
        this.saving = false;
        if (editingId) {
          let updated = false;
          this.posts = this.posts.map((post) => {
            if (post.id === savedPost.id) {
              updated = true;
              return savedPost;
            }
            return post;
          });
          if (!updated) {
            this.posts = [savedPost, ...this.posts];
          }
        } else {
          this.posts = [savedPost, ...this.posts];
        }
        this.resetForm();
        this.loadLabels();
      },
      error: () => {
        this.saving = false;
        this.error = 'No se pudo guardar la publicación.';
      }
    });
  }

  edit(post: Post): void {
    this.editingId = post.id;
    this.title = post.title;
    this.content = post.content;
    this.selectedLabelId = post.labelId ?? null;
    this.newLabel = '';
  }

  cancelEdit(): void {
    this.resetForm();
  }

  remove(post: Post): void {
    this.postService.deletePost(post.id).subscribe({
      next: () => this.loadPosts(),
      error: () => (this.error = 'No se pudo eliminar la publicación.')
    });
  }

  like(post: Post): void {
    this.postService.likePost(post.id).subscribe({
      next: () => this.loadPosts(),
      error: () => (this.error = 'No se pudo registrar el me gusta.')
    });
  }

  private resetForm(): void {
    this.editingId = null;
    this.title = '';
    this.content = '';
    this.selectedLabelId = null;
    this.newLabel = '';
  }
}
