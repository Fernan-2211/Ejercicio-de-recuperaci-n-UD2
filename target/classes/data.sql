USE cine;

-- Datos de prueba para películas
INSERT INTO pelicula (director, titulo, fecha) VALUES 
('Steven Spielberg', 'Jurassic Park', '1993-06-11 00:00:00'),
('Steven Spielberg', 'Schindler''s List', '1993-11-30 00:00:00'),
('Christopher Nolan', 'Inception', '2010-07-16 00:00:00'),
('Christopher Nolan', 'Interstellar', '2014-11-07 00:00:00'),
('Quentin Tarantino', 'Pulp Fiction', '1994-10-14 00:00:00'),
('Quentin Tarantino', 'Kill Bill', '2003-10-10 00:00:00');

-- Usuarios administradores de prueba
INSERT INTO usuario (login, clave) VALUES 
('admin', 'admin123'),
('usuario', 'usuario');
