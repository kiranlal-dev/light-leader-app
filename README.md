# Leader App (MVP)

A sample MVP for a Leader/Actor/Politician profile app. This repo contains a Spring Boot backend (Maven) with H2 for development, a React web client, and a Flutter mobile client (also packaged as a Flutter web build).

This README covers how to start and run the server and clients, and how to build/deploy the mobile app for Android/iOS and web hosting.

---

## Table of contents

- Overview
- Tech Stack
- Project Structure
- Prerequisites
- Local Development
  - Run the backend (Spring Boot)
  - H2 console + sample data
  - Run the web client (React)
  - Run the mobile client (Flutter)
- API & Swagger
- Docker & Containers
  - Build images
  - Use docker-compose
- Build & Deploy
  - Web (React)
  - Mobile (Flutter Android/iOS/Web)
- CI (GitHub Actions)
- Notes & Next Steps

---

## Overview

This repository demonstrates a small, modular MVP for a leader profile app that contains the following features:
- Leader profile (bio, role, area)
- Awards and Schemes lists
- Followers and Messages (simple models)
- Admin/editor UI for content management (web)

Goal: provide a minimal but extendable codebase (server + clients) to develop and prototype features.

---

## Tech Stack

- Backend: Spring Boot (Java 11), Spring Data JPA, H2 (development, in-memory), SpringDoc OpenAPI (Swagger)
- Web client: React (create-react-app) with Axios
- Mobile client: Flutter (Dart) with `http` package
- Build tools: Maven (server), npm (web), Flutter (mobile)
- Containerization: Docker, docker-compose
- CI: GitHub Actions (basic pipelines included)

---

## Project Structure

- codebase/server — Spring Boot backend (Maven)
- codebase/client/web — React web client + admin editor
- codebase/client/mobile — Flutter mobile app (mini client) and web build
- docker-compose.yml — development docker-compose orchestrating all services
- .github/workflows — sample CI workflows

---

## Prerequisites

- Java 11 (OpenJDK or Temurin)
- Maven (for building the server)
- Node.js and npm (for React web client)
- Flutter (for mobile client and Flutter web build)
- Docker (optional, for container builds and docker-compose)

---

## Local Development

### 1) Run the backend (Spring Boot)

1. Open a terminal (PowerShell recommended)
2. Execute:

```powershell
cd codebase\server
mvn clean spring-boot:run
```

This starts the backend on http://localhost:8080 by default.

Useful endpoints:
- Health: GET http://localhost:8080/api/health
- `GET /api/leaders/1` — sample leader
- `GET /api/awards/leader/1`
- `GET /api/schemes/leader/1`

The server automatically loads sample data from `src/main/resources/data.sql`.

### 2) H2 Console

Access the H2 console at:

- http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:leaderdb`
- Username: `sa` (no password by default)

> Note: Because this is an in-memory H2 database, the data only persists while the JVM is running.

Note about file-based H2
 - The development configuration now uses a **file-based H2 database** located at `./data/leaderdb.mv.db` (relative to where you start the application). This allows data to persist across server restarts during development.
 - If you prefer the ephemeral (in-memory) mode, change `spring.datasource.url` in `codebase/server/src/main/resources/application.properties` to `jdbc:h2:mem:leaderdb`.

### 3) Swagger / OpenAPI

Swagger UI is available at:

- http://localhost:8080/swagger-ui.html

Use this to inspect and test API endpoints.

### 4) Run the Web client (React)

1. Start the React app (dev server):

```powershell
cd codebase\client\web
npm install
npm start
```

This starts the web dev server at http://localhost:3000. The app calls the API at `http://localhost:8080/api` (configurable via `.env`).

Admin UI (Editor)
- Visit `http://localhost:3000/admin` to access the simple admin UI.

### 5) Run the mobile client (Flutter)

> The Flutter client fetches data from the API. When running on emulator/device, ensure the API URL points to the correct host.

Start the Flutter app in debug mode:

```powershell
cd codebase\client\mobile
flutter pub get
flutter run
```

- When running Flutter on an Android emulator, `http://10.0.2.2:8080` should be used instead of `localhost`.
- When running on iOS Simulator, `http://localhost:8080` is usually available. For a real device, use your PC IP address or other accessible host endpoint.

### 6) Push this project to GitHub

If you want to host this repository on GitHub, you can create a repository on GitHub and push your code. There are two ways:

1) Using GitHub CLI (recommended):

```powershell
# (Make sure you've installed and logged in via `gh auth login`)
cd d:\adev\app-dev\leader-app
\.\scripts\push_to_github.ps1 -RepoName "leader-app" -Visibility public -Description "Leader App (MVP)"
```

