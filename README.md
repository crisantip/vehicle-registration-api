## Documentación
### Swagger
    http://localhost:8282/swagger-ui/index.html
### Git hub ejemplo
    https://github.com/GalaxyTraining/CURS-000410/tree/04.-Sesion04

## Pasos para compilar en docker:

### 1.- Generar Dockerfile:
    Dockerfile

### 2.- Clean and install del proyecto
    mvn clean package -DskipTests

### 3.- Construir la imagen (estando en la misma carpeta donde está el Dockerfile)
    docker build -t csi/api-matriculacion-vehicular .

### 4.- Ejecutar el contenedor
#### 4.1. Docker Run:
    docker run --rm --name api-matriculacion-vehicular csi/api-matriculacion-vehicular:latest

    #docker run -d \
        --name api-matriculacion-vehicular \
        -p 8184:8282 \
        -e SPRING_PROFILES_ACTIVE=dev \
        -e app.config.server.name=192.168.0.87:3306\
        -e app.config.database.name=db_orders_management\
        -e app.config.username=root \
        -e app.config.password=123456789 \
        galaxytraining/api-orders-management-v1:latest

#### 4.2. Con Docker compose file: docker-compose.yml
    #docker compose -f docker-compose.yml -p amt-compose up --force-recreate --build -d
    docker compose -f docker-compose.yml -p amt-compose --env-file .env up --force-recreate --build -d
