# Tienda Online - Spring Boot (SSR + API REST)

## Configuración de la base de datos (MySQL)

La aplicación utiliza MySQL y crea automáticamente la base de datos tienda_spring al arrancar (createDatabaseIfNotExist=true).

Host / Puerto: localhost:3306
Base de datos: tienda_spring
Usuario esperado: root
Contraseña por defecto: sassword67 (configurable mediante la variable de entorno DB_PASSWORD).

### Levantar base de datos con Docker
Se incluye un archivo `docker-compose.yml` en la raíz del proyecto para iniciar MySQL y phpMyAdmin (http://localhost:8081):

```bash
docker compose up -d