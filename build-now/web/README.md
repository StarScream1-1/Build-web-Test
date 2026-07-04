# Build Now - Web Application

A modern web application for construction materials and vehicle rentals marketplace with AI-powered customer support.

## Features

- 🛍️ **Browse Materials** - Browse and purchase construction materials (bricks, cement, rebar, etc.)
- 🚚 **Vehicle Rentals** - Rent construction vehicles (trucks, excavators, cranes, etc.)
- 🤖 **AI Chat Support** - 24/7 Buildy chatbot powered by Google Gemini API
- 👤 **User Accounts** - Create accounts, manage orders, and track shipments
- 📱 **Responsive Design** - Works on desktop, tablet, and mobile devices

## Tech Stack

- **Frontend**: Next.js 14, React, TypeScript, TailwindCSS
- **Backend**: Next.js API Routes
- **AI**: Google Gemini API
- **Deployment**: Vercel
- **Database**: (To be configured - Supabase recommended)

## Getting Started

### Prerequisites

- Node.js 18+ 
- npm or yarn

### Installation

1. Clone the repository
```bash
cd web
npm install
```

2. Create `.env.local` file in the `web` directory:
```bash
cp .env.example .env.local
```

3. Add your Google Gemini API key to `.env.local`:
```
NEXT_PUBLIC_GEMINI_API_KEY=your_api_key_here
GEMINI_API_KEY=your_api_key_here
```

### Running Locally

```bash
npm run dev
```

Open [http://localhost:3000](http://localhost:3000) in your browser.

## Project Structure

```
web/
├── app/                  # Next.js app directory
│   ├── api/             # API routes
│   ├── layout.tsx       # Root layout
│   ├── page.tsx         # Landing page
│   ├── login/           # Login page
│   ├── signup/          # Sign up page
│   ├── home/            # Home page
│   ├── materials/       # Materials listing
│   ├── vehicles/        # Vehicle rentals
│   └── chat/            # Chat support
├── components/          # Reusable React components
├── lib/                 # Utility functions
├── public/              # Static assets
├── tailwind.config.ts   # Tailwind CSS config
├── tsconfig.json        # TypeScript config
└── next.config.js       # Next.js config
```

## Environment Variables

| Variable | Description | Required |
|----------|-------------|----------|
| `NEXT_PUBLIC_GEMINI_API_KEY` | Google Gemini API key (public) | Yes |
| `GEMINI_API_KEY` | Google Gemini API key (server-side) | Yes |
| `NEXT_PUBLIC_API_URL` | API base URL | No |

## Deployment to Vercel

### Quick Deploy

1. Push your code to GitHub
2. Go to [vercel.com](https://vercel.com)
3. Click "New Project" and select your repository
4. Add environment variables in the Vercel dashboard
5. Click "Deploy"

### Manual Steps

```bash
# Install Vercel CLI
npm i -g vercel

# Deploy
vercel
```

## Database Setup (Recommended)

For production, set up a database:

### Option 1: Supabase (Recommended)
1. Create account at [supabase.com](https://supabase.com)
2. Create a new project
3. Use the provided connection string in `.env.local`
4. Create tables for users, materials, vehicles, orders

### Option 2: Firebase
1. Create project at [firebase.google.com](https://firebase.google.com)
2. Add Firebase config to `.env.local`
3. Use Firebase for auth and database

## Available Routes

| Route | Purpose |
|-------|---------|
| `/` | Landing page |
| `/login` | User login |
| `/signup` | User registration |
| `/home` | Dashboard |
| `/materials` | Browse materials |
| `/vehicles` | Browse vehicles |
| `/chat` | AI chat support |
| `/profile` | User profile |
| `/api/chat` | Chat API endpoint |

## Next Steps

- [ ] Set up database (Supabase/Firebase)
- [ ] Implement authentication (NextAuth.js or Supabase Auth)
- [ ] Add payment integration (Stripe)
- [ ] Create admin dashboard
- [ ] Add image uploads
- [ ] Set up order tracking
- [ ] Implement real-time notifications
- [ ] Add customer reviews

## API Endpoints

### Chat API
```
POST /api/chat
Body: {
  messages: Array<{ text: string, sender: 'user' | 'bot' }>
}
Response: { response: string }
```

## Scripts

- `npm run dev` - Start development server
- `npm run build` - Build for production
- `npm start` - Start production server
- `npm run lint` - Run ESLint

## Troubleshooting

### Gemini API errors
- Check your API key in `.env.local`
- Verify API key has Generative Language API enabled
- Check rate limits

### Build errors
- Delete `.next` folder and rebuild
- Clear node_modules and reinstall: `rm -rf node_modules && npm install`

## License

MIT

## Support

For questions or issues, please contact support or create an issue in the repository.
