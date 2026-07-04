import type { Metadata } from 'next'
import './globals.css'

export const metadata: Metadata = {
  title: 'Build Now - Construction Materials & Vehicle Rentals',
  description: 'One-stop marketplace for construction materials and vehicle rentals with AI support',
}

export default function RootLayout({
  children,
}: {
  children: React.ReactNode
}) {
  return (
    <html lang="en">
      <body className="bg-background text-text">{children}</body>
    </html>
  )
}
