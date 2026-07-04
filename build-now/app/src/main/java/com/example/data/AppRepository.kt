package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import kotlinx.coroutines.Dispatchers

class AppRepository(private val appDao: AppDao) {

    // --- Flows ---
    val allProducts: Flow<List<ProductEntity>> = appDao.getAllProducts()
    val allVehicles: Flow<List<VehicleEntity>> = appDao.getAllVehicles()
    val cartItems: Flow<List<CartItemEntity>> = appDao.getCartItems()
    val allBookings: Flow<List<BookingEntity>> = appDao.getAllBookings()
    val allOrders: Flow<List<OrderEntity>> = appDao.getAllOrders()
    val allNotifications: Flow<List<NotificationEntity>> = appDao.getAllNotifications()
    val allFavorites: Flow<List<FavoriteEntity>> = appDao.getAllFavorites()
    val chatMessages: Flow<List<ChatMessageEntity>> = appDao.getAllChatMessages()

    // --- Prepopulation checks and logic ---
    suspend fun checkAndPrepopulate() = withContext(Dispatchers.IO) {
        val productsList = allProducts.first()
        if (productsList.isEmpty()) {
            getInitialProducts().forEach { appDao.insertProduct(it) }
        }

        val vehiclesList = allVehicles.first()
        if (vehiclesList.isEmpty()) {
            getInitialVehicles().forEach { appDao.insertVehicle(it) }
        }

        val notificationsList = allNotifications.first()
        if (notificationsList.isEmpty()) {
            getInitialNotifications().forEach { appDao.insertNotification(it) }
        }
    }

    // --- Product operations ---
    suspend fun addProduct(product: ProductEntity) = appDao.insertProduct(product)
    suspend fun updateProduct(product: ProductEntity) = appDao.updateProduct(product)
    suspend fun deleteProductById(id: Int) = appDao.deleteProductById(id)

    // --- Vehicle operations ---
    suspend fun addVehicle(vehicle: VehicleEntity) = appDao.insertVehicle(vehicle)
    suspend fun updateVehicle(vehicle: VehicleEntity) = appDao.updateVehicle(vehicle)
    suspend fun deleteVehicleById(id: Int) = appDao.deleteVehicleById(id)

    // --- Cart operations ---
    suspend fun addCartItem(item: CartItemEntity) = appDao.insertCartItem(item)
    suspend fun updateCartItem(item: CartItemEntity) = appDao.updateCartItem(item)
    suspend fun deleteCartItem(item: CartItemEntity) = appDao.deleteCartItem(item)
    suspend fun deleteCartItemByProductId(productId: Int) = appDao.deleteCartItemByProductId(productId)
    suspend fun clearCart() = appDao.clearCart()

    // --- Booking operations ---
    suspend fun addBooking(booking: BookingEntity) = appDao.insertBooking(booking)
    suspend fun updateBooking(booking: BookingEntity) = appDao.updateBooking(booking)
    suspend fun deleteBooking(booking: BookingEntity) = appDao.deleteBooking(booking)

    // --- Order operations ---
    suspend fun addOrder(order: OrderEntity) = appDao.insertOrder(order)
    suspend fun updateOrder(order: OrderEntity) = appDao.updateOrder(order)

    // --- Notification operations ---
    suspend fun addNotification(notification: NotificationEntity) = appDao.insertNotification(notification)
    suspend fun markAllNotificationsAsRead() = appDao.markAllNotificationsAsRead()

    // --- Favorite operations ---
    suspend fun toggleFavorite(itemId: Int, isVehicle: Boolean) {
        val current = allFavorites.first()
        val exists = current.any { it.itemId == itemId && it.isVehicle == isVehicle }
        if (exists) {
            appDao.deleteFavorite(itemId, isVehicle)
        } else {
            appDao.insertFavorite(FavoriteEntity(itemId = itemId, isVehicle = isVehicle))
        }
    }

    // --- Chat support operations ---
    suspend fun addChatMessage(message: ChatMessageEntity) = appDao.insertChatMessage(message)
    suspend fun clearChatMessages() = appDao.clearChatMessages()

