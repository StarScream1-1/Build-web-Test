'use client'

import { useState } from 'react'
import Link from 'next/link'

export default function LandingPage() {
  return (
    <div className="min-h-screen bg-gradient-to-b from-primary to-secondary">
      <nav className="bg-white shadow-sm sticky top-0 z-50">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-4 flex justify-between items-center">
          <div className="flex items-center gap-2">
            <div className="w-10 h-10 rounded-full bg-gradient-to-br from-primary to-secondary flex items-center justify-center text-white font-bold">
              B
            </div>
            <h1 className="text-2xl font-bold text-text">Build Now</h1>
          </div>
          <div className="flex gap-4">
            <Link href="/login" className="px-4 py-2 text-primary font-medium hover:bg-primaryLight rounded-lg transition">
              Login
            </Link>
            <Link href="/signup" className="px-4 py-2 bg-primary text-white font-medium rounded-lg hover:bg-opacity-90 transition">
              Sign Up
            </Link>
          </div>
        </div>
      </nav>

      <main className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-20 text-white">
        <div className="text-center mb-20">
          <h2 className="text-5xl font-bold mb-6">
            Build Your Dreams with Us
          </h2>
          <p className="text-xl text-gray-100 mb-8 max-w-2xl mx-auto">
            One-stop marketplace for premium construction materials and high-performance vehicles, backed by AI-powered support
          </p>
          <Link href="/materials" className="inline-block px-8 py-3 bg-white text-primary font-bold rounded-lg hover:bg-gray-100 transition text-lg">
            Start Shopping
          </Link>
        </div>

        <div className="grid grid-cols-1 md:grid-cols-3 gap-8">
          <div className="bg-white/10 backdrop-blur rounded-xl p-8 text-center">
            <div className="text-4xl mb-4">📦</div>
            <h3 className="text-2xl font-bold mb-4">Premium Materials</h3>
            <p>Bricks, cement, rebar, plumbing, electrical parts, and more</p>
          </div>
          <div className="bg-white/10 backdrop-blur rounded-xl p-8 text-center">
            <div className="text-4xl mb-4">🚚</div>
            <h3 className="text-2xl font-bold mb-4">Vehicle Rentals</h3>
            <p>Trucks, excavators, bulldozers, cranes, and concrete mixers</p>
          </div>
          <div className="bg-white/10 backdrop-blur rounded-xl p-8 text-center">
            <div className="text-4xl mb-4">🤖</div>
            <h3 className="text-2xl font-bold mb-4">AI Support</h3>
            <p>24/7 Buildy chatbot assistance for all your questions</p>
          </div>
        </div>
      </main>
    </div>
  )
}
