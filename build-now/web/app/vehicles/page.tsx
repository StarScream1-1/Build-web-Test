'use client'

import { useState } from 'react'
import Navigation from '@/components/Navigation'

interface Vehicle {
  id: number
  name: string
  type: string
  pricePerDay: number
  image: string
  description: string
  capacity: string
}

const VEHICLES: Vehicle[] = [
  { id: 1, name: 'Pickup Truck', type: 'Truck', pricePerDay: 45, image: '🚙', description: 'Medium duty pickup', capacity: '2 passengers' },
  { id: 2, name: 'Dump Truck', type: 'Truck', pricePerDay: 75, image: '🚚', description: 'Heavy duty dump truck', capacity: '2 passengers' },
  { id: 3, name: 'Excavator', type: 'Heavy Equipment', pricePerDay: 150, image: '🔨', description: 'CAT excavator', capacity: '1 operator' },
  { id: 4, name: 'Bulldozer', type: 'Heavy Equipment', pricePerDay: 200, image: '🏗️', description: 'Heavy bulldozer', capacity: '1 operator' },
  { id: 5, name: 'Mobile Crane', type: 'Crane', pricePerDay: 250, image: '🏭', description: '50-ton capacity crane', capacity: '1 operator' },
  { id: 6, name: 'Concrete Mixer', type: 'Equipment', pricePerDay: 35, image: '⚙️', description: 'Electric concrete mixer', capacity: 'N/A' },
  { id: 7, name: 'Road Roller', type: 'Equipment', pricePerDay: 65, image: '🛣️', description: 'Compaction roller', capacity: '1 operator' },
  { id: 8, name: 'Delivery Van', type: 'Van', pricePerDay: 40, image: '🚐', description: 'Enclosed delivery van', capacity: '2 passengers' },
]

export default function VehiclesPage() {
  const [bookings, setBookings] = useState<number[]>([])
  const [filter, setFilter] = useState('All')

  const types = ['All', 'Truck', 'Heavy Equipment', 'Crane', 'Equipment', 'Van']
  const filteredVehicles = filter === 'All' ? VEHICLES : VEHICLES.filter(v => v.type === filter)

  const bookVehicle = (id: number) => {
    setBookings([...bookings, id])
  }

  return (
    <div className="min-h-screen bg-background">
      <Navigation cartItems={bookings.length} />

      <main className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
        <div className="mb-8">
          <h1 className="text-4xl font-bold text-text mb-2">Vehicle Rentals</h1>
          <p className="text-textSecondary">Rent the perfect vehicle for your project</p>
        </div>

        {/* Filter */}
        <div className="mb-8 flex flex-wrap gap-2">
          {types.map((type) => (
            <button
              key={type}
              onClick={() => setFilter(type)}
              className={`px-4 py-2 rounded-lg transition font-medium ${
                filter === type
                  ? 'bg-secondary text-white'
                  : 'bg-white border border-border text-text hover:border-secondary'
              }`}
            >
              {type}
            </button>
          ))}
        </div>

        {/* Grid */}
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
          {filteredVehicles.map((vehicle) => (
            <div key={vehicle.id} className="bg-white rounded-xl shadow-md hover:shadow-lg transition overflow-hidden">
              <div className="bg-gray-100 h-40 flex items-center justify-center text-6xl">
                {vehicle.image}
              </div>
              <div className="p-4">
                <p className="text-sm text-secondary font-medium">{vehicle.type}</p>
                <h3 className="text-lg font-bold text-text mb-2">{vehicle.name}</h3>
                <p className="text-sm text-textSecondary mb-2">{vehicle.description}</p>
                <p className="text-xs text-textSecondary mb-4">📍 {vehicle.capacity}</p>
                <div className="flex justify-between items-center">
                  <span className="text-lg font-bold text-secondary">${vehicle.pricePerDay}/day</span>
                  <button
                    onClick={() => bookVehicle(vehicle.id)}
                    className="px-4 py-2 bg-secondary text-white rounded-lg hover:bg-opacity-90 transition font-medium text-sm"
                  >
                    Book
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
