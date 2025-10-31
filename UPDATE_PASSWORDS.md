# Actualizar Contraseñas de Usuarios

El problema es que los hashes BCrypt en la migración V2 no corresponden a las contraseñas esperadas.

## Solución Temporal

1. **Inicia la aplicación**
2. **Genera los hashes correctos usando el endpoint de utilidad:**
   ```bash
   curl "http://localhost:8080/api/utils/hash-password?password=admin123"
   curl "http://localhost:8080/api/utils/hash-password?password=prof123"
   curl "http://localhost:8080/api/utils/hash-password?password=student123"
   ```

3. **O actualiza directamente en la base de datos H2:**
   - Accede a http://localhost:8080/h2-console
   - Ejecuta este SQL (reemplaza los hashes con los generados):
   ```sql
   UPDATE users SET password = '$2a$10$TU_HASH_GENERADO_AQUI' WHERE email = 'admin@university.edu';
   UPDATE users SET password = '$2a$10$TU_HASH_GENERADO_AQUI' WHERE email = 'professor@university.edu';
   UPDATE users SET password = '$2a$10$TU_HASH_GENERADO_AQUI' WHERE email = 'student@university.edu';
   ```

## Solución Permanente

Actualiza la migración V2__Insert_initial_data.sql con los hashes correctos generados.

