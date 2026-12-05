# PetCare – Pet Owner Portal + AI Provider Integration

A responsive React + Vite pet-owner dashboard with local demo data and server-side AI provider routes for OpenRouter, NVIDIA NIM and OpenAI.

## Run locally

Requirements: Node.js 20.19+ (or 22.12+) and npm.

```bash
npm install
cp .env.example .env.local
npm run dev
```

The dashboard demo sign-in is `demo@petcare.app` / `PetCare@2026`. Data entered in the demo dashboard is stored in this browser's localStorage. This is a demonstration mode, not a multi-user production database. New registrations are also stored locally.

## AI setup

Add `OPENROUTER_API_KEY`, `NVIDIA_API_KEY` and/or `OPENAI_API_KEY` as server-side environment variables in Vercel. Do not add provider keys to `VITE_*` variables or browser code. The AI Assistant supports provider selection, model refresh and model selection. Model listing and chat requests run through `/api/models` and `/api/chat` Vercel serverless functions.

Provider keys and model availability are subject to each provider's current account, rate limits and pricing. Do not assume a permanent free quota. AI answers are general information and are not veterinary diagnosis or treatment.

## Deploy to Vercel

1. Import this frontend directory as a Vercel project.
2. Framework preset: Vite; Root Directory: `petcare-frontend` (if importing the repository root) or `.` (if importing this folder directly).
3. Build command `npm run build`; output directory `dist`.
4. Add the provider keys in Project Settings → Environment Variables.
5. Deploy and test registration/login, pet CRUD, appointment booking/cancellation, prescription/health record creation, and AI model/chat routes.

## Existing Spring Boot backend

The original Java backend is retained in `../petcare-backend/petcare-backend`. It currently contains JWT auth and basic User/Pet entities, but it is not yet integrated with this demo UI and its pet controller is a placeholder. Configure a managed MySQL database and `JWT_SECRET` before deploying it to a Java-capable host. Vercel does not run a conventional long-lived Spring Boot server as a static Vite deployment.

## Demo limitations before production

- Dashboard records are browser-local demo data; they are not synced across devices/users.
- Connect the Spring Boot APIs and persistent database before real customer use.
- Add email verification, password reset, role/tenant controls, audit logging, file storage for prescriptions, appointment provider/clinic workflows, rate limiting and monitoring before production launch.
- Keep all API secrets in server-side environment variables.
