import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { MarkdownPipe } from '../../shared/markdown.pipe';
import { PostService } from '../../services/post.service';
import { AuthService } from '../../services/auth.service';
import { Label, Post } from '../../models';

@Component({
  selector: 'app-landing',
  standalone: true,
  imports: [CommonModule, RouterLink, MarkdownPipe],
  templateUrl: './landing.component.html',
  styleUrl: './landing.component.css'
})
export class LandingComponent implements OnInit {
  posts: Post[] = [];
  filteredPosts: Post[] = [];
  labels: Label[] = [];
  selectedLabelId: number | null = null;
  loading = true;
  error = '';
  oauthLoading = false;
  private readonly excerptLimit = 300;

  constructor(
    private postService: PostService,
    private authService: AuthService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.loadLabels();
    this.loadPosts();
  }

  loginWithOAuth(): void {
    this.oauthLoading = true;
    this.authService.oauthDemoLogin().subscribe({
      next: () => {
        this.oauthLoading = false;
        this.router.navigate(['/posts']);
      },
      error: () => {
        this.oauthLoading = false;
        this.error = 'Falló el ingreso con OAuth.';
      }
    });
  }

  getExcerpt(content: string): string {
    const normalized = content.replace(/\s+/g, ' ').trim();
    if (normalized.length <= this.excerptLimit) {
      return normalized;
    }
    return `${normalized.slice(0, this.excerptLimit)}...`;
  }

  selectLabel(labelId: number | null): void {
    this.selectedLabelId = labelId;
    this.applyFilter();
  }

  private loadPosts(): void {
    this.postService.getPublicPosts().subscribe({
      next: (posts) => {
        this.posts = posts;
        this.applyFilter();
        this.loading = false;
      },
      error: () => {
        this.error = 'No se pudieron cargar las publicaciones.';
        this.loading = false;
      }
    });
  }

  private loadLabels(): void {
    this.postService.getLabels().subscribe({
      next: (labels) => {
        this.labels = labels;
      },
      error: () => {
        this.labels = [];
      }
    });
  }

  private applyFilter(): void {
    if (this.selectedLabelId === null) {
      this.filteredPosts = this.posts;
      return;
    }
    this.filteredPosts = this.posts.filter((post) => post.labelId === this.selectedLabelId);
  }
}
