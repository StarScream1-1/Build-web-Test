'use client'

import { useState, useEffect } from 'react'
import Link from 'next/link'
import Navigation from '@/components/Navigation'

export default function HomePage() {
  const [user, setUser] = useState<{ name: string } | null>(null)

  useEffect(() => {
    // TODO: Fetch user data from API
    setUser({ name: 'User' })
  }, [])

  return (
    <div className="min-h-screen bg-background">
      <Navigation />

      <main className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
        <div className="mb-8">
          <h1 className="text-4xl font-bold text-text mb-2">
            Welcome back, {user?.name}!
          </h1>
          <p className="text-textSecondary">Browse materials and vehicles or get support</p>
        </div>

        <div className="grid grid-cols-1 md:grid-cols-2 gap-6 mb-12">
          <Link href="/materials" className="group">
            <div className="bg-gradient-to-br from-primary to-primaryLight rounded-2xl p-8 shadow-lg hover:shadow-xl transition cursor-pointer">
              <div className="text-5xl mb-4">📦</div>
              <h2 className="text-2xl font-bold text-text mb-2">Construction Materials</h2>
              <p className="text-textSecondary">Browse bricks, cement, rebar, and more</p>
              <div className="mt-4 inline-block px-4 py-2 bg-primary text-white rounded-lg group-hover:bg-opacity-90 transition">
                Browse Materials →
              </div>
            </div>
          </Link>

          <Link href="/vehicles" className="group">
            <div className="bg-gradient-to-br from-secondary to-secondaryLight rounded-2xl p-8 shadow-lg hover:shadow-xl transition cursor-pointer">
              <div className="text-5xl mb-4">🚚</div>
              <h2 className="text-2xl font-bold text-text mb-2">Vehicle Rentals</h2>
              <p className="text-textSecondary">Trucks, excavators, cranes, and more</p>
              <div className="mt-4 inline-block px-4 py-2 bg-secondary text-white rounded-lg group-hover:bg-opacity-90 transition">
                Browse Vehicles →
              </div>
            </div>
          </Link>
        </div>

        <div className="bg-white rounded-2xl shadow-lg p-8">
          <h2 className="text-2xl font-bold text-text mb-4">Recent Orders</h2>
          <p className="text-textSecondary">You haven't placed any orders yet.</p>
        </div>
      </main>
    </div>
  )
}
