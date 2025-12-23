-- Script de base de datos para posts + usuarios
-- Crea BD2_Li con tablas users y posts

CREATE DATABASE IF NOT EXISTS BD2_Li;
USE BD2_Li;

DROP TABLE IF EXISTS posts;
DROP TABLE IF EXISTS labels;
DROP TABLE IF EXISTS users;

CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(30) NOT NULL UNIQUE,
    email VARCHAR(120) NOT NULL UNIQUE,
    password_hash VARCHAR(120) NOT NULL,
    display_name VARCHAR(60) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS labels (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(40) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS posts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(120) NOT NULL,
    content TEXT NOT NULL,
    likes INT NOT NULL DEFAULT 0,
    author_id BIGINT NOT NULL,
    label_id BIGINT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_posts_user FOREIGN KEY (author_id) REFERENCES users(id),
    CONSTRAINT fk_posts_label FOREIGN KEY (label_id) REFERENCES labels(id)
);

INSERT INTO users (id, username, email, password_hash, display_name, created_at) VALUES
    (1, 'admin', 'mijahilbarra@gmail.com', '$2b$12$ZniLqKro8bbA.omiBdpEAuf7mohYDPDS72QjGV9IOYqeeWNU6d27K', 'Admin', '2024-01-10 10:00:00'),
    (2, 'alice', 'alice@example.com', '$2b$12$0Qj5TkGbfGd7kDn/MWLb4OMFD8YHnpKUKqZ50XHvGDlBXM2PSy6eK', 'Alice', '2024-02-05 14:25:00'),
    (3, 'bob', 'bob@example.com', '$2b$12$b/RY0YsxoGZOshoKLNTmFusMxoFnxvD9c0SWUWCMzk44XkWV1LWfy', 'Bob', '2024-03-01 09:10:00');

INSERT INTO labels (id, name) VALUES
    (1, 'java'),
    (2, 'spring'),
    (3, 'frontend'),
    (4, 'database'),
    (5, 'devops');

INSERT INTO posts (id, title, content, likes, author_id, label_id, created_at, updated_at) VALUES
    (1, 'Intro a Java', 'Resumen de conceptos base: variables, clases y colecciones.', 12, 2, 1, '2024-03-12 08:15:00', '2024-03-12 08:15:00'),
    (2, 'Spring Boot en 10 minutos', 'Guia rapida para levantar un API con Spring Boot.', 24, 2, 2, '2024-03-15 13:45:00', '2024-03-16 09:05:00'),
    (3, 'Notas de Frontend', 'Tips de UX y consumo de APIs desde Angular.', 7, 3, 3, '2024-03-18 17:30:00', '2024-03-18 17:30:00'),
    (4, 'Modelado de datos', 'Claves para definir tablas y relaciones sin dolor.', 15, 3, 4, '2024-03-20 11:20:00', '2024-03-20 11:20:00'),
    (5, 'Checklist de deploy', 'Pasos previos para publicar una app en produccion.', 3, 1, 5, '2024-03-22 16:00:00', '2024-03-22 16:00:00');
