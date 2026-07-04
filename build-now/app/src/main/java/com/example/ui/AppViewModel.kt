package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class AppViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AppRepository

    // --- State Observables from DB ---
    val products: StateFlow<List<ProductEntity>>
    val vehicles: StateFlow<List<VehicleEntity>>
    val cartItems: StateFlow<List<CartItemEntity>>
    val bookings: StateFlow<List<BookingEntity>>
    val orders: StateFlow<List<OrderEntity>>
    val notifications: StateFlow<List<NotificationEntity>>
    val favorites: StateFlow<List<FavoriteEntity>>
    val chatMessages: StateFlow<List<ChatMessageEntity>>

    // --- Authentication State ---
    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()

    private val _userEmail = MutableStateFlow("guest@buildnow.com")
    val userEmail: StateFlow<String> = _userEmail.asStateFlow()

    private val _userName = MutableStateFlow("Guest User")
    val userName: StateFlow<String> = _userName.asStateFlow()

    private val _userPhone = MutableStateFlow("+1 (555) 321-4567")
    val userPhone: StateFlow<String> = _userPhone.asStateFlow()

    private val _userAddress = MutableStateFlow("128 Industrial Parkway, Sector 4")
    val userAddress: StateFlow<String> = _userAddress.asStateFlow()

    private val _userCardNumber = MutableStateFlow("**** **** **** 4321")
    val userCardNumber: StateFlow<String> = _userCardNumber.asStateFlow()

    // --- Active Filters / Search ---
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _maxPriceFilter = MutableStateFlow(500.0)
    val maxPriceFilter: StateFlow<Double> = _maxPriceFilter.asStateFlow()

    // --- Applied Promo Coupon ---
    private val _appliedCoupon = MutableStateFlow("")
    val appliedCoupon: StateFlow<String> = _appliedCoupon.asStateFlow()

    private val _discountPercentage = MutableStateFlow(0)
    val discountPercentage: StateFlow<Int> = _discountPercentage.asStateFlow()

    // --- Support Chat Progress ---
    private val _isChatLoading = MutableStateFlow(false)
    val isChatLoading: StateFlow<Boolean> = _isChatLoading.asStateFlow()

    init {
        val database = AppDatabase.getDatabase(application)
        repository = AppRepository(database.appDao())

        // Map flows to state flows
        products = repository.allProducts.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
        vehicles = repository.allVehicles.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
        cartItems = repository.cartItems.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
        bookings = repository.allBookings.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
        orders = repository.allOrders.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
        notifications = repository.allNotifications.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
        favorites = repository.allFavorites.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
        chatMessages = repository.chatMessages.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

        // Prepopulate database in background
        viewModelScope.launch {
            repository.checkAndPrepopulate()
        }
    }

    // --- Authentication ---
    fun login(email: String, name: String) {
        _userEmail.value = email
        _userName.value = name.ifEmpty { email.substringBefore("@").replaceFirstChar { it.uppercase() } }
        _isLoggedIn.value = true
        sendPushNotification("Security Alert", "Successfully logged in as ${_userName.value}.", "System")
    }

    fun signUp(email: String, name: String, phone: String, address: String) {
        _userEmail.value = email
        _userName.value = name
        _userPhone.value = phone
        _userAddress.value = address
        _isLoggedIn.value = true
        sendPushNotification("Welcome!", "Thank you for signing up for Build Now, ${name}!", "System")
    }

    fun logout() {
        _isLoggedIn.value = false
        _userEmail.value = "guest@buildnow.com"
        _userName.value = "Guest User"
    }

    fun updateProfile(name: String, phone: String, address: String, card: String) {
        _userName.value = name
        _userPhone.value = phone
        _userAddress.value = address
        _userCardNumber.value = card
        sendPushNotification("Profile Updated", "Your personal information has been updated successfully.", "System")
    }

    // --- Filters ---
    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setCategory(category: String) {
        _selectedCategory.value = category
    }

    fun setMaxPrice(price: Double) {
        _maxPriceFilter.value = price
    }

    // --- Favorites Wishlist ---
    fun toggleFavorite(id: Int, isVehicle: Boolean) {
        viewModelScope.launch {
            repository.toggleFavorite(id, isVehicle)
        }
    }

    // --- Cart Actions ---
    fun addToCart(productId: Int, qty: Int = 1) {
        viewModelScope.launch {
            val existing = cartItems.value.find { it.productId == productId }
            if (existing != null) {
                repository.updateCartItem(existing.copy(quantity = existing.quantity + qty))
            } else {
                repository.addCartItem(CartItemEntity(productId = productId, quantity = qty))
            }
        }
    }

    fun updateCartQuantity(productId: Int, qty: Int) {
        viewModelScope.launch {
            val existing = cartItems.value.find { it.productId == productId }
            if (existing != null) {
                if (qty <= 0) {
                    repository.deleteCartItem(existing)
                } else {
                    repository.updateCartItem(existing.copy(quantity = qty))
                }
            }
        }
    }

    fun removeFromCart(productId: Int) {
        viewModelScope.launch {
            repository.deleteCartItemByProductId(productId)
        }
    }

    // --- Coupon System ---
    fun applyCoupon(code: String): Boolean {
        return if (code.trim().uppercase() == "BUILD15") {
            _appliedCoupon.value = "BUILD15"
            _discountPercentage.value = 15
            true
        } else if (code.trim().uppercase() == "HIRE20") {
            _appliedCoupon.value = "HIRE20"
            _discountPercentage.value = 20
            true
        } else {
            false
        }
    }

    fun removeCoupon() {
        _appliedCoupon.value = ""
        _discountPercentage.value = 0
    }

    // --- Checkout Order ---
    fun checkoutCart(paymentMethod: String, address: String, total: Double, summary: String) {
        viewModelScope.launch {
            val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
            val dateStr = dateFormat.format(Date())

            val order = OrderEntity(
                itemsSummary = summary,
                totalCost = total,
                deliveryLocation = address,
                paymentMethod = paymentMethod,
                status = "Processing",
                date = dateStr
            )
            repository.addOrder(order)
            repository.clearCart()
            removeCoupon()

            sendPushNotification(
                "Order Confirmed!",
                "Your order for '$summary' has been placed successfully. Total: $${String.format(Locale.US, "%.2f", total)}.",
                "Order"
            )
        }
    }

    // --- Booking Action ---
    fun bookVehicle(
        vehicleId: Int,
        vehicleName: String,
        vehicleImage: String,
        rentalDate: String,
        durationDays: Int,
        pickupLocation: String,
        deliveryLocation: String,
        paymentMethod: String,
        totalCost: Double
    ) {
        viewModelScope.launch {
            val booking = BookingEntity(
                vehicleId = vehicleId,
                vehicleName = vehicleName,
                vehicleImage = vehicleImage,
                rentalDate = rentalDate,
                durationDays = durationDays,
                pickupLocation = pickupLocation,
                deliveryLocation = deliveryLocation,
                paymentMethod = paymentMethod,
                totalCost = totalCost,
                status = "Confirmed"
            )
            repository.addBooking(booking)

            // Trigger booking push notification
            sendPushNotification(
                "Rental Booking Confirmed!",
                "You have successfully hired the $vehicleName for $durationDays days starting $rentalDate.",
                "Booking"
            )
        }
    }

    // --- Notifications ---
    fun sendPushNotification(title: String, message: String, type: String) {
        viewModelScope.launch {
            repository.addNotification(
                NotificationEntity(
                    title = title,
                    message = message,
                    type = type
                )
            )
        }
    }

    fun markNotificationsAsRead() {
        viewModelScope.launch {
            repository.markAllNotificationsAsRead()
        }
    }

    // --- AI Chat Support ---
    fun sendSupportMessage(text: String) {
        if (text.trim().isEmpty()) return

        viewModelScope.launch {
            // Save user message
            val userMsg = ChatMessageEntity(sender = "user", text = text)
            repository.addChatMessage(userMsg)

            // Trigger loading state for AI
            _isChatLoading.value = true

            // Send full chat conversation log to Gemini Client
            val currentHistory = chatMessages.value
            val replyText = GeminiClient.getChatResponse(currentHistory)

            // Save AI reply
            val aiMsg = ChatMessageEntity(sender = "ai", text = replyText)
            repository.addChatMessage(aiMsg)

            _isChatLoading.value = false
        }
    }

    fun clearChatHistory() {
        viewModelScope.launch {
            repository.clearChatMessages()
        }
    }

    // --- Admin Operations ---
    fun adminAddProduct(name: String, category: String, price: Double, description: String, stock: Int, rating: Float, imageUrl: String) {
        viewModelScope.launch {
            repository.addProduct(
                ProductEntity(
                    name = name,
                    category = category,
                    price = price,
                    description = description,
                    stock = stock,
                    rating = rating,
                    imageUrl = imageUrl.ifEmpty { "https://images.unsplash.com/photo-1590069261209-f8e9b8642343?auto=format&fit=crop&q=80&w=400" }
                )
            )
            sendPushNotification("Admin Catalog Alert", "A new material product '$name' was successfully added to the catalog.", "System")
        }
    }

    fun adminUpdateProduct(product: ProductEntity) {
        viewModelScope.launch {
            repository.updateProduct(product)
        }
    }

    fun adminDeleteProduct(id: Int) {
        viewModelScope.launch {
            repository.deleteProductById(id)
        }
    }

    fun adminAddVehicle(name: String, category: String, price: Double, capacity: String, driverAvailable: Boolean, isAvailable: Boolean, imageUrl: String) {
        viewModelScope.launch {
            repository.addVehicle(
                VehicleEntity(
                    name = name,
                    category = category,
                    rentalPrice = price,
                    capacity = capacity,
                    isDriverAvailable = driverAvailable,
                    isAvailable = isAvailable,
                    imageUrl = imageUrl.ifEmpty { "https://images.unsplash.com/photo-1579758629938-03607ccdbaba?auto=format&fit=crop&q=80&w=400" }
                )
            )
            sendPushNotification("Admin Catalog Alert", "A new construction vehicle '$name' was added for hire.", "System")
        }
    }

    fun adminUpdateVehicle(vehicle: VehicleEntity) {
        viewModelScope.launch {
            repository.updateVehicle(vehicle)
        }
    }

    fun adminDeleteVehicle(id: Int) {
        viewModelScope.launch {
            repository.deleteVehicleById(id)
        }
    }

    fun adminUpdateOrderStatus(orderId: Int, newStatus: String) {
        viewModelScope.launch {
            orders.value.find { it.id == orderId }?.let { order ->
                repository.updateOrder(order.copy(status = newStatus))
                sendPushNotification("Order Status Update", "Your order #${orderId} is now '${newStatus}'.", "Order")
            }
        }
    }

    fun adminUpdateBookingStatus(bookingId: Int, newStatus: String) {
        viewModelScope.launch {
            bookings.value.find { it.id == bookingId }?.let { booking ->
                repository.updateBooking(booking.copy(status = newStatus))
                sendPushNotification("Booking Status Update", "Your booking for ${booking.vehicleName} is now '${newStatus}'.", "Booking")
            }
        }
    }
}

// --- ViewModel Factory ---
class AppViewModelFactory(private val application: Application) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AppViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AppViewModel(application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
