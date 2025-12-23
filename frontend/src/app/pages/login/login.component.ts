import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {
  login = '';
  password = '';
  error = '';
  loading = false;

  constructor(private authService: AuthService, private router: Router) {}

  submit(): void {
    this.error = '';
    this.loading = true;
    this.authService.login({ login: this.login, password: this.password }).subscribe({
      next: () => {
        this.loading = false;
        this.router.navigate(['/posts']);
      },
      error: () => {
        this.loading = false;
        this.error = 'No se pudo iniciar sesión. Verifica tus credenciales.';
      }
    });
  }
}
