## Setup

1. **Build de Docker images**

    Vervang `username/image` door je eigen Docker Hub gebruikersnaam en gewenste image naam.

    **Frontend:**
    ```sh
    docker buildx build --platform linux/amd64,linux/arm64 -t username/image:latest --push .
    ```

    **Backend:**
    ```sh
    docker buildx build --platform linux/amd64,linux/arm64 -t username/image-backend:latest --push .
    ```

2. **Gebruik de Docker Compose bestanden**

    Je kunt de `docker-compose.yml` bestanden kopiëren vanuit de `frontend` en `backend` mappen. Zorg ervoor dat je in deze bestanden dezelfde `username/image` gebruikt als hierboven bij het builden van de images.