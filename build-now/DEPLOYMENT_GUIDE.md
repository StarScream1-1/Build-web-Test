# Deployment Guide - Build Now

## Overview

This guide walks you through converting the Android app to a web application and deploying it to Vercel.

## What Was Converted

### Android → Web

| Android | Web |
|---------|-----|
| Kotlin | TypeScript/React |
| Jetpack Compose UI | React Components + TailwindCSS |
| Android Navigation | Next.js Routing |
| Room Database | Supabase/Firebase (TBD) |
| ViewModel | Zustand Store (ready to implement) |
| Retrofit API | Fetch/Axios |
| Gemini Service | API Routes |

## Structure

```
build-now/
├── app/                     # Android app (original)
└── web/                     # Web application (new)
    ├── app/                 # Next.js pages
    ├── components/          # React components
    ├── lib/                 # Utilities & API clients
    ├── package.json
    ├── tsconfig.json
    └── vercel.json
```

## Quick Start

### 1. Install Dependencies

```bash
cd web
npm install
```

### 2. Configure Environment

Create `.env.local`:
```bash
NEXT_PUBLIC_GEMINI_API_KEY=your_gemini_api_key
GEMINI_API_KEY=your_gemini_api_key
```

### 3. Run Locally

```bash
npm run dev
```

Visit: http://localhost:3000

### 4. Test Features

- [ ] Landing page loads
- [ ] Login/Signup works
- [ ] Materials page displays
- [ ] Vehicles page displays
- [ ] Chat with Buildy works

## Deployment to Vercel

### Option 1: Connect GitHub (Recommended)

1. Push code to GitHub
2. Go to https://vercel.com
3. Click "New Project"
4. Select your GitHub repository
5. Configure Environment Variables:
   - `NEXT_PUBLIC_GEMINI_API_KEY` = your key
   - `GEMINI_API_KEY` = your key
6. Click "Deploy"

### Option 2: Manual Vercel CLI

```bash
# Install Vercel CLI
npm i -g vercel

# Deploy
cd web
vercel
```

### Option 3: Docker (Alternative)

Create `Dockerfile`:
```dockerfile
FROM node:18-alpine
WORKDIR /app
COPY package*.json ./
RUN npm ci
COPY . .
RUN npm run build
EXPOSE 3000
CMD ["npm", "start"]
```

Deploy to any platform (AWS, Google Cloud, Railway, etc.)

## Post-Deployment Tasks

### Priority 1: Database Setup

Choose one:

#### Supabase (Recommended for Vercel)
```bash
1. Go to supabase.com
2. Create new project
3. Get connection string
4. Add to Vercel secrets
5. Create tables (see schema below)
```

#### Firebase
```bash
1. Go to firebase.google.com
2. Create new project
3. Add Firebase config to .env.local
4. Configure rules
```

### Priority 2: Authentication

Replace placeholder auth with real implementation:

```typescript
// Option A: NextAuth.js
npm install next-auth

// Option B: Supabase Auth
npm install @supabase/supabase-js

// Option C: Firebase Auth
npm install firebase
```

### Priority 3: Payment Integration

For checkout functionality:

```typescript
npm install @stripe/stripe-js @stripe/react-stripe-js
```

## Database Schema (Supabase)

### Users Table
```sql
CREATE TABLE users (
  id UUID PRIMARY KEY,
  email VARCHAR UNIQUE NOT NULL,
  name VARCHAR,
  phone VARCHAR,
  address TEXT,
  created_at TIMESTAMP DEFAULT NOW()
);
```

### Materials Table
```sql
CREATE TABLE materials (
  id SERIAL PRIMARY KEY,
  name VARCHAR NOT NULL,
  category VARCHAR,
  price DECIMAL,
  description TEXT,
  stock INTEGER,
  created_at TIMESTAMP DEFAULT NOW()
);
```

### Orders Table
```sql
CREATE TABLE orders (
  id SERIAL PRIMARY KEY,
  user_id UUID REFERENCES users(id),
  items JSONB,
  total DECIMAL,
  status VARCHAR DEFAULT 'pending',
  created_at TIMESTAMP DEFAULT NOW()
);
```

### Vehicles Table
```sql
CREATE TABLE vehicles (
  id SERIAL PRIMARY KEY,
  name VARCHAR NOT NULL,
  type VARCHAR,
  price_per_day DECIMAL,
  description TEXT,
  available BOOLEAN,
  created_at TIMESTAMP DEFAULT NOW()
);
```

### Bookings Table
```sql
CREATE TABLE bookings (
  id SERIAL PRIMARY KEY,
  user_id UUID REFERENCES users(id),
  vehicle_id INTEGER REFERENCES vehicles(id),
  start_date DATE,
  end_date DATE,
  total_cost DECIMAL,
  status VARCHAR DEFAULT 'pending',
  created_at TIMESTAMP DEFAULT NOW()
);
```

## Environment Variables for Production

```env
# Gemini API
NEXT_PUBLIC_GEMINI_API_KEY=xxx
GEMINI_API_KEY=xxx

# Database
DATABASE_URL=postgresql://...
SUPABASE_URL=https://...
SUPABASE_ANON_KEY=xxx

# Authentication
NEXTAUTH_URL=https://yourdomain.com
NEXTAUTH_SECRET=xxx

# Payment
NEXT_PUBLIC_STRIPE_KEY=pk_xxx
STRIPE_SECRET_KEY=sk_xxx

# API
NEXT_PUBLIC_API_URL=https://yourdomain.com
```

## Monitoring & Analytics

Add to Vercel dashboard:

1. **Web Analytics**: Enabled by default
2. **Performance**: Check in Vercel dashboard
3. **Error Tracking**: Integrate Sentry
   ```bash
   npm install @sentry/nextjs
   ```

## Cost Estimation

| Service | Free Tier | Cost |
|---------|-----------|------|
| Vercel | 100GB bandwidth | ~$20-100/mo |
| Supabase | 500MB database | ~$25-100/mo |
| Gemini API | 15 RPM | Pay-per-use |
| Stripe | No monthly fee | 2.9% + $0.30 |

**Total estimated**: ~$50-150/month depending on usage

## Troubleshooting

### Build fails on Vercel
- Check build logs in Vercel dashboard
- Verify environment variables are set
- Run `npm run build` locally to test

### Gemini API 401 error
- Verify API key is correct
- Check API key has Generative Language API enabled
- Regenerate key if needed

### Database connection fails
- Verify DATABASE_URL format
- Check IP whitelist if using external DB
- Test connection locally first

### Slow page loads
- Enable Image Optimization in next.config.js
- Use Next.js Middleware for caching
- Consider CDN for static assets

## Rollback

If deployment fails:

```bash
# Revert to previous version
vercel rollback

# Or redeploy specific commit
vercel --prod --force
```

## Maintenance

Regular tasks:

- [ ] Monitor error logs
- [ ] Update dependencies: `npm update`
- [ ] Check API rate limits
- [ ] Review analytics
- [ ] Backup database
- [ ] Update security patches

## Support & Resources

- Vercel Docs: https://vercel.com/docs
- Next.js Docs: https://nextjs.org/docs
- Supabase Docs: https://supabase.com/docs
- Gemini API: https://ai.google.dev/docs

## Next Steps

1. ✅ Deploy to Vercel
2. ⏳ Set up database
3. ⏳ Implement authentication
4. ⏳ Add payment processing
5. ⏳ Create admin dashboard
6. ⏳ Set up email notifications
7. ⏳ Launch!
