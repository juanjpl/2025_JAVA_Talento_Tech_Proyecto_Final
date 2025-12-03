-- Sentencias para insertar 25 productos del Universo

-- CATEGORÍA 1: Telescopios y Óptica
INSERT INTO Producto (name, description, price, category, stock) VALUES
                                                                     ('Telescopio Refractor 70mm', 'Ideal para principiantes. Apertura de 70mm, distancia focal 400mm.', 189.99, 'Telescopios y Óptica', 12),
                                                                     ('Ocular Plössl 10mm', 'Ocular de alta calidad para aumento de hasta 100x.', 45.50, 'Telescopios y Óptica', 30),
                                                                     ('Prismáticos Astronómicos 20x80', 'Potentes prismáticos para observación de campo amplio.', 299.00, 'Telescopios y Óptica', 8),
                                                                     ('Filtro Lunar de Densidad Neutra', 'Reduce el brillo de la Luna para observación cómoda.', 19.75, 'Telescopios y Óptica', 55),
                                                                     ('Montura Ecuatorial EQ-3', 'Montura motorizada para seguimiento preciso de objetos.', 450.00, 'Telescopios y Óptica', 5);

-- CATEGORÍA 2: Libros y Atlas
INSERT INTO Producto (name, description, price, category, stock) VALUES
                                                                     ('Atlas Estelar Pocket', 'Guía de bolsillo con mapas de las 88 constelaciones.', 14.50, 'Libros y Atlas', 150),
                                                                     ('Historia del Cosmos', 'Libro de divulgación científica sobre la evolución del universo.', 28.99, 'Libros y Atlas', 90),
                                                                     ('Guía de Observación de Planetas', 'Manual con efemérides y consejos para ver los planetas del S. Solar.', 22.00, 'Libros y Atlas', 110),
                                                                     ('El Cielo Nocturno (Edición Anual)', 'Revista/guía con los eventos astronómicos del año en curso.', 9.99, 'Libros y Atlas', 200),
                                                                     ('Mapa Mural de la Vía Láctea', 'Poster decorativo y educativo de 100x70cm.', 35.50, 'Libros y Atlas', 70);

-- CATEGORÍA 3: Modelismo Espacial
INSERT INTO Producto (name, description, price, category, stock) VALUES
                                                                     ('Maqueta Cohete Saturn V (Escala 1:144)', 'Kit de montaje detallado del cohete de las misiones Apolo.', 75.99, 'Modelismo Espacial', 25),
                                                                     ('Modelo a Escala del Sistema Solar', 'Set didáctico con los 8 planetas y el Sol.', 49.95, 'Modelismo Espacial', 35),
                                                                     ('Kit de Rover de Marte (a ensamblar)', 'Modelo funcional con ruedas y brazos articulados.', 120.00, 'Modelismo Espacial', 18),
                                                                     ('Lanzadera Espacial Discovery (Bloques)', 'Set de construcción tipo bloques, 1500 piezas.', 55.75, 'Modelismo Espacial', 40),
                                                                     ('Globo Terráqueo con Constelaciones', 'Globo iluminado que muestra las constelaciones en la oscuridad.', 68.50, 'Modelismo Espacial', 30);

-- CATEGORÍA 4: Meteoritos y Minerales
INSERT INTO Producto (name, description, price, category, stock) VALUES
                                                                     ('Fragmento de Meteorito Condrita', 'Muestra real de meteorito caído en el desierto del Sáhara.', 39.00, 'Meteoritos y Minerales', 60),
                                                                     ('Tectita (Vidrio de Impacto)', 'Mineral formado por el impacto de un gran meteorito.', 18.25, 'Meteoritos y Minerales', 80),
                                                                     ('Muestra de Hematita Marciana', 'Réplica o análogo mineral que simula las piedras de Marte.', 12.99, 'Meteoritos y Minerales', 100),
                                                                     ('Arenisca Lunar Sintética', 'Sustrato simulado con la composición de la regolita lunar.', 25.00, 'Meteoritos y Minerales', 50),
                                                                     ('Meteorito Metálico Gibeon (Pequeño)', 'Pequeña pieza de un meteorito de hierro, con estructura de Widmanstätten.', 85.50, 'Meteoritos y Minerales', 20);

-- CATEGORÍA 5: Software y Accesorios
INSERT INTO Producto (name, description, price, category, stock) VALUES
                                                                     ('Licencia Software Stellarium Pro', 'Programa avanzado de planetario digital para PC.', 49.99, 'Software y Accesorios', 200),
                                                                     ('Cámara Astronómica CMOS ZWO', 'Cámara de alta velocidad para astrofotografía planetaria.', 350.00, 'Software y Accesorios', 10),
                                                                     ('Localizador de Estrellas Digital', 'Dispositivo GPS asistido para encontrar objetos celestes.', 95.70, 'Software y Accesorios', 22),
                                                                     ('Lámina Calefactora Anti-Rocío', 'Accesorio para evitar que el rocío empañe los oculares del telescopio.', 33.00, 'Software y Accesorios', 45),
                                                                     ('Cable de Disparo Remoto (Canon)', 'Accesorio esencial para astrofotografía de larga exposición.', 17.50, 'Software y Accesorios', 60);