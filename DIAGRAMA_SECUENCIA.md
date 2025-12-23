```mermaid
sequenceDiagram
    autonumber
    actor Usuario
    participant Frontend
    participant API as Backend
    participant DB as MySQL

    Usuario->>Frontend: Abre landing
    Frontend->>API: GET /posts/public
    API->>DB: SELECT posts (public)
    DB-->>API: Lista de posts
    API-->>Frontend: 200 OK + posts

    Usuario->>Frontend: Registrarse / Ingresar
    Frontend->>API: POST /auth/register o /auth/login
    API->>DB: INSERT/SELECT usuario
    DB-->>API: Usuario
    API-->>Frontend: 200 OK + JWT

    Usuario->>Frontend: Crear publicacion
    Frontend->>API: POST /posts (JWT)
    API->>DB: INSERT post
    DB-->>API: Post creado
    API-->>Frontend: 201 Created + post

    Usuario->>Frontend: Ver ranking
    Frontend->>API: GET /dashboard/ranking/likes (JWT)
    API->>DB: SELECT ranking por likes
    DB-->>API: Ranking
    API-->>Frontend: 200 OK + ranking
```
