package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val category: String,
    val price: Double,
    val description: String,
    val stock: Int,
    val rating: Float,
    val imageUrl: String
)

@Entity(tableName = "vehicles")
data class VehicleEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val category: String,
    val rentalPrice: Double, // Price per day
    val isDriverAvailable: Boolean,
    val capacity: String,
    val isAvailable: Boolean,
    val imageUrl: String
)

@Entity(tableName = "cart_items")
data class CartItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val productId: Int,
    val quantity: Int
)

@Entity(tableName = "bookings")
data class BookingEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val vehicleId: Int,
    val vehicleName: String,
    val vehicleImage: String,
    val rentalDate: String,
    val durationDays: Int,
    val pickupLocation: String,
    val deliveryLocation: String,
    val paymentMethod: String,
    val totalCost: Double,
    val status: String, // "Pending", "Confirmed", "In Progress", "Completed", "Cancelled"
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val itemsSummary: String, // e.g., "3x Cement, 1x Red Bricks"
    val totalCost: Double,
    val deliveryLocation: String,
    val paymentMethod: String,
    val status: String, // "Processing", "Shipped", "Out for Delivery", "Delivered"
    val date: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "notifications")
data class NotificationEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val message: String,
    val timestamp: Long = System.currentTimeMillis(),
    val isRead: Boolean = false,
    val type: String // "Order", "Booking", "Promo", "System"
)

@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val itemId: Int, // Can be productId or vehicleId
    val isVehicle: Boolean
)

@Entity(tableName = "chat_messages")
data class ChatMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val sender: String, // "user" or "ai"
    val text: String,
    val timestamp: Long = System.currentTimeMillis()
)
