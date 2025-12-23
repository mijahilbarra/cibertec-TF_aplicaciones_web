import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './register.component.html',
  styleUrl: './register.component.css'
})
export class RegisterComponent {
  username = '';
  email = '';
  displayName = '';
  password = '';
  error = '';
  loading = false;

  constructor(private authService: AuthService, private router: Router) {}

  submit(): void {
    this.error = '';
    this.loading = true;
    this.authService
      .register({
        username: this.username,
        email: this.email,
        password: this.password,
        displayName: this.displayName
      })
      .subscribe({
        next: () => {
          this.loading = false;
          this.router.navigate(['/posts']);
        },
        error: () => {
          this.loading = false;
          this.error = 'No se pudo registrar. Prueba con otro usuario o correo.';
        }
      });
  }
}
