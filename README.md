# Pet Owner Portal

React + Vite frontend and Spring Boot + MySQL backend.

## Deployment overview

- Backend: Render (Docker, Java 21)
- Frontend: Vercel (Vite)
- Database: a reachable MySQL database (Render does not provide a native managed MySQL database)

## 1. Deploy the MySQL database

Create a MySQL database with a provider that permits connections from Render. Keep its hostname, port, database name, username, and password. Do not commit credentials to GitHub.

Set the JDBC URL in the form:

`jdbc:mysql://HOST:3306/DATABASE?useSSL=true&allowPublicKeyRetrieval=true&serverTimezone=UTC`

Use the exact connection requirements supplied by your database provider.

## 2. Deploy backend on Render

Create a **Web Service** from this GitHub repository.

- Runtime: Docker
- Branch: main
- Root Directory: `backend`
- Dockerfile Path: `Dockerfile`

Add these Render environment variables:

- `DB_URL`: full JDBC URL for your hosted MySQL database
- `DB_USERNAME`: database username
- `DB_PASSWORD`: database password
- `JWT_SECRET`: long random secret (at least 32 characters)
- `FRONTEND_ORIGINS`: your Vercel origin, e.g. `https://your-project.vercel.app`

Render supplies `PORT` automatically. Do not set a fixed production port.

Health check URL: `/api/health`

## 3. Deploy frontend on Vercel

Import the same GitHub repository.

- Framework: Vite
- Root Directory: `frontend`
- Build Command: `npm run build`
- Output Directory: `dist`

Add the environment variable:

- `VITE_API_BASE_URL`: your Render backend base URL, e.g. `https://your-service.onrender.com` (no `/api` suffix)

Deploy. If you later change the Vercel domain, update `FRONTEND_ORIGINS` on Render and redeploy the backend.

## Local development

1. Start MySQL and create `petcare_db`.
2. In `backend/src/main/resources/application.properties`, local defaults are root/root.
3. Run backend from `backend`: `./mvnw spring-boot:run` (Windows: `./mvnw.cmd spring-boot:run`).
4. Run frontend from `frontend`: `npm install` then `npm run dev`.
5. Vite proxies `/api` to `http://localhost:8080` during local development.

Never commit real database passwords or JWT secrets.
