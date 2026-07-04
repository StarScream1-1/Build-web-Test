import type { Config } from 'tailwindcss'

const config: Config = {
  content: [
    './app/**/*.{js,ts,jsx,tsx}',
    './components/**/*.{js,ts,jsx,tsx}',
  ],
  theme: {
    extend: {
      colors: {
        primary: '#FF6B35',
        primaryLight: '#FFE8DD',
        secondary: '#6B2C91',
        secondaryLight: '#E8D5F2',
        background: '#F5F5F5',
        surface: '#FFFFFF',
        text: '#1A1A1A',
        textSecondary: '#666666',
        border: '#E0E0E0',
      },
    },
  },
  plugins: [],
}
export default config
