'use client'

import { useState } from 'react'
import Link from 'next/link'
import Navigation from '@/components/Navigation'

interface Material {
  id: number
  name: string
  category: string
  price: number
  image: string
  description: string
}

const MATERIALS: Material[] = [
  { id: 1, name: 'Red Bricks', category: 'Bricks', price: 0.50, image: '🧱', description: 'Premium quality red bricks' },
  { id: 2, name: 'Portland Cement', category: 'Cement', price: 12.99, image: '⚪', description: '50kg bag of Portland cement' },
  { id: 3, name: 'Rebar Rod (12mm)', category: 'Rebar', price: 2.50, image: '⚙️', description: 'High strength reinforcement rebar' },
  { id: 4, name: 'PVC Pipes (2")', category: 'Plumbing', price: 5.99, image: '🔧', description: 'Durable PVC piping' },
  { id: 5, name: 'Electrical Wire (1mm²)', category: 'Electrical', price: 0.30, image: '⚡', description: 'Copper electrical wire' },
  { id: 6, name: 'Wood Plank (2x4)', category: 'Wood', price: 8.99, image: '🪵', description: 'Treated pine wood planks' },
  { id: 7, name: 'Nails (1kg)', category: 'Hardware', price: 2.99, image: '📌', description: 'Mixed size nails' },
  { id: 8, name: 'Concrete Mix (25kg)', category: 'Cement', price: 15.99, image: '🪨', description: 'Ready-mix concrete' },
]

export default function MaterialsPage() {
  const [cart, setCart] = useState<number[]>([])
  const [filter, setFilter] = useState('All')

  const categories = ['All', 'Bricks', 'Cement', 'Rebar', 'Plumbing', 'Electrical', 'Wood', 'Hardware']
  const filteredMaterials = filter === 'All' ? MATERIALS : MATERIALS.filter(m => m.category === filter)

  const addToCart = (id: number) => {
    setCart([...cart, id])
  }

  return (
    <div className="min-h-screen bg-background">
      <Navigation cartItems={cart.length} />

      <main className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
        <div className="mb-8">
          <h1 className="text-4xl font-bold text-text mb-2">Construction Materials</h1>
          <p className="text-textSecondary">Find everything you need for your project</p>
        </div>

        {/* Filter */}
        <div className="mb-8 flex flex-wrap gap-2">
          {categories.map((cat) => (
            <button
              key={cat}
              onClick={() => setFilter(cat)}
              className={`px-4 py-2 rounded-lg transition font-medium ${
                filter === cat
                  ? 'bg-primary text-white'
                  : 'bg-white border border-border text-text hover:border-primary'
              }`}
            >
              {cat}
            </button>
          ))}
        </div>

        {/* Grid */}
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
          {filteredMaterials.map((material) => (
            <div key={material.id} className="bg-white rounded-xl shadow-md hover:shadow-lg transition overflow-hidden">
              <div className="bg-gray-100 h-40 flex items-center justify-center text-6xl">
                {material.image}
              </div>
              <div className="p-4">
                <p className="text-sm text-primary font-medium">{material.category}</p>
                <h3 className="text-lg font-bold text-text mb-2">{material.name}</h3>
                <p className="text-sm text-textSecondary mb-4">{material.description}</p>
                <div className="flex justify-between items-center">
                  <span className="text-xl font-bold text-primary">${material.price.toFixed(2)}</span>
                  <button
                    onClick={() => addToCart(material.id)}
                    className="px-4 py-2 bg-primary text-white rounded-lg hover:bg-opacity-90 transition font-medium text-sm"
                  >
                    Add
                  </button>
                </div>
              </div>
            </div>
          ))}
        </div>
      </main>
    </div>
  )
}