This script uses the `gh` CLI to create a GitHub repository (if it doesn't exist) and pushes your local code.

2) Manual method (without gh):

```powershell
cd d:\adev\app-dev\leader-app
git init
git add -A
git commit -m "Initial commit - Leader App MVP"
git branch -M main
git remote add origin https://github.com/<your-username>/leader-app.git
git push -u origin main
```

Replace `<your-username>` with your GitHub username and `leader-app` with the desired repository name. Then go to GitHub to customize repo settings (visibility, description, README, license etc.).

Note: If your repo already exists and you see an error, run:

```powershell
git remote set-url origin https://github.com/<your-username>/leader-app.git
git push -u origin main --force
```

---

## API Examples

Use `curl` to query the API:

```powershell
# Get leader profile
curl http://localhost:8080/api/leaders/1

# List awards
curl http://localhost:8080/api/awards/leader/1

# Post a message
curl -X POST -H "Content-Type: application/json" -d "{ \"leaderId\":1, \"userId\": \"user1@example.com\", \"content\": \"Thanks!\" }" http://localhost:8080/api/messages
```

---

## Docker & Containers

Each component includes a Dockerfile. Build images locally:

```powershell
# Server image
cd codebase\server
docker build -t leaderapp-server:latest .

# Web image (static React build served via nginx)
cd ..\client\web
docker build -t leaderapp-web:latest .

# Mobile (Flutter web) image
cd ..\mobile
docker build -t leaderapp-mobile-web:latest .
```

Run all components together using docker-compose (development):

```powershell
docker-compose up --build
```

The `web` service is configured to proxy API calls to the host `host.docker.internal` so the containers can talk to your local server (Docker Desktop on Windows).

---

## Build & Deploy

### Web client build (production)

```powershell
cd codebase\client\web
npm install
npm run build
```

- `build/` contains a production-ready static bundle — host it on any static hosting such as Netlify, Vercel, or GitHub Pages. For serving inside Docker we ship it with nginx (`codebase/client/web/Dockerfile`).

### Mobile client build (Flutter)

Use the following commands for building release artifacts:

Android (APK):
```powershell
cd codebase\client\mobile
flutter build apk --release
```

Android (AAB — recommended for Play Store):
```powershell
flutter build appbundle --release
```

iOS (requires macOS and Xcode and signing):
```powershell
cd codebase\client\mobile
flutter build ios --release
# Then open Xcode and follow Apple app signing and upload process
```

You’ll need to configure signing credentials (keystore & key properties for Android, provisioning profiles and Apple Developer credentials for iOS). See Flutter docs for full steps: https://docs.flutter.dev/deployment

#### Flutter web build (static)

```powershell
cd codebase\client\mobile
flutter build web --release
```

This generates a `build/web` folder that can be hosted as a static website (served with nginx, S3, or other static hosters).

#### Production server build

For production-grade server deployments, switch from H2 to a production DB (Postgres) and configure a `application-prod.properties` with credentials and connection pool config. Consider building a Docker image and deploying to Kubernetes or a VM.

---

## CI / GitHub Actions

Simple CI workflows were included under `.github/workflows`:
- `server-ci.yml`: build/test server, build Docker image
- `web-ci.yml`: build web and Docker image
- `mobile-ci.yml`: build Flutter web and Docker image

To push Docker images to a registry, update the workflows with registry login/publish steps and secrets.

---

## Notes and Next Steps

- Add authentication (JWT/OAuth2) and secure admin endpoints using Spring Security.
- Add DTO/Request objects and input validation for API clarity and safety.
- Set up DB migrations (Flyway/Liquibase) — currently using H2 with `ddl-auto=update` for development.
- Add unit and integration tests for the backend and more UI tests for the frontends.
- Add role-based access control for admin/moderation.

Contributing
- If you'd like to contribute, please read our `CONTRIBUTING.md` and follow the `CODE_OF_CONDUCT.md` before opening issues or PRs.

---

## Troubleshooting

- If the web UI does not load data, ensure the server is running and that CORS is enabled (`application.properties`).
- If you use Docker, make sure Docker Desktop is configured to allow access to `host.docker.internal`.
- If Flutter can't access `localhost` from a device, replace `localhost` with your machine IP.

---

## License

(Your license here — add open-source license if you want to share publicly.)

---

Thanks for checking out Leader App — this repo is a starting point for building a fully-featured leader profile & engagement platform. If you want, I can next add authentication or implement a migration to PostgreSQL for production.
