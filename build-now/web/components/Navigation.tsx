'use client'

import Link from 'next/link'
import { useState } from 'react'

interface NavigationProps {
  cartItems?: number
}

export default function Navigation({ cartItems = 0 }: NavigationProps) {
  const [mobileMenuOpen, setMobileMenuOpen] = useState(false)

  return (
    <nav className="bg-white shadow-md sticky top-0 z-50">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div className="flex justify-between items-center h-16">
          {/* Logo */}
          <Link href="/home" className="flex items-center gap-2 font-bold text-xl">
            <div className="w-10 h-10 rounded-full bg-gradient-to-br from-primary to-secondary flex items-center justify-center text-white">
              B
            </div>
            <span className="hidden sm:inline text-text">Build Now</span>
          </Link>

          {/* Desktop Menu */}
          <div className="hidden md:flex gap-8 items-center">
            <Link href="/materials" className="text-text hover:text-primary transition font-medium">
              Materials
            </Link>
            <Link href="/vehicles" className="text-text hover:text-secondary transition font-medium">
              Vehicles
            </Link>
            <Link href="/chat" className="text-text hover:text-primary transition font-medium">
              Support
            </Link>
            <Link href="/profile" className="text-text hover:text-primary transition font-medium">
              Profile
            </Link>
          </div>

          {/* Cart & Menu */}
          <div className="flex items-center gap-4">
            <Link
              href="/cart"
              className="relative p-2 text-text hover:text-primary transition"
            >
              🛒
              {cartItems > 0 && (
                <span className="absolute -top-1 -right-1 bg-primary text-white text-xs rounded-full w-5 h-5 flex items-center justify-center">
                  {cartItems}
                </span>
              )}
            </Link>
            
            <button
              className="md:hidden text-2xl"
              onClick={() => setMobileMenuOpen(!mobileMenuOpen)}
            >
              ☰
            </button>
          </div>
        </div>

        {/* Mobile Menu */}
        {mobileMenuOpen && (
          <div className="md:hidden pb-4 flex flex-col gap-2">
            <Link href="/materials" className="px-4 py-2 text-text hover:bg-primaryLight rounded transition">
              Materials
            </Link>
            <Link href="/vehicles" className="px-4 py-2 text-text hover:bg-secondaryLight rounded transition">
              Vehicles
            </Link>
            <Link href="/chat" className="px-4 py-2 text-text hover:bg-primaryLight rounded transition">
              Support
            </Link>
            <Link href="/profile" className="px-4 py-2 text-text hover:bg-primaryLight rounded transition">
              Profile
            </Link>
          </div>
        )}
      </div>
    </nav>
  )
}
