-- Insertar usuarios iniciales
-- NOTA: Las contraseñas se actualizarán automáticamente al iniciar la aplicación
-- mediante el componente PasswordInitializer si los hashes son inválidos.
-- Contraseñas: admin123, prof123, student123
-- 
-- Los hashes aquí son placeholders. El PasswordInitializer los reemplazará
-- automáticamente con hashes BCrypt válidos al arrancar la aplicación.

INSERT INTO users (email, password, role) VALUES
    ('admin@university.edu', 'TEMP_HASH_PLACEHOLDER_ADMIN', 'ADMIN'), -- password: admin123
    ('professor@university.edu', 'TEMP_HASH_PLACEHOLDER_PROF', 'PROFESSOR'), -- password: prof123
    ('student@university.edu', 'TEMP_HASH_PLACEHOLDER_STUDENT', 'STUDENT'); -- password: student123

-- Insertar profesores
INSERT INTO professors (first_name, last_name, user_id) VALUES
    ('John', 'Smith', (SELECT id FROM users WHERE email = 'professor@university.edu'));

-- Insertar estudiantes
INSERT INTO students (first_name, last_name, user_id) VALUES
    ('Jane', 'Doe', (SELECT id FROM users WHERE email = 'student@university.edu'));

-- Insertar cursos
INSERT INTO courses (name, professor_id) VALUES
    ('Matemáticas Avanzadas', (SELECT id FROM professors WHERE first_name = 'John')),
    ('Programación Java', (SELECT id FROM professors WHERE first_name = 'John')),
    ('Base de Datos', (SELECT id FROM professors WHERE first_name = 'John'));

