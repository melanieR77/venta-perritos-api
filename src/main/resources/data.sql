-- ─────────────────────────────────────────────────────────────────
--  Seed de datos — se ejecuta al iniciar la aplicación
--  Spring solo lo ejecuta si las tablas están vacías (merge/ignore)
-- ─────────────────────────────────────────────────────────────────

-- ── Razas ────────────────────────────────────────────────────────
MERGE INTO razas (id, nombre, descripcion, tamano) KEY(nombre) VALUES
  (1, 'Golden Retriever',   'Dulce, inteligente y leal. Perfecto para familias.',         'GRANDE'),
  (2, 'French Bulldog',     'Compacto, juguetón y lleno de personalidad.',                'PEQUEÑO'),
  (3, 'Labrador Retriever', 'El compañero ideal para toda la familia.',                   'GRANDE'),
  (4, 'Pomeranian',         'Pequeño con gran personalidad, elegante y activo.',          'PEQUEÑO'),
  (5, 'Beagle',             'Curioso, amigable y con excelente olfato.',                  'MEDIANO'),
  (6, 'Shih Tzu',           'Cariñoso y adaptable, ideal para apartamento.',             'PEQUEÑO');

-- ── Vacunas ───────────────────────────────────────────────────────
MERGE INTO vacunas (id, nombre, descripcion) KEY(nombre) VALUES
  (1, 'Moquillo',           'Protege contra el distemper canino'),
  (2, 'Parvovirus',         'Protege contra parvovirus canino'),
  (3, 'Hepatitis',          'Protege contra hepatitis infecciosa canina'),
  (4, 'Parainfluenza',      'Protege contra parainfluenza canina'),
  (5, 'Leptospirosis',      'Protege contra leptospirosis'),
  (6, 'Rabia',              'Vacuna antirrábica obligatoria'),
  (7, 'Bordetella',         'Protege contra tos de las perreras'),
  (8, 'Coronavirus Canino', 'Protege contra gastroenteritis por coronavirus');

-- ── Perritos ─────────────────────────────────────────────────────
MERGE INTO perritos (
  id, nombre, raza_id, edad_semanas, genero, color, peso_kg, precio, moneda,
  tiene_pedigri, numero_pedigri, esta_vacunado, desparasitado,
  microchip, numero_microchip, disponible, descripcion, imagen_url
) KEY(id) VALUES
  (1, 'Max',   1, 8,  'MACHO',  'Dorado',         3.2, 8500,  'HNL', TRUE,  'PED-001', TRUE,  TRUE,  FALSE, NULL,      TRUE,  'Cachorro muy activo y cariñoso.',             '/golden-retriever.jpg'),
  (2, 'Luna',  2, 10, 'HEMBRA', 'Blanco y Negro', 2.1, 12000, 'HNL', TRUE,  'PED-002', TRUE,  TRUE,  TRUE,  'MIC-002', TRUE,  'Temperamento tranquilo, ideal para apartamento.', '/french-bulldog.jpg'),
  (3, 'Rocky', 3, 9,  'MACHO',  'Amarillo',       4.0, 7500,  'HNL', FALSE, NULL,      TRUE,  TRUE,  FALSE, NULL,      TRUE,  'Energético y muy obediente.',                '/labrador-retriever.jpg'),
  (4, 'Nala',  4, 12, 'HEMBRA', 'Naranja',        1.5, 10000, 'HNL', TRUE,  'PED-003', TRUE,  TRUE,  TRUE,  'MIC-004', TRUE,  'Elegante y llena de energía.',               '/pomeranian.jpg'),
  (5, 'Bruno', 5, 8,  'MACHO',  'Tricolor',       2.8, 6500,  'HNL', FALSE, NULL,      TRUE,  FALSE, FALSE, NULL,      TRUE,  'Muy curioso, le encanta explorar.',          '/beagle.jpg'),
  (6, 'Coco',  6, 14, 'HEMBRA', 'Blanco y Café',  2.0, 9000,  'HNL', TRUE,  'PED-004', TRUE,  TRUE,  FALSE, NULL,      TRUE,  'Muy cariñosa, perfecta para niños.',         '/shih-tzu.jpg');

-- ── Vacunas de Max ────────────────────────────────────────────────
MERGE INTO perrito_vacunas (perrito_id, vacuna_id, fecha, dosis) KEY(perrito_id, vacuna_id) VALUES
  (1, 1, '2024-01-15', '1ra dosis'),
  (1, 2, '2024-01-15', '1ra dosis'),
  (1, 3, '2024-01-15', '1ra dosis'),
  (1, 6, '2024-02-10', 'Dosis única');
