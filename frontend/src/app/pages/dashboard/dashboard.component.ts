import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { PostService } from '../../services/post.service';
import { RankingPost, RankingUser } from '../../models';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.css'
})
export class DashboardComponent implements OnInit {
  rankingPosts: RankingPost[] = [];
  rankingUsers: RankingUser[] = [];
  loading = true;
  error = '';

  constructor(private postService: PostService) {}

  ngOnInit(): void {
    this.loading = true;
    this.postService.getRankingByLikes().subscribe({
      next: (posts) => {
        this.rankingPosts = posts;
        this.loading = false;
      },
      error: () => {
        this.error = 'No se pudieron cargar los rankings.';
        this.loading = false;
      }
    });

    this.postService.getRankingByUsers().subscribe({
      next: (users) => {
        this.rankingUsers = users;
      },
      error: () => {
        this.error = 'No se pudieron cargar los rankings.';
      }
    });
  }
}