    // --- Prepopulation helper lists ---
    private fun getInitialProducts(): List<ProductEntity> = listOf(
        ProductEntity(
            name = "Red Clay Bricks",
            category = "Bricks",
            price = 1.25,
            description = "High-strength, durable red clay bricks, ideal for structural masonry, load-bearing walls, and aesthetic exterior brickwork. Excellent thermal performance.",
            stock = 5000,
            rating = 4.8f,
            imageUrl = "https://images.unsplash.com/photo-1590069261209-f8e9b8642343?auto=format&fit=crop&q=80&w=400"
        ),
        ProductEntity(
            name = "Premium Portland Cement (50kg)",
            category = "Cement",
            price = 8.75,
            description = "High-grade general-purpose portland cement. Perfect for concrete mixtures, high-strength mortar beds, plastering, and structural columns.",
            stock = 450,
            rating = 4.9f,
            imageUrl = "https://images.unsplash.com/photo-1517646287270-a5a9ca602e5c?auto=format&fit=crop&q=80&w=400"
        ),
        ProductEntity(
            name = "Fine River Sand (Cubic Meter)",
            category = "Sand",
            price = 45.00,
            description = "Clean, silt-free, finely screened river sand. Critical for fine plastering, laying bricks, tile mortar, and masonry mixtures.",
            stock = 120,
            rating = 4.6f,
            imageUrl = "https://images.unsplash.com/photo-1604147706283-d7119b5b822c?auto=format&fit=crop&q=80&w=400"
        ),
        ProductEntity(
            name = "Crushed Limestone Granite",
            category = "Stone",
            price = 62.50,
            description = "Aggregated crushed granite stone (3/4-inch diameter). Perfect for creating heavy-duty concrete, foundations, paving bases, and landscaping drainage.",
            stock = 85,
            rating = 4.7f,
            imageUrl = "https://images.unsplash.com/photo-1578328819058-b69f3a3b0f6b?auto=format&fit=crop&q=80&w=400"
        ),
        ProductEntity(
            name = "Steel Rebar Rods Grade 60 (12mm)",
            category = "Rods (Steel Rebar)",
            price = 14.20,
            description = "Heavy-gauge, high-tensile deformed carbon steel reinforcing bar for concrete reinforcement. Meets ASTM A615 standards for structural safety.",
            stock = 800,
            rating = 4.9f,
            imageUrl = "https://images.unsplash.com/photo-1504307651254-35680f356dfd?auto=format&fit=crop&q=80&w=400"
        ),
        ProductEntity(
            name = "Premium Indoor Wood Finish (5L)",
            category = "Paint",
            price = 42.00,
            description = "Water-resistant, high-gloss clear varnish wood paint. Shields wooden doors, window frames, and structural furniture from rotting, termites, and scratch marks.",
            stock = 95,
            rating = 4.7f,
            imageUrl = "https://images.unsplash.com/photo-1562259949-e8e7689d7828?auto=format&fit=crop&q=80&w=400"
        ),
        ProductEntity(
            name = "Douglas Fir Framing Lumber (2x4x8')",
            category = "Wood",
            price = 5.90,
            description = "Premium structural lumber dried in kilns for minimal wrapping. Ideal for wall framing, truss assembly, interior partitioning, and temporary concrete framing.",
            stock = 380,
            rating = 4.5f,
            imageUrl = "https://images.unsplash.com/photo-1533090161767-e6ffed986c88?auto=format&fit=crop&q=80&w=400"
        ),
        ProductEntity(
            name = "Galvanized Deck Screws (500 Pack)",
            category = "Screws",
            price = 12.99,
            description = "Corrosion-resistant steel wood screws with flat countersunk heads. Specially coated to withstand outdoor environmental conditions without rusting.",
            stock = 240,
            rating = 4.6f,
            imageUrl = "https://images.unsplash.com/photo-1581244277943-fe4a9c777189?auto=format&fit=crop&q=80&w=400"
        ),
        ProductEntity(
            name = "Common Wire Framing Nails (1kg)",
            category = "Nails",
            price = 7.50,
            description = "Thick, high-strength flat head carbon steel wire nails (3-inch). Perfect for general heavy timber framing, wooden box assembly, and structural construction.",
            stock = 190,
            rating = 4.4f,
            imageUrl = "https://images.unsplash.com/photo-1566353386634-8c8713d29486?auto=format&fit=crop&q=80&w=400"
        ),
        ProductEntity(
            name = "PVC High-Pressure Water Pipe (1\")",
            category = "Pipes",
            price = 9.80,
            description = "Schedule 40 industrial-grade white PVC pipe (10 feet length). Designed for reliable high-pressure fresh water lines, agricultural plumbing, and underground water drainage.",
            stock = 320,
            rating = 4.8f,
            imageUrl = "https://images.unsplash.com/photo-1585144860106-998ca0f2922a?auto=format&fit=crop&q=80&w=400"
        ),
        ProductEntity(
            name = "Polished Ceramic Floor Tiles (Box)",
            category = "Tiles",
            price = 28.50,
            description = "Box of 10 modern marble-pattern glossy ceramic tiles (60x60cm). Features a scratch-resistant glazed top coat perfect for luxurious bathroom and living room layouts.",
            stock = 150,
            rating = 4.7f,
            imageUrl = "https://images.unsplash.com/photo-1502005229762-fc1b2b812ca5?auto=format&fit=crop&q=80&w=400"
        ),
        ProductEntity(
            name = "Copper Wire Romex Cable (50m)",
            category = "Electrical Materials",
            price = 54.00,
            description = "High-conductivity sheathed non-metallic copper cable (12/2 gauge). Excellent for indoor residential branch wiring, outlet panels, and heavy-duty light fixtures.",
            stock = 80,
            rating = 4.9f,
            imageUrl = "https://images.unsplash.com/photo-1558346490-a72e53ae2d4f?auto=format&fit=crop&q=80&w=400"
        ),
        ProductEntity(
            name = "Double-Paned Tempered Window Glass",
            category = "Glass",
            price = 75.00,
            description = "Energy-efficient double-glazed tempered clear glass. Minimizes outer sound pollution and optimizes heat preservation. Ready for framing.",
            stock = 40,
            rating = 4.8f,
            imageUrl = "https://images.unsplash.com/photo-1513694203232-719a280e022f?auto=format&fit=crop&q=80&w=400"
        ),
        ProductEntity(
            name = "Asphalt Architectural Shingles (Bundle)",
            category = "Roofing Materials",
            price = 39.99,
            description = "Premium thick laminate fiberglass asphalt shingles. Provides supreme Class-A fire resistance and wind protection up to 130 mph. Elegant dark slate finish.",
            stock = 110,
            rating = 4.6f,
            imageUrl = "https://images.unsplash.com/photo-1632759162444-14ef042a98f4?auto=format&fit=crop&q=80&w=400"
        ),
        ProductEntity(
            name = "Solid Mahogany Main Entrance Door",
            category = "Doors & Windows",
            price = 310.00,
            description = "Exquisite solid mahogany wooden entrance door with secure pre-cut lock handles. Features detailed classic panel carvings and is ready for staining.",
            stock = 15,
            rating = 4.9f,
            imageUrl = "https://images.unsplash.com/photo-1486406146926-c627a92ad1ab?auto=format&fit=crop&q=80&w=400"
        )
    )

