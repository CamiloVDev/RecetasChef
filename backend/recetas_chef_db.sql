CREATE DATABASE IF NOT EXISTS recetas_chef_db;
USE recetas_chef_db;
CREATE TABLE IF NOT EXISTS recetas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    descripcion TEXT NOT NULL,
    ingredientes TEXT NOT NULL,
    pasos TEXT NOT NULL,
    categoria VARCHAR(100) NOT NULL,
    tiempo_preparacion INT NOT NULL,
    url_imagen VARCHAR(500) NULL,
    cantidad_preparacion INT DEFAULT 0
);
CREATE TABLE IF NOT EXISTS opiniones (
    id INT AUTO_INCREMENT PRIMARY KEY,
    receta_id INT NOT NULL,
    nombre_comensal VARCHAR(255) NOT NULL,
    comentario TEXT NOT NULL,
    puntuacion INT NOT NULL CHECK (puntuacion >= 1 AND puntuacion <= 5),
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (receta_id) REFERENCES recetas(id) ON DELETE CASCADE
);
