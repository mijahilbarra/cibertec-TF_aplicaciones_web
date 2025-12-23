export interface User {
  id: number;
  username: string;
  email: string;
  displayName: string;
}

export interface AuthResponse {
  token: string;
  user: User;
}

export interface Label {
  id: number;
  name: string;
}

export interface Post {
  id: number;
  title: string;
  content: string;
  likes: number;
  authorId: number;
  authorName: string;
  labelId?: number | null;
  labelName?: string | null;
  createdAt: string;
  updatedAt: string;
}

export interface RankingPost {
  postId: number;
  title: string;
  likes: number;
  authorName: string;
}

export interface RankingUser {
  userId: number;
  username: string;
  displayName: string;
  postCount: number;
  totalLikes: number;
}