    private fun getInitialVehicles(): List<VehicleEntity> = listOf(
        VehicleEntity(
            name = "Heavy Flatbed Logistics Truck",
            category = "Trucks",
            rentalPrice = 135.00,
            isDriverAvailable = true,
            capacity = "12 Tons payload",
            isAvailable = true,
            imageUrl = "https://images.unsplash.com/photo-1601584115197-04ecc0da31d7?auto=format&fit=crop&q=80&w=400"
        ),
        VehicleEntity(
            name = "Ford Super-Duty Cargo Pick-up",
            category = "Pickup Vans",
            rentalPrice = 65.00,
            isDriverAvailable = true,
            capacity = "2.5 Tons payload",
            isAvailable = true,
            imageUrl = "https://images.unsplash.com/photo-1533473359331-0135ef1b58bf?auto=format&fit=crop&q=80&w=400"
        ),
        VehicleEntity(
            name = "CAT 320 Hydraulic Crawler Excavator",
            category = "Excavators",
            rentalPrice = 340.00,
            isDriverAvailable = true,
            capacity = "22 Tons operating weight",
            isAvailable = true,
            imageUrl = "https://images.unsplash.com/photo-1579758629938-03607ccdbaba?auto=format&fit=crop&q=80&w=400"
        ),
        VehicleEntity(
            name = "Komatsu D65 Heavy Crawler Bulldozer",
            category = "Bulldozers",
            rentalPrice = 295.00,
            isDriverAvailable = true,
            capacity = "19 Tons blade capacity",
            isAvailable = true,
            imageUrl = "https://images.unsplash.com/photo-1541625602330-2277a4c46182?auto=format&fit=crop&q=80&w=400"
        ),
        VehicleEntity(
            name = "SANY 50-Ton Mobile Hydraulic Crane",
            category = "Cranes",
            rentalPrice = 480.00,
            isDriverAvailable = true,
            capacity = "50 Tons max lift",
            isAvailable = true,
            imageUrl = "https://images.unsplash.com/photo-1542401886-65d6c61db217?auto=format&fit=crop&q=80&w=400"
        ),
        VehicleEntity(
            name = "Tri-Axle Heavy Dump Truck",
            category = "Dump Trucks",
            rentalPrice = 155.00,
            isDriverAvailable = true,
            capacity = "18 Cubic Yards",
            isAvailable = true,
            imageUrl = "https://images.unsplash.com/photo-1586528116311-ad8dd3c8310d?auto=format&fit=crop&q=80&w=400"
        ),
        VehicleEntity(
            name = "Toyota 3-Ton Electric Forklift",
            category = "Forklifts",
            rentalPrice = 75.00,
            isDriverAvailable = false,
            capacity = "3 Tons lift capacity",
            isAvailable = true,
            imageUrl = "https://images.unsplash.com/photo-1605787020600-b9ebd5df1d07?auto=format&fit=crop&q=80&w=400"
        ),
        VehicleEntity(
            name = "Hamm 12-Ton Double Drum Asphalt Roller",
            category = "Road Rollers",
            rentalPrice = 145.00,
            isDriverAvailable = true,
            capacity = "12 Tons compactor weight",
            isAvailable = true,
            imageUrl = "https://images.unsplash.com/photo-1504307651254-35680f356dfd?auto=format&fit=crop&q=80&w=400"
        ),
        VehicleEntity(
            name = "Heavy-Duty Rotary Concrete Mixer Truck",
            category = "Concrete Mixers",
            rentalPrice = 210.00,
            isDriverAvailable = true,
            capacity = "9 Cubic Meters volume",
            isAvailable = true,
            imageUrl = "https://images.unsplash.com/photo-1563986768609-322da13575f3?auto=format&fit=crop&q=80&w=400"
        ),
        VehicleEntity(
            name = "Volvo L120 Heavy Wheel Loader",
            category = "Loaders",
            rentalPrice = 230.00,
            isDriverAvailable = true,
            capacity = "6 Tons bucket capacity",
            isAvailable = true,
            imageUrl = "https://images.unsplash.com/photo-1579758629938-03607ccdbaba?auto=format&fit=crop&q=80&w=400"
        )
    )

    private fun getInitialNotifications(): List<NotificationEntity> = listOf(
        NotificationEntity(
            title = "Welcome to Build Now!",
            message = "Your premium portal to purchase heavy-duty construction materials and hire high-performance heavy vehicles. Enjoy a seamless build experience!",
            type = "System"
        ),
        NotificationEntity(
            title = "Grand Opening Promo Offer!",
            message = "Get 15% discount on all cement and steel rebar purchases this week! Use checkout coupon code 'BUILD15'.",
            type = "Promo"
        )
    )
}
