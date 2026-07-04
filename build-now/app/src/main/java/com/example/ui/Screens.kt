package com.example.ui

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.data.*
import com.example.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

// ============================================================================
// 1. AUTHENTICATION SCREEN (Login, Sign-Up, Forgot Password, Google)
// ============================================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthScreen(
    viewModel: AppViewModel,
    navController: NavController
) {
    var mode by remember { mutableStateOf("login") } // "login", "signup", "forgot"
    
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    BackgroundGradient {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
                .systemBarsPadding(),
            contentAlignment = Alignment.Center
        ) {
            LazyColumn(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth(0.95f)
            ) {
                item {
                    // Styled Launcher Logo Gradient Glow
                    Box(
                        modifier = Modifier
                            .size(100.dp)
                            .shadow(16.dp, CircleShape)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(BuildOrangeLight, BuildPurpleLight, Color.Transparent)
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Build,
                            contentDescription = "Build Now Logo",
                            tint = Color.White,
                            modifier = Modifier.size(48.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Build now",
                        fontSize = 36.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                        fontFamily = FontFamily.SansSerif,
                        letterSpacing = (-1).sp
                    )

                    Text(
                        text = "Construction Marketplace & Vehicle Hire",
                        fontSize = 14.sp,
                        color = Color(0xB3FFFFFF),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(bottom = 24.dp)
                    )
                }

                item {
                    PremiumCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("auth_card")
                    ) {
                        // Switch Tabs for Login / SignUp
                        if (mode != "forgot") {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 16.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(0x1AFFFFFF))
                            ) {
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .background(if (mode == "login") BuildBlueLight else Color.Transparent)
                                        .clickable { mode = "login" }
                                        .padding(vertical = 12.dp)
                                        .testTag("tab_login"),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("Login", color = Color.White, fontWeight = FontWeight.Bold)
                                }
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .background(if (mode == "signup") BuildPurpleLight else Color.Transparent)
                                        .clickable { mode = "signup" }
                                        .padding(vertical = 12.dp)
                                        .testTag("tab_signup"),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("Sign Up", color = Color.White, fontWeight = FontWeight.Bold)
                                }
                            }
                        } else {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { mode = "login" }
                                    .padding(bottom = 16.dp)
                            ) {
                                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = BuildBlueLight)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Back to Login", color = BuildBlueLight, fontWeight = FontWeight.SemiBold)
                            }
                        }

                        if (errorMessage.isNotEmpty()) {
                            Text(
                                text = errorMessage,
                                color = MaterialTheme.colorScheme.error,
                                fontSize = 13.sp,
                                modifier = Modifier.padding(bottom = 12.dp)
                            )
                        }

                        // Form Fields
                        if (mode == "signup") {
                            OutlinedTextField(
                                value = name,
                                onValueChange = { name = it },
                                label = { Text("Full Name", color = Color(0x99FFFFFF)) },
                                textStyle = TextStyle(color = Color.White),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = BuildPurpleLight,
                                    unfocusedBorderColor = Color(0x33FFFFFF)
                                ),
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 12.dp)
                                    .testTag("auth_name_input")
                            )

                            OutlinedTextField(
                                value = phone,
                                onValueChange = { phone = it },
                                label = { Text("Phone Number", color = Color(0x99FFFFFF)) },
                                textStyle = TextStyle(color = Color.White),
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = BuildPurpleLight,
                                    unfocusedBorderColor = Color(0x33FFFFFF)
                                ),
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 12.dp)
                            )

                            OutlinedTextField(
                                value = address,
                                onValueChange = { address = it },
                                label = { Text("Saved Delivery Address", color = Color(0x99FFFFFF)) },
                                textStyle = TextStyle(color = Color.White),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = BuildPurpleLight,
                                    unfocusedBorderColor = Color(0x33FFFFFF)
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 12.dp)
                            )
                        }

                        OutlinedTextField(
                            value = email,
                            onValueChange = { email = it },
                            label = { Text("Email Address", color = Color(0x99FFFFFF)) },
                            textStyle = TextStyle(color = Color.White),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = BuildBlueLight,
                                unfocusedBorderColor = Color(0x33FFFFFF)
                            ),
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 12.dp)
                                .testTag("auth_email_input")
                        )

                        if (mode != "forgot") {
                            OutlinedTextField(
                                value = password,
                                onValueChange = { password = it },
                                label = { Text("Password", color = Color(0x99FFFFFF)) },
                                textStyle = TextStyle(color = Color.White),
                                visualTransformation = PasswordVisualTransformation(),
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = BuildBlueLight,
                                    unfocusedBorderColor = Color(0x33FFFFFF)
                                ),
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 8.dp)
                                    .testTag("auth_password_input")
                            )
                        }

                        if (mode == "login") {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 16.dp),
                                contentAlignment = Alignment.CenterEnd
                            ) {
                                Text(
                                    text = "Forgot Password?",
                                    color = BuildOrangeLight,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.clickable { mode = "forgot" }
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Submit Buttons
                        GradientButton(
                            text = when (mode) {
                                "login" -> "Access Account"
                                "signup" -> "Create Account"
                                else -> "Reset Password"
                            },
                            onClick = {
                                if (email.isEmpty()) {
                                    errorMessage = "Please enter your email."
                                    return@GradientButton
                                }
                                errorMessage = ""
                                if (mode == "login") {
                                    viewModel.login(email, name)
                                    navController.navigate("home") {
                                        popUpTo("login") { inclusive = true }
                                    }
                                } else if (mode == "signup") {
                                    if (name.isEmpty() || phone.isEmpty() || address.isEmpty()) {
                                        errorMessage = "Please fill all fields."
                                        return@GradientButton
                                    }
                                    viewModel.signUp(email, name, phone, address)
                                    navController.navigate("home") {
                                        popUpTo("login") { inclusive = true }
                                    }
                                } else {
                                    viewModel.sendPushNotification(
                                        "Password Reset Sent",
                                        "A secure password reset instructions link has been sent to $email.",
                                        "System"
                                    )
                                    errorMessage = "Reset link dispatched! Check your inbox."
                                    mode = "login"
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("submit_button")
                        )

                        // Google Sign-In Demo Row
                        if (mode != "forgot") {
                            Spacer(modifier = Modifier.height(16.dp))
                            Divider(color = Color(0x1EFFFFFF))
                            Spacer(modifier = Modifier.height(16.dp))

                            OutlinedButton(
                                onClick = {
                                    viewModel.login("g.user@gmail.com", "Google User")
                                    navController.navigate("home") {
                                        popUpTo("login") { inclusive = true }
                                    }
                                },
                                shape = RoundedCornerShape(16.dp),
                                border = BorderStroke(1.dp, Color(0x33FFFFFF)),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("google_signin_button")
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Cloud,
                                        contentDescription = "Google",
                                        tint = BuildBlueLight,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text("Sign In with Google", color = Color.White, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}


// ============================================================================
// 2. MAIN BOTTOM NAV CONTAINER & DASHBOARD HOME SCREEN
// ============================================================================

@Composable
fun AppLayout(
    viewModel: AppViewModel,
    navController: NavController,
    currentRoute: String,
    content: @Composable (PaddingValues) -> Unit
) {
    val unreadNotificationsCount by viewModel.notifications.collectAsState()
    val unreadCount = unreadNotificationsCount.count { !it.isRead }

    Scaffold(
        bottomBar = {
            val outlineColor = MaterialTheme.colorScheme.outlineVariant
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 0.dp,
                modifier = Modifier
                    .navigationBarsPadding()
                    .drawBehind {
                        drawLine(
                            color = outlineColor,
                            start = Offset(0f, 0f),
                            end = Offset(size.width, 0f),
                            strokeWidth = 1.dp.toPx()
                        )
                    }
            ) {
                NavigationBarItem(
                    selected = currentRoute == "home",
                    onClick = { if (currentRoute != "home") navController.navigate("home") },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Home", fontWeight = FontWeight.SemiBold, fontSize = 10.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = BuildBlue,
                        selectedTextColor = BuildBlue,
                        indicatorColor = BuildBlue.copy(alpha = 0.12f),
                        unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f),
                        unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f)
                    )
                )

                NavigationBarItem(
                    selected = currentRoute == "materials",
                    onClick = { if (currentRoute != "materials") navController.navigate("materials") },
                    icon = { Icon(Icons.Default.Widgets, contentDescription = "Materials") },
                    label = { Text("Materials", fontWeight = FontWeight.SemiBold, fontSize = 10.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = BuildPurple,
                        selectedTextColor = BuildPurple,
                        indicatorColor = BuildPurple.copy(alpha = 0.12f),
                        unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f),
                        unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f)
                    )
                )

                NavigationBarItem(
                    selected = currentRoute == "vehicles",
                    onClick = { if (currentRoute != "vehicles") navController.navigate("vehicles") },
                    icon = { Icon(Icons.Default.LocalShipping, contentDescription = "Fleet") },
                    label = { Text("Rentals", fontWeight = FontWeight.SemiBold, fontSize = 10.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = BuildOrange,
                        selectedTextColor = BuildOrange,
                        indicatorColor = BuildOrange.copy(alpha = 0.12f),
                        unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f),
                        unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f)
                    )
                )

                NavigationBarItem(
                    selected = currentRoute == "cart",
                    onClick = { if (currentRoute != "cart") navController.navigate("cart") },
                    icon = {
                        Box {
                            Icon(Icons.Default.ShoppingCart, contentDescription = "Cart")
                            val cartItemsCount by viewModel.cartItems.collectAsState()
                            if (cartItemsCount.isNotEmpty()) {
                                Box(
                                    modifier = Modifier
                                        .size(16.dp)
                                        .clip(CircleShape)
                                        .background(BuildOrange)
                                        .align(Alignment.TopEnd)
                                        .offset(x = 6.dp, y = (-6).dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = cartItemsCount.sumOf { it.quantity }.toString(),
                                        color = Color.White,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    },
                    label = { Text("Cart", fontWeight = FontWeight.SemiBold, fontSize = 10.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = BuildOrange,
                        selectedTextColor = BuildOrange,
                        indicatorColor = BuildOrange.copy(alpha = 0.12f),
                        unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f),
                        unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f)
                    )
                )

                NavigationBarItem(
                    selected = currentRoute == "profile",
                    onClick = { if (currentRoute != "profile") navController.navigate("profile") },
                    icon = {
                        Box {
                            Icon(Icons.Default.Person, contentDescription = "Profile")
                            if (unreadCount > 0) {
                                Box(
                                    modifier = Modifier
                                        .size(10.dp)
                                        .clip(CircleShape)
                                        .background(Color.Red)
                                        .align(Alignment.TopEnd)
                                )
                            }
                        }
                    },
                    label = { Text("Profile", fontWeight = FontWeight.SemiBold, fontSize = 10.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = BuildBlue,
                        selectedTextColor = BuildBlue,
                        indicatorColor = BuildBlue.copy(alpha = 0.12f),
                        unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f),
                        unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f)
                    )
                )
            }
        },
        content = content
    )
}

@Composable
fun HomeScreen(
    viewModel: AppViewModel,
    navController: NavController
) {
    var searchQuery by remember { mutableStateOf("") }
    val categories = listOf(
        "All" to Icons.Default.GridView,
        "Cement" to Icons.Default.Category,
        "Bricks" to Icons.Default.Architecture,
        "Sand" to Icons.Default.Terrain,
        "Rods" to Icons.Default.GridGoldenratio,
        "Paint" to Icons.Default.Brush,
        "Pipes" to Icons.Default.Water,
        "Plumbing" to Icons.Default.Handyman
    )

    BackgroundGradient {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(bottom = 80.dp),
            contentPadding = PaddingValues(16.dp)
        ) {
            // Header Row
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Hire Now",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                        Text(
                            text = "Welcome, ${viewModel.userName.value} \uD83D\uDC77",
                            fontSize = 14.sp,
                            color = Color(0xB3FFFFFF)
                        )
                    }

                    Row {
                        IconButton(
                            onClick = { navController.navigate("chat") },
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(Color(0x1AFFFFFF))
                                .testTag("support_chat_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.SupportAgent,
                                contentDescription = "Support AI Chat",
                                tint = BuildBlueLight
                            )
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        IconButton(
                            onClick = { navController.navigate("admin") },
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(Color(0x1AFFFFFF))
                                .testTag("admin_panel_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.AdminPanelSettings,
                                contentDescription = "Admin Dashboard",
                                tint = BuildOrangeLight
                            )
                        }
                    }
                }
            }

            // Interactive Search Bar
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = {
                        searchQuery = it
                        viewModel.setSearchQuery(it)
                    },
                    placeholder = { Text("Search materials or rental vehicles...", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)) },
                    textStyle = TextStyle(color = MaterialTheme.colorScheme.onSurface),
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = {
                                searchQuery = ""
                                viewModel.setSearchQuery("")
                            }) {
                                Icon(Icons.Default.Close, contentDescription = "Clear", tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                            }
                        }
                    },
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = BuildBlue,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 20.dp)
                        .shadow(4.dp, RoundedCornerShape(16.dp))
                        .testTag("home_search_bar")
                )
            }

            // Discount Banner Slider
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(130.dp)
                        .shadow(12.dp, RoundedCornerShape(24.dp))
                        .clip(RoundedCornerShape(24.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(BuildBlue, BuildPurple, BuildOrange)
                            )
                        )
                        .padding(20.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Column(modifier = Modifier.fillMaxWidth(0.7f)) {
                        Text(
                            text = "GRAND OPENING SPECIAL",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = BuildOrangeLight
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Get 15% OFF Materials!",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Use coupon BUILD15 at checkout page.",
                            fontSize = 12.sp,
                            color = Color(0xCCFFFFFF)
                        )
                    }
                    Box(
                        modifier = Modifier.align(Alignment.CenterEnd)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Engineering,
                            contentDescription = null,
                            tint = Color(0x1FFFFFFF),
                            modifier = Modifier
                                .size(90.dp)
                                .rotate(-15f)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }

            // Material Categories Display Section
            item {
                Text(
                    text = "Materials Categories",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.padding(bottom = 24.dp)
                ) {
                    items(categories) { (cat, icon) ->
                        val isSelected = viewModel.selectedCategory.collectAsState().value == cat
                        val activeColor = when (cat) {
                            "Cement" -> BuildBlue
                            "Bricks" -> BuildPurple
                            "Sand" -> BuildOrange
                            else -> BuildPurple
                        }

                        val isDark = isSystemInDarkTheme()
                        val cardBg = if (isSelected) {
                            activeColor.copy(alpha = 0.15f)
                        } else {
                            if (isDark) Color(0xFF1E293B) else Color.White
                        }
                        val borderStroke = if (isSelected) {
                            BorderStroke(2.dp, activeColor)
                        } else {
                            BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        }
                        val elementColor = if (isSelected) {
                            activeColor
                        } else {
                            MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        }

                        Card(
                            onClick = {
                                viewModel.setCategory(cat)
                                navController.navigate("materials")
                            },
                            colors = CardDefaults.cardColors(
                                containerColor = cardBg
                            ),
                            shape = RoundedCornerShape(16.dp),
                            border = borderStroke,
                            modifier = Modifier
                                .size(width = 110.dp, height = 90.dp)
                                .shadow(2.dp, RoundedCornerShape(16.dp))
                        ) {
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(icon, contentDescription = cat, tint = elementColor, modifier = Modifier.size(28.dp))
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(cat, fontSize = 12.sp, color = elementColor, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            // Highlighted Quick Promos Grid
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Featured Materials",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "View All",
                        color = BuildBlue,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable {
                            viewModel.setCategory("All")
                            navController.navigate("materials")
                        }
                    )
                }
            }

            // Quick display of top 3 products
            item {
                val allProductsList by viewModel.products.collectAsState()
                val featured = allProductsList.take(3)
                if (featured.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = BuildBlueLight)
                    }
                } else {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        featured.forEach { prod ->
                            Box(modifier = Modifier.weight(1f)) {
                                ProductMiniCard(product = prod) {
                                    navController.navigate("material_detail/${prod.id}")
                                }
                            }
                        }
                    }
                }
            }

            // Quick display of fleet rental link
            item {
                Spacer(modifier = Modifier.height(24.dp))
                PremiumCard(
                    onClick = { navController.navigate("vehicles") },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Hire Construction Fleet",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Excavators, cranes, dump trucks, and loaders ready with expert drivers.",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                            )
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Icon(
                            imageVector = Icons.Default.LocalShipping,
                            contentDescription = null,
                            tint = BuildOrange,
                            modifier = Modifier.size(40.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ProductMiniCard(
    product: ProductEntity,
    onClick: () -> Unit
) {
    PremiumCard(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        padding = 0.dp
    ) {
        Column {
            PremiumImage(
                imageUrl = product.imageUrl,
                name = product.name,
                category = product.category,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp)
                    .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
            )
            Column(modifier = Modifier.padding(10.dp)) {
                Text(
                    text = product.name,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "$${product.price}",
                    color = BuildOrange,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 13.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                RatingStars(rating = product.rating, iconSize = 10.dp)
            }
        }
    }
}


// ============================================================================
// 3. CONSTRUCTION MATERIALS SCREEN & FILTERS
// ============================================================================

@Composable
fun MaterialsScreen(
    viewModel: AppViewModel,
    navController: NavController
) {
    val allProducts by viewModel.products.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val activeCategory by viewModel.selectedCategory.collectAsState()
    val maxPrice by viewModel.maxPriceFilter.collectAsState()

    // Filter local products list reactively
    val filteredProducts = allProducts.filter { prod ->
        val matchesSearch = prod.name.contains(searchQuery, ignoreCase = true) || 
                            prod.category.contains(searchQuery, ignoreCase = true)
        val matchesCategory = activeCategory == "All" || prod.category.equals(activeCategory, ignoreCase = true)
        val matchesPrice = prod.price <= maxPrice
        matchesSearch && matchesCategory && matchesPrice
    }

    val categories = listOf("All", "Bricks", "Cement", "Sand", "Stone", "Rods (Steel Rebar)", "Paint", "Wood", "Screws", "Nails", "Pipes", "Tiles", "Electrical Materials", "Glass", "Roofing Materials", "Doors & Windows")

    BackgroundGradient {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(bottom = 80.dp)
        ) {
            // Screen Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Materials Store",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White
                )
                Icon(
                    imageVector = Icons.Default.Widgets,
                    contentDescription = null,
                    tint = BuildPurpleLight
                )
            }

            // Quick Category Tags Scroll
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                items(categories) { cat ->
                    val isSelected = activeCategory == cat
                    val isDark = isSystemInDarkTheme()
                    val tagBg = if (isSelected) {
                        BuildPurple
                    } else {
                        if (isDark) Color(0xFF1E293B) else Color.White
                    }
                    val tagBorder = if (isSelected) {
                        null
                    } else {
                        BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    }
                    val textColor = if (isSelected) {
                        Color.White
                    } else {
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                    }

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(tagBg)
                            .then(if (tagBorder != null) Modifier.border(tagBorder, RoundedCornerShape(12.dp)) else Modifier)
                            .clickable { viewModel.setCategory(cat) }
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = cat,
                            color = textColor,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }
                }
            }

            // Price Filter Slider Screen Area
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Max Price: $${String.format(Locale.US, "%.2f", maxPrice)}", color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f), fontSize = 12.sp, fontWeight = FontWeight.Medium)
                    Text("$500 max", color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f), fontSize = 12.sp, fontWeight = FontWeight.Medium)
                }
                Slider(
                    value = maxPrice.toFloat(),
                    onValueChange = { viewModel.setMaxPrice(it.toDouble()) },
                    valueRange = 1.0f..500.0f,
                    colors = SliderDefaults.colors(
                        thumbColor = BuildOrange,
                        activeTrackColor = BuildPurple,
                        inactiveTrackColor = MaterialTheme.colorScheme.outlineVariant
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Products Grid
            if (filteredProducts.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Default.SearchOff,
                            contentDescription = null,
                            tint = Color(0x40FFFFFF),
                            modifier = Modifier.size(64.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "No matching materials found",
                            color = Color(0x80FFFFFF),
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Try adjusting your category or search keywords.",
                            color = Color(0x40FFFFFF),
                            fontSize = 12.sp
                        )
                    }
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    items(filteredProducts) { product ->
                        ProductGridItem(product = product, viewModel = viewModel) {
                            navController.navigate("material_detail/${product.id}")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ProductGridItem(
    product: ProductEntity,
    viewModel: AppViewModel,
    onClick: () -> Unit
) {
    val favorites by viewModel.favorites.collectAsState()
    val isFav = favorites.any { it.itemId == product.id && !it.isVehicle }

    PremiumCard(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            PremiumImage(
                imageUrl = product.imageUrl,
                name = product.name,
                category = product.category,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp)
                    .clip(RoundedCornerShape(16.dp))
            )

            // Favorite Icon Floating Action
            IconButton(
                onClick = { viewModel.toggleFavorite(product.id, false) },
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(4.dp)
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(Color(0x66000000))
            ) {
                Icon(
                    imageVector = if (isFav) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = if (isFav) Color.Red else Color.White,
                    modifier = Modifier.size(16.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = product.name,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(2.dp))

        Text(
            text = product.category,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
            fontSize = 11.sp
        )

        Spacer(modifier = Modifier.height(4.dp))

        RatingStars(rating = product.rating, iconSize = 12.dp)

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "$${product.price}",
                color = BuildOrange,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 16.sp
            )

            // Direct Cart Addition Button
            IconButton(
                onClick = {
                    viewModel.addToCart(product.id, 1)
                    viewModel.sendPushNotification(
                        "Added to Cart",
                        "1x '${product.name}' was successfully added to your shopping cart.",
                        "System"
                    )
                },
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(BuildPurple)
                    .testTag("add_to_cart_btn_${product.id}")
            ) {
                Icon(
                    imageVector = Icons.Default.AddShoppingCart,
                    contentDescription = "Add to cart",
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}


// ============================================================================
// 4. MATERIAL PRODUCT DETAILS SCREEN
// ============================================================================

@Composable
fun MaterialDetailScreen(
    productId: Int,
    viewModel: AppViewModel,
    navController: NavController
) {
    val productsList by viewModel.products.collectAsState()
    val product = productsList.find { it.id == productId }

    val favorites by viewModel.favorites.collectAsState()
    val isFav = product?.let { p -> favorites.any { it.itemId == p.id && !it.isVehicle } } ?: false

    BackgroundGradient {
        if (product == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Product details unavailable.", color = Color.White)
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .padding(bottom = 16.dp)
            ) {
                // Top Custom Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                    Text("Product Details", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    IconButton(onClick = { viewModel.toggleFavorite(product.id, false) }) {
                        Icon(
                            imageVector = if (isFav) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = "Favorite",
                            tint = if (isFav) Color.Red else Color.White
                        )
                    }
                }

                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 16.dp)
                ) {
                    item {
                        // High Quality Image Hero
                        PremiumImage(
                            imageUrl = product.imageUrl,
                            name = product.name,
                            category = product.category,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(240.dp)
                                .clip(RoundedCornerShape(24.dp))
                                .border(1.dp, Color(0x22FFFFFF), RoundedCornerShape(24.dp))
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                    }

                    item {
                        // Title and Categories
                        Text(
                            text = product.name,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Category: ${product.category}",
                                color = BuildPurpleLight,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(if (product.stock > 0) Color(0x1F10B981) else Color(0x1FEF4444))
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = if (product.stock > 0) "In Stock (${product.stock})" else "Out of Stock",
                                    color = if (product.stock > 0) Color(0xFF10B981) else Color(0xFFEF4444),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                    }

                    item {
                        // Price and Rating Card
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .background(Color(0x16FFFFFF))
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text("Unit Price", color = Color(0x80FFFFFF), fontSize = 12.sp)
                                Text(
                                    text = "$${product.price}",
                                    color = BuildOrangeLight,
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Black
                                )
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                RatingStars(rating = product.rating, iconSize = 16.dp)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text("Customer rating: ${product.rating} / 5", color = Color(0xB3FFFFFF), fontSize = 12.sp)
                            }
                        }
                        Spacer(modifier = Modifier.height(20.dp))
                    }

                    item {
                        // Description section
                        Text("Description", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = product.description,
                            color = Color(0xCCFFFFFF),
                            fontSize = 14.sp,
                            lineHeight = 22.sp
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                    }

                    item {
                        // Static QA reviews section for premium touch
                        Text("Customer Reviews", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        ReviewItem(user = "John D. (Contractor)", rating = 5f, comment = "Delivered on-time. Heavy duty load performance. Exactly what we needed for the base concrete work.")
                        ReviewItem(user = "Sarah M. (Civil Engineer)", rating = 4f, comment = "Quality checks cleared. Standard structural rebar strength perfectly matched.")
                        Spacer(modifier = Modifier.height(100.dp))
                    }
                }

                // Action Purchase Buttons Bottom Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            viewModel.addToCart(product.id, 1)
                            viewModel.sendPushNotification(
                                "Shopping Cart Update",
                                "Added '${product.name}' to cart.",
                                "System"
                            )
                        },
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, BuildPurpleLight),
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .testTag("detail_add_to_cart")
                    ) {
                        Text("Add to Cart", color = Color.White, fontWeight = FontWeight.Bold)
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    GradientButton(
                        text = "Buy Now",
                        onClick = {
                            viewModel.addToCart(product.id, 1)
                            navController.navigate("cart")
                        },
                        modifier = Modifier
                            .weight(1.2f)
                            .testTag("detail_buy_now")
                    )
                }
            }
        }
    }
}

@Composable
fun ReviewItem(user: String, rating: Float, comment: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0x0AFFFFFF))
            .padding(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(user, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
            RatingStars(rating = rating, iconSize = 10.dp)
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(comment, color = Color(0x99FFFFFF), fontSize = 12.sp)
    }
}


// ============================================================================
// 5. VEHICLE RENTAL SCREEN & BOOKING ACTIONS
// ============================================================================

@Composable
fun VehiclesScreen(
    viewModel: AppViewModel,
    navController: NavController
) {
    val vehiclesList by viewModel.vehicles.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    
    val filteredVehicles = vehiclesList.filter {
        it.name.contains(searchQuery, ignoreCase = true) || it.category.contains(searchQuery, ignoreCase = true)
    }

    val categories = listOf("All", "Trucks", "Pickup Vans", "Excavators", "Bulldozers", "Cranes", "Concrete Mixers", "Dump Trucks", "Forklifts", "Road Rollers", "Loaders")
    var selectedCat by remember { mutableStateOf("All") }

    val categoryFiltered = filteredVehicles.filter {
        selectedCat == "All" || it.category.equals(selectedCat, ignoreCase = true)
    }

    BackgroundGradient {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(bottom = 80.dp)
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Construction Fleet",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White
                )
                Icon(
                    imageVector = Icons.Default.LocalShipping,
                    contentDescription = null,
                    tint = BuildOrangeLight
                )
            }

            // Category Filter tags
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                items(categories) { cat ->
                    val isSelected = selectedCat == cat
                    val isDark = isSystemInDarkTheme()
                    val tagBg = if (isSelected) {
                        BuildOrange
                    } else {
                        if (isDark) Color(0xFF1E293B) else Color.White
                    }
                    val tagBorder = if (isSelected) {
                        null
                    } else {
                        BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    }
                    val textColor = if (isSelected) {
                        Color.White
                    } else {
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                    }

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(tagBg)
                            .then(if (tagBorder != null) Modifier.border(tagBorder, RoundedCornerShape(12.dp)) else Modifier)
                            .clickable { selectedCat = cat }
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = cat,
                            color = textColor,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }
                }
            }

            // Vehicles list
            if (categoryFiltered.isEmpty()) {
                Box(modifier = Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                    Text("No construction fleet available in this category.", color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f))
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    items(categoryFiltered) { vehicle ->
                        VehicleItemCard(vehicle = vehicle, viewModel = viewModel) {
                            navController.navigate("booking/${vehicle.id}")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun VehicleItemCard(
    vehicle: VehicleEntity,
    viewModel: AppViewModel,
    onBookClick: () -> Unit
) {
    val favorites by viewModel.favorites.collectAsState()
    val isFav = favorites.any { it.itemId == vehicle.id && it.isVehicle }

    PremiumCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            // Image
            Box(
                modifier = Modifier
                    .size(110.dp)
                    .clip(RoundedCornerShape(16.dp))
            ) {
                PremiumImage(
                    imageUrl = vehicle.imageUrl,
                    name = vehicle.name,
                    category = vehicle.category,
                    modifier = Modifier.fillMaxSize()
                )

                Box(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .background(Color(0x99000000))
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = vehicle.category,
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Text info
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = vehicle.name,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(
                        onClick = { viewModel.toggleFavorite(vehicle.id, true) },
                        modifier = Modifier.size(24.dp)
                    ) {
                        Icon(
                            imageVector = if (isFav) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = "Favorite",
                            tint = if (isFav) Color.Red else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Scale, contentDescription = null, tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f), modifier = Modifier.size(12.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "Capacity: ${vehicle.capacity}", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f), fontSize = 12.sp)
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.AirlineSeatReclineExtra, contentDescription = null, tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f), modifier = Modifier.size(12.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (vehicle.isDriverAvailable) "Expert Driver Included" else "Self-Drive Only",
                        color = if (vehicle.isDriverAvailable) Color(0xFF10B981) else BuildOrange,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "$${vehicle.rentalPrice}/day",
                            color = BuildOrange,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 16.sp
                        )
                    }

                    Button(
                        onClick = onBookClick,
                        colors = ButtonDefaults.buttonColors(containerColor = BuildOrange),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
                        modifier = Modifier
                            .height(34.dp)
                            .testTag("book_now_btn_${vehicle.id}")
                    ) {
                        Text("Book Now", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            }
        }
    }
}


// ============================================================================
// 6. RENTAL SCHEDULING & BOOKING CONFIRMATION SCREEN
// ============================================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingScreen(
    vehicleId: Int,
    viewModel: AppViewModel,
    navController: NavController
) {
    val vehiclesList by viewModel.vehicles.collectAsState()
    val vehicle = vehiclesList.find { it.id == vehicleId }

    var durationDays by remember { mutableStateOf("3") }
    var pickupLocation by remember { mutableStateOf(viewModel.userAddress.value) }
    var deliveryLocation by remember { mutableStateOf(viewModel.userAddress.value) }
    var paymentMethod by remember { mutableStateOf("Credit/Debit Card") }
    var selectedDate by remember { mutableStateOf("July 15, 2026") }

    BackgroundGradient {
        if (vehicle == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Vehicle info missing.", color = Color.White)
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .padding(bottom = 16.dp)
            ) {
                // Top Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                    Text("Schedule Vehicle Booking", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Box(modifier = Modifier.size(48.dp))
                }

                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    item {
                        // Vehicle summary banner
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(20.dp))
                                .background(Color(0x11FFFFFF))
                                .padding(12.dp)
                        ) {
                            PremiumImage(
                                imageUrl = vehicle.imageUrl,
                                name = vehicle.name,
                                category = vehicle.category,
                                modifier = Modifier
                                    .size(80.dp)
                                    .clip(RoundedCornerShape(12.dp))
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(vehicle.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                Text(vehicle.capacity, color = Color(0x99FFFFFF), fontSize = 12.sp)
                                Text("$${vehicle.rentalPrice} / day", color = BuildOrangeLight, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            }
                        }
                    }

                    item {
                        PremiumCard(modifier = Modifier.fillMaxWidth()) {
                            Text("Rental Specifications", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Spacer(modifier = Modifier.height(12.dp))

                            // Date selector simulation
                            Text("Rental Commencement Date", color = Color(0x99FFFFFF), fontSize = 12.sp)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(0x0AFFFFFF))
                                    .clickable { /* Select Date Simulation */ }
                                    .padding(14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(selectedDate, color = Color.White, fontWeight = FontWeight.Bold)
                                Icon(Icons.Default.CalendarMonth, contentDescription = null, tint = BuildOrangeLight)
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            // Duration input
                            OutlinedTextField(
                                value = durationDays,
                                onValueChange = { durationDays = it },
                                label = { Text("Rental Duration (Days)", color = Color(0x99FFFFFF)) },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                textStyle = TextStyle(color = Color.White),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = BuildOrangeLight,
                                    unfocusedBorderColor = Color(0x22FFFFFF)
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("duration_days_input")
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            // Pickup
                            OutlinedTextField(
                                value = pickupLocation,
                                onValueChange = { pickupLocation = it },
                                label = { Text("Pickup Hub / Dispatch Depot", color = Color(0x99FFFFFF)) },
                                textStyle = TextStyle(color = Color.White),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = BuildOrangeLight,
                                    unfocusedBorderColor = Color(0x22FFFFFF)
                                ),
                                modifier = Modifier.fillMaxWidth()
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            // Delivery destination
                            OutlinedTextField(
                                value = deliveryLocation,
                                onValueChange = { deliveryLocation = it },
                                label = { Text("Site Delivery Destination Address", color = Color(0x99FFFFFF)) },
                                textStyle = TextStyle(color = Color.White),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = BuildOrangeLight,
                                    unfocusedBorderColor = Color(0x22FFFFFF)
                                ),
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    item {
                        PremiumCard(modifier = Modifier.fillMaxWidth()) {
                            Text("Payment Options", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Spacer(modifier = Modifier.height(12.dp))

                            val paymentMethods = listOf("Credit/Debit Card", "Mobile Banking", "Digital Wallet", "Cash on Delivery")
                            paymentMethods.forEach { method ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { paymentMethod = method }
                                        .padding(vertical = 8.dp)
                                ) {
                                    RadioButton(
                                        selected = paymentMethod == method,
                                        onClick = { paymentMethod = method },
                                        colors = RadioButtonDefaults.colors(selectedColor = BuildOrangeLight)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(method, color = Color.White, fontSize = 14.sp)
                                }
                            }
                        }
                    }

                    item {
                        // Cost calculation
                        val days = durationDays.toIntOrNull() ?: 1
                        val subtotal = days * vehicle.rentalPrice
                        val vat = subtotal * 0.05
                        val grandTotal = subtotal + vat

                        PremiumCard(modifier = Modifier.fillMaxWidth()) {
                            Text("Financial Summary", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Rental subtotal (${days} days)", color = Color(0x80FFFFFF), fontSize = 13.sp)
                                Text("$${String.format(Locale.US, "%.2f", subtotal)}", color = Color.White, fontSize = 13.sp)
                            }
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Service VAT tax (5%)", color = Color(0x80FFFFFF), fontSize = 13.sp)
                                Text("$${String.format(Locale.US, "%.2f", vat)}", color = Color.White, fontSize = 13.sp)
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Divider(color = Color(0x1AFFFFFF))
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Grand Total", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                Text("$${String.format(Locale.US, "%.2f", grandTotal)}", color = BuildOrangeLight, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            }
                        }
                    }
                }

                // Confirm Booking Action Trigger
                val days = durationDays.toIntOrNull() ?: 1
                val totalCost = (days * vehicle.rentalPrice) * 1.05

                GradientButton(
                    text = "Confirm Rental Booking",
                    onClick = {
                        viewModel.bookVehicle(
                            vehicleId = vehicle.id,
                            vehicleName = vehicle.name,
                            vehicleImage = vehicle.imageUrl,
                            rentalDate = selectedDate,
                            durationDays = days,
                            pickupLocation = pickupLocation,
                            deliveryLocation = deliveryLocation,
                            paymentMethod = paymentMethod,
                            totalCost = totalCost
                        )
                        navController.navigate("profile") {
                            popUpTo("home")
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .testTag("submit_booking_btn")
                )
            }
        }
    }
}


// ============================================================================
// 7. SHOPPING CART & PROMO COUPONS
// ============================================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    viewModel: AppViewModel,
    navController: NavController
) {
    val cartItemsList by viewModel.cartItems.collectAsState()
    val allProducts by viewModel.products.collectAsState()
    val appliedCoupon by viewModel.appliedCoupon.collectAsState()
    val discountPercent by viewModel.discountPercentage.collectAsState()

    var couponInput by remember { mutableStateOf("") }
    var paymentMethod by remember { mutableStateOf("Credit/Debit Card") }
    var deliveryLocation by remember { mutableStateOf(viewModel.userAddress.value) }

    BackgroundGradient {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(bottom = 80.dp)
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Shopping Cart",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White
                )
                Icon(
                    imageVector = Icons.Default.ShoppingCart,
                    contentDescription = null,
                    tint = BuildOrangeLight
                )
            }

            if (cartItemsList.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Default.RemoveShoppingCart,
                            contentDescription = null,
                            tint = Color(0x40FFFFFF),
                            modifier = Modifier.size(80.dp)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Your cart is completely empty", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Add premium construction materials to start building!", color = Color(0x80FFFFFF), fontSize = 13.sp)
                        Spacer(modifier = Modifier.height(20.dp))
                        GradientButton(text = "Explore Materials", onClick = { navController.navigate("materials") })
                    }
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    // Cart List Items
                    items(cartItemsList) { cartItem ->
                        val product = allProducts.find { it.id == cartItem.productId }
                        if (product != null) {
                            CartItemRow(product = product, quantity = cartItem.quantity, viewModel = viewModel)
                        }
                    }

                    // Coupon System Input Box
                    item {
                        PremiumCard(modifier = Modifier.fillMaxWidth()) {
                            Text("Coupon System", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                OutlinedTextField(
                                    value = couponInput,
                                    onValueChange = { couponInput = it },
                                    placeholder = { Text("Enter BUILD15", color = Color(0x66FFFFFF)) },
                                    textStyle = TextStyle(color = Color.White),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = BuildPurpleLight,
                                        unfocusedBorderColor = Color(0x22FFFFFF)
                                    ),
                                    singleLine = true,
                                    modifier = Modifier
                                        .weight(1.3f)
                                        .height(52.dp)
                                        .testTag("coupon_input")
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Button(
                                    onClick = {
                                        if (couponInput.isNotEmpty()) {
                                            val ok = viewModel.applyCoupon(couponInput)
                                            if (ok) {
                                                couponInput = ""
                                            } else {
                                                viewModel.sendPushNotification("Coupon Failure", "Invalid coupon code entered.", "Promo")
                                            }
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = BuildPurpleLight),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier
                                        .height(52.dp)
                                        .testTag("apply_coupon_btn")
                                ) {
                                    Text("Apply", fontWeight = FontWeight.Bold)
                                }
                            }

                            if (appliedCoupon.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("Active Coupon: $appliedCoupon ($discountPercent% Off)", color = Color(0xFF10B981), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                    Text(
                                        "Remove",
                                        color = Color.Red,
                                        fontSize = 12.sp,
                                        modifier = Modifier
                                            .clickable { viewModel.removeCoupon() }
                                            .padding(4.dp)
                                    )
                                }
                            }
                        }
                    }

                    // Delivery details
                    item {
                        PremiumCard(modifier = Modifier.fillMaxWidth()) {
                            Text("Delivery Destination", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Spacer(modifier = Modifier.height(8.dp))
                            OutlinedTextField(
                                value = deliveryLocation,
                                onValueChange = { deliveryLocation = it },
                                textStyle = TextStyle(color = Color.White),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = BuildBlueLight,
                                    unfocusedBorderColor = Color(0x22FFFFFF)
                                ),
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    // Payment details checkout options
                    item {
                        PremiumCard(modifier = Modifier.fillMaxWidth()) {
                            Text("Payment Gateway", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Spacer(modifier = Modifier.height(8.dp))
                            val payments = listOf("Credit/Debit Card", "Mobile Banking", "Cash on Delivery")
                            payments.forEach { pay ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { paymentMethod = pay }
                                        .padding(vertical = 4.dp)
                                ) {
                                    RadioButton(
                                        selected = paymentMethod == pay,
                                        onClick = { paymentMethod = pay },
                                        colors = RadioButtonDefaults.colors(selectedColor = BuildBlueLight)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(pay, color = Color.White, fontSize = 13.sp)
                                }
                            }
                        }
                    }

                    // Billing summary calculations
                    item {
                        val subtotal = cartItemsList.sumOf { item ->
                            val prod = allProducts.find { it.id == item.productId }
                            (prod?.price ?: 0.0) * item.quantity
                        }
                        val discountValue = subtotal * (discountPercent / 100.0)
                        val deliveryFee = 15.00
                        val grandTotal = subtotal - discountValue + deliveryFee

                        PremiumCard(modifier = Modifier.fillMaxWidth()) {
                            Text("Financial Summary", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Items subtotal", color = Color(0x80FFFFFF), fontSize = 13.sp)
                                Text("$${String.format(Locale.US, "%.2f", subtotal)}", color = Color.White, fontSize = 13.sp)
                            }
                            if (discountPercent > 0) {
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text("Campaign discount ($discountPercent%)", color = Color(0xFF10B981), fontSize = 13.sp)
                                    Text("-$${String.format(Locale.US, "%.2f", discountValue)}", color = Color(0xFF10B981), fontSize = 13.sp)
                                }
                            }
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Delivery logistics fee", color = Color(0x80FFFFFF), fontSize = 13.sp)
                                Text("$${String.format(Locale.US, "%.2f", deliveryFee)}", color = Color.White, fontSize = 13.sp)
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Divider(color = Color(0x16FFFFFF))
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Grand Total", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                Text("$${String.format(Locale.US, "%.2f", grandTotal)}", color = BuildOrangeLight, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            }
                        }
                    }

                    // Direct checkout button
                    item {
                        val subtotal = cartItemsList.sumOf { item ->
                            val prod = allProducts.find { it.id == item.productId }
                            (prod?.price ?: 0.0) * item.quantity
                        }
                        val discountValue = subtotal * (discountPercent / 100.0)
                        val grandTotal = subtotal - discountValue + 15.00
                        val itemsSummaryText = cartItemsList.joinToString { item ->
                            val prod = allProducts.find { it.id == item.productId }
                            "${item.quantity}x ${prod?.name ?: "Material"}"
                        }

                        GradientButton(
                            text = "Checkout Order ($${String.format(Locale.US, "%.2f", grandTotal)})",
                            onClick = {
                                viewModel.checkoutCart(paymentMethod, deliveryLocation, grandTotal, itemsSummaryText)
                                navController.navigate("profile") {
                                    popUpTo("home")
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("checkout_order_btn")
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CartItemRow(
    product: ProductEntity,
    quantity: Int,
    viewModel: AppViewModel
) {
    PremiumCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            PremiumImage(
                imageUrl = product.imageUrl,
                name = product.name,
                category = product.category,
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(10.dp))
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(product.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text("$${product.price} / unit", color = BuildOrangeLight, fontSize = 12.sp)
            }
            Spacer(modifier = Modifier.width(8.dp))

            // Quantity increments
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0x16FFFFFF))
            ) {
                IconButton(
                    onClick = { viewModel.updateCartQuantity(product.id, quantity - 1) },
                    modifier = Modifier.size(30.dp)
                ) {
                    Icon(Icons.Default.Remove, contentDescription = "Decrement", tint = Color.White, modifier = Modifier.size(14.dp))
                }
                Text(quantity.toString(), color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 4.dp))
                IconButton(
                    onClick = { viewModel.updateCartQuantity(product.id, quantity + 1) },
                    modifier = Modifier.size(30.dp)
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Increment", tint = Color.White, modifier = Modifier.size(14.dp))
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            IconButton(
                onClick = { viewModel.removeFromCart(product.id) },
                modifier = Modifier.size(30.dp)
            ) {
                Icon(Icons.Default.Delete, contentDescription = "Remove", tint = Color.Red, modifier = Modifier.size(16.dp))
            }
        }
    }
}


// ============================================================================
// 8. USER PROFILE SCREEN, ORDERS & BOOKING HISTORY
// ============================================================================

@Composable
fun ProfileScreen(
    viewModel: AppViewModel,
    navController: NavController
) {
    val ordersHistory by viewModel.orders.collectAsState()
    val bookingsHistory by viewModel.bookings.collectAsState()
    val notificationsList by viewModel.notifications.collectAsState()

    var activeProfileTab by remember { mutableStateOf("orders") } // "orders", "bookings", "notifications"

    // Mark notifications read as soon as user opens notifications sub-tab
    LaunchedEffect(activeProfileTab) {
        if (activeProfileTab == "notifications") {
            viewModel.markNotificationsAsRead()
        }
    }

    BackgroundGradient {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(bottom = 80.dp)
        ) {
            // Profile Card Header Section
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .shadow(4.dp, CircleShape)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(BuildBlueLight, BuildOrangeLight)
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = viewModel.userName.value.take(2).uppercase(),
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(viewModel.userName.value, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Text(viewModel.userEmail.value, color = Color(0x99FFFFFF), fontSize = 13.sp)
                    Text(viewModel.userPhone.value, color = Color(0x80FFFFFF), fontSize = 12.sp)
                }

                IconButton(
                    onClick = {
                        viewModel.logout()
                        navController.navigate("login") {
                            popUpTo(0)
                        }
                    },
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color(0x1AFFFFFF))
                ) {
                    Icon(Icons.Default.Logout, contentDescription = "Logout", tint = Color.Red)
                }
            }

            // Quick profile edit inputs or addresses
            PremiumCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Home, contentDescription = null, tint = BuildOrangeLight, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Saved Delivery Address", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(viewModel.userAddress.value, color = Color(0xB3FFFFFF), fontSize = 12.sp)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    IconButton(
                        onClick = {
                            viewModel.sendPushNotification("Address Updated", "Delivery updates route saved.", "System")
                        }
                    ) {
                        Icon(Icons.Default.EditLocation, contentDescription = "Edit location", tint = BuildBlueLight)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Tabs for History
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0x16FFFFFF))
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .background(if (activeProfileTab == "orders") BuildBlueLight else Color.Transparent)
                        .clickable { activeProfileTab = "orders" }
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Orders", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .background(if (activeProfileTab == "bookings") BuildOrangeLight else Color.Transparent)
                        .clickable { activeProfileTab = "bookings" }
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Bookings", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .background(if (activeProfileTab == "notifications") BuildPurpleLight else Color.Transparent)
                        .clickable { activeProfileTab = "notifications" }
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Alerts", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Dynamic History Lists
            Box(modifier = Modifier.weight(1f)) {
                when (activeProfileTab) {
                    "orders" -> {
                        if (ordersHistory.isEmpty()) {
                            EmptyStatePlaceholder("No order checkouts placed yet.")
                        } else {
                            LazyColumn(
                                contentPadding = PaddingValues(16.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                items(ordersHistory) { order ->
                                    OrderHistoryItemCard(order = order) {
                                        navController.navigate("order_tracking/${order.id}")
                                    }
                                }
                            }
                        }
                    }
                    "bookings" -> {
                        if (bookingsHistory.isEmpty()) {
                            EmptyStatePlaceholder("No vehicles hired yet.")
                        } else {
                            LazyColumn(
                                contentPadding = PaddingValues(16.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                items(bookingsHistory) { booking ->
                                    BookingHistoryItemCard(booking = booking)
                                }
                            }
                        }
                    }
                    "notifications" -> {
                        if (notificationsList.isEmpty()) {
                            EmptyStatePlaceholder("No notification updates yet.")
                        } else {
                            LazyColumn(
                                contentPadding = PaddingValues(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                items(notificationsList) { notify ->
                                    NotificationItemCard(notification = notify)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun EmptyStatePlaceholder(msg: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Default.Inbox, contentDescription = null, tint = Color(0x22FFFFFF), modifier = Modifier.size(56.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(msg, color = Color(0x80FFFFFF), fontSize = 14.sp)
        }
    }
}

@Composable
fun OrderHistoryItemCard(order: OrderEntity, onTrackClick: () -> Unit) {
    PremiumCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("Order ID: #B00${order.id}", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text("Placed: ${order.date}", color = Color(0x80FFFFFF), fontSize = 11.sp)
            }
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(
                        when (order.status) {
                            "Delivered" -> Color(0x1F10B981)
                            "Out for Delivery", "Shipped" -> Color(0x1F3B82F6)
                            else -> Color(0x1FD97706)
                        }
                    )
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = order.status,
                    color = when (order.status) {
                        "Delivered" -> Color(0xFF10B981)
                        "Out for Delivery", "Shipped" -> Color(0xFF3B82F6)
                        else -> Color(0xFFF59E0B)
                    },
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text(order.itemsSummary, color = Color(0xCCFFFFFF), fontSize = 13.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
        Spacer(modifier = Modifier.height(4.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Total: $${String.format(Locale.US, "%.2f", order.totalCost)}", color = BuildOrangeLight, fontWeight = FontWeight.Black, fontSize = 15.sp)
            
            TextButton(
                onClick = onTrackClick,
                colors = ButtonDefaults.textButtonColors(contentColor = BuildBlueLight)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.MyLocation, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Live Track", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun BookingHistoryItemCard(booking: BookingEntity) {
    PremiumCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            PremiumImage(
                imageUrl = booking.vehicleImage,
                name = booking.vehicleName,
                category = "Vehicle",
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(10.dp))
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(booking.vehicleName, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (booking.status == "Confirmed") Color(0x1F10B981) else Color(0x1FD97706))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(booking.status, color = if (booking.status == "Confirmed") Color(0xFF10B981) else Color(0xFFF59E0B), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(modifier = Modifier.height(2.dp))
                Text("Dates: ${booking.rentalDate} (${booking.durationDays} days)", color = Color(0x80FFFFFF), fontSize = 12.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Text("Booking Cost: $${String.format(Locale.US, "%.2f", booking.totalCost)}", color = BuildOrangeLight, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            }
        }
    }
}

@Composable
fun NotificationItemCard(notification: NotificationEntity) {
    val gradientColor = when (notification.type) {
        "Order" -> BuildBlueLight
        "Booking" -> BuildOrangeLight
        "Promo" -> BuildPurpleLight
        else -> Color(0xFF10B981)
    }

    PremiumCard(modifier = Modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.Top) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(gradientColor.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = when (notification.type) {
                        "Order" -> Icons.Default.ShoppingCart
                        "Booking" -> Icons.Default.LocalShipping
                        "Promo" -> Icons.Default.Discount
                        else -> Icons.Default.Notifications
                    },
                    contentDescription = null,
                    tint = gradientColor,
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(notification.title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(2.dp))
                Text(notification.message, color = Color(0xB3FFFFFF), fontSize = 12.sp, lineHeight = 18.sp)
            }
        }
    }
}


// ============================================================================
// 9. LIVE ORDER TRACKING SCREEN & MAP SIMULATION
// ============================================================================

@Composable
fun OrderTrackingScreen(
    orderId: Int,
    viewModel: AppViewModel,
    navController: NavController
) {
    val ordersList by viewModel.orders.collectAsState()
    val order = ordersList.find { it.id == orderId }

    // Simulating progress based on order status
    val progress = when (order?.status) {
        "Processing" -> 0.25f
        "Shipped" -> 0.50f
        "Out for Delivery" -> 0.75f
        "Delivered" -> 1.0f
        else -> 0.15f
    }

    BackgroundGradient {
        if (order == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Order not found.", color = Color.White)
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .padding(16.dp)
            ) {
                // Top header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Live Order Logistics", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Tracker Status Summary Card
                PremiumCard(modifier = Modifier.fillMaxWidth()) {
                    Text("Logistics Route Order #B00${order.id}", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Destination: ${order.deliveryLocation}", color = Color(0xB3FFFFFF), fontSize = 13.sp)
                    Spacer(modifier = Modifier.height(12.dp))

                    DynamicProgressBar(progress = progress)

                    Spacer(modifier = Modifier.height(16.dp))

                    // Trackpoints steps
                    TrackingCheckpointRow(title = "Material Dispatched & Approved", desc = "Cement and bricks cleared loading check.", active = progress >= 0.25f)
                    TrackingCheckpointRow(title = "Transit in Route Depot", desc = "Heavy logistics flatbed cargo truck in transit.", active = progress >= 0.50f)
                    TrackingCheckpointRow(title = "Out for Local Delivery", desc = "Approaching site location gate coordinates.", active = progress >= 0.75f)
                    TrackingCheckpointRow(title = "Delivered & Signed", desc = "Offloaded successfully at site.", active = progress >= 1.0f)
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Interactive Procedural Logistics Map Canvas
                Text("Logistics Map Grid", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp, modifier = Modifier.padding(bottom = 8.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .clip(RoundedCornerShape(24.dp))
                        .background(Color(0xFF0F172A))
                        .border(1.dp, Color(0x33FFFFFF), RoundedCornerShape(24.dp))
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        // Drawing map grid paths
                        val stroke = Stroke(width = 3.dp.toPx())
                        
                        // Main route path
                        val points = listOf(
                            Offset(50f, 150f),
                            Offset(150f, 300f),
                            Offset(400f, 250f),
                            Offset(500f, 450f),
                            Offset(size.width - 100f, size.height / 2f)
                        )

                        for (i in 0 until points.size - 1) {
                            drawLine(
                                color = Color(0x22FFFFFF),
                                start = points[i],
                                end = points[i+1],
                                strokeWidth = 5.dp.toPx()
                            )
                        }

                        // Active route path
                        val activeLength = (points.size - 1).toFloat() * progress
                        val activeInt = activeLength.toInt()
                        val activeRem = activeLength - activeInt.toFloat()

                        for (i in 0 until activeInt) {
                            drawLine(
                                color = BuildOrangeLight,
                                start = points[i],
                                end = points[i+1],
                                strokeWidth = 5.dp.toPx()
                            )
                        }

                        if (activeInt < points.size - 1) {
                            val startP = points[activeInt]
                            val endP = points[activeInt + 1]
                            val midP = Offset(
                                startP.x + (endP.x - startP.x) * activeRem,
                                startP.y + (endP.y - startP.y) * activeRem
                            )
                            drawLine(
                                color = BuildOrangeLight,
                                start = startP,
                                end = midP,
                                strokeWidth = 5.dp.toPx()
                            )

                            // Current delivery tracker dot
                            drawCircle(
                                color = BuildOrangeLight,
                                radius = 8.dp.toPx(),
                                center = midP
                            )
                        } else {
                            // Delivered tracker dot
                            drawCircle(
                                color = Color(0xFF10B981),
                                radius = 8.dp.toPx(),
                                center = points.last()
                            )
                        }

                        // Drawing hub / destination pins
                        drawCircle(color = BuildBlueLight, radius = 6.dp.toPx(), center = points.first())
                        drawCircle(color = Color.Red, radius = 6.dp.toPx(), center = points.last())
                    }

                    // Floating labels
                    Box(modifier = Modifier.padding(16.dp).align(Alignment.TopStart)) {
                        Text("Silo Depot Hub", color = BuildBlueLight, fontSize = 11.sp, fontWeight = FontWeight.Bold, modifier = Modifier.background(Color.Black.copy(0.6f)).padding(4.dp))
                    }
                    Box(modifier = Modifier.padding(16.dp).align(Alignment.BottomEnd)) {
                        Text("Your Construction Site", color = Color.Red, fontSize = 11.sp, fontWeight = FontWeight.Bold, modifier = Modifier.background(Color.Black.copy(0.6f)).padding(4.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun TrackingCheckpointRow(title: String, desc: String, active: Boolean) {
    Row(
        verticalAlignment = Alignment.Top,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Icon(
            imageVector = if (active) Icons.Default.CheckCircle else Icons.Default.Circle,
            contentDescription = null,
            tint = if (active) Color(0xFF10B981) else Color(0x33FFFFFF),
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(10.dp))
        Column {
            Text(title, color = if (active) Color.White else Color(0x66FFFFFF), fontWeight = FontWeight.Bold, fontSize = 13.sp)
            Text(desc, color = if (active) Color(0xB3FFFFFF) else Color(0x33FFFFFF), fontSize = 11.sp)
        }
    }
}


// ============================================================================
// 10. ADMIN DASHBOARD & ANALYTICS
// ============================================================================

@Composable
fun AdminScreen(
    viewModel: AppViewModel,
    navController: NavController
) {
    val allProducts by viewModel.products.collectAsState()
    val allVehicles by viewModel.vehicles.collectAsState()
    val orders by viewModel.orders.collectAsState()
    val bookings by viewModel.bookings.collectAsState()

    var activeAdminTab by remember { mutableStateOf("analytics") } // "analytics", "materials", "vehicles", "orders"

    // Dialog state for addition
    var showAddProductDialog by remember { mutableStateOf(false) }
    var showAddVehicleDialog by remember { mutableStateOf(false) }

    BackgroundGradient {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(bottom = 16.dp)
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Admin Central Controls", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 22.sp)
                }
                Icon(Icons.Default.AdminPanelSettings, contentDescription = null, tint = BuildOrangeLight)
            }

            // Tabs row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0x16FFFFFF))
            ) {
                listOf(
                    "analytics" to "Stats",
                    "materials" to "Items",
                    "vehicles" to "Fleet",
                    "orders" to "Orders"
                ).forEach { (tab, label) ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .background(if (activeAdminTab == tab) BuildOrange else Color.Transparent)
                            .clickable { activeAdminTab = tab }
                            .padding(vertical = 12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(label, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Tab contents
            Box(modifier = Modifier.weight(1f)) {
                when (activeAdminTab) {
                    "analytics" -> {
                        val totalSales = orders.sumOf { it.totalCost } + bookings.sumOf { it.totalCost }
                        AdminAnalyticsView(totalSales, orders.size, bookings.size, allProducts.size + allVehicles.size)
                    }
                    "materials" -> {
                        AdminProductsList(allProducts, viewModel) { showAddProductDialog = true }
                    }
                    "vehicles" -> {
                        AdminVehiclesList(allVehicles, viewModel) { showAddVehicleDialog = true }
                    }
                    "orders" -> {
                        AdminOrdersBookingsList(orders, bookings, viewModel)
                    }
                }
            }
        }

        // Dialog components for Admin Addition
        if (showAddProductDialog) {
            AdminAddProductDialog(viewModel = viewModel) { showAddProductDialog = false }
        }
        if (showAddVehicleDialog) {
            AdminAddVehicleDialog(viewModel = viewModel) { showAddVehicleDialog = false }
        }
    }
}

@Composable
fun AdminAnalyticsView(sales: Double, ordersCount: Int, bookingsCount: Int, totalItems: Int) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            PremiumCard(modifier = Modifier.fillMaxWidth()) {
                Text("Revenue Analytics Summary", color = Color(0x80FFFFFF), fontSize = 13.sp)
                Text("$${String.format(Locale.US, "%.2f", sales)}", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Black)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Combines checking-out materials orders and heavy fleet rental scheduling.", color = Color(0x66FFFFFF), fontSize = 11.sp)
            }
        }

        item {
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    PremiumCard(modifier = Modifier.fillMaxWidth()) {
                        Icon(Icons.Default.ShoppingCart, contentDescription = null, tint = BuildBlueLight)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("Active Orders", color = Color(0x80FFFFFF), fontSize = 12.sp)
                        Text(ordersCount.toString(), color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    }
                }
                Box(modifier = Modifier.weight(1f)) {
                    PremiumCard(modifier = Modifier.fillMaxWidth()) {
                        Icon(Icons.Default.LocalShipping, contentDescription = null, tint = BuildOrangeLight)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("Fleet Bookings", color = Color(0x80FFFFFF), fontSize = 12.sp)
                        Text(bookingsCount.toString(), color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        item {
            PremiumCard(modifier = Modifier.fillMaxWidth()) {
                Text("Operational Performance KPIs", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(modifier = Modifier.height(12.dp))
                AdminKPIItem(title = "Materials Inventory Count", value = totalItems.toString(), ratio = 0.85f, color = BuildPurpleLight)
                AdminKPIItem(title = "Fleet Availability Rate", value = "92%", ratio = 0.92f, color = BuildOrangeLight)
                AdminKPIItem(title = "On-Time Dispatch Rate", value = "98%", ratio = 0.98f, color = Color(0xFF10B981))
            }
        }
    }
}

@Composable
fun AdminKPIItem(title: String, value: String, ratio: Float, color: Color) {
    Column(modifier = Modifier.padding(vertical = 6.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(title, color = Color(0xB3FFFFFF), fontSize = 12.sp)
            Text(value, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
        }
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(CircleShape)
                .background(Color(0x16FFFFFF))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(ratio)
                    .clip(CircleShape)
                    .background(color)
            )
        }
    }
}

@Composable
fun AdminProductsList(products: List<ProductEntity>, viewModel: AppViewModel, onAddClick: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Catalog Items (${products.size})", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Button(
                onClick = onAddClick,
                colors = ButtonDefaults.buttonColors(containerColor = BuildPurpleLight),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Add Item", fontSize = 12.sp)
            }
        }

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(products) { prod ->
                PremiumCard(modifier = Modifier.fillMaxWidth()) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        PremiumImage(
                            imageUrl = prod.imageUrl,
                            name = prod.name,
                            category = prod.category,
                            modifier = Modifier
                                .size(50.dp)
                                .clip(RoundedCornerShape(8.dp))
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(prod.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text("Category: ${prod.category} | Stock: ${prod.stock}", color = Color(0x80FFFFFF), fontSize = 11.sp)
                            Text("$${prod.price}", color = BuildOrangeLight, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                        IconButton(onClick = { viewModel.adminDeleteProduct(prod.id) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AdminVehiclesList(vehicles: List<VehicleEntity>, viewModel: AppViewModel, onAddClick: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Active Rental Fleet (${vehicles.size})", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Button(
                onClick = onAddClick,
                colors = ButtonDefaults.buttonColors(containerColor = BuildOrangeLight),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Add Vehicle", fontSize = 12.sp)
            }
        }

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(vehicles) { veh ->
                PremiumCard(modifier = Modifier.fillMaxWidth()) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        PremiumImage(
                            imageUrl = veh.imageUrl,
                            name = veh.name,
                            category = veh.category,
                            modifier = Modifier
                                .size(50.dp)
                                .clip(RoundedCornerShape(8.dp))
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(veh.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text("Category: ${veh.category} | Rate: $${veh.rentalPrice}/day", color = Color(0x80FFFFFF), fontSize = 11.sp)
                            Text("Driver: ${if (veh.isDriverAvailable) "Included" else "Self-drive"}", color = BuildOrangeLight, fontSize = 11.sp)
                        }
                        IconButton(onClick = { viewModel.adminDeleteVehicle(veh.id) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AdminOrdersBookingsList(orders: List<OrderEntity>, bookings: List<BookingEntity>, viewModel: AppViewModel) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Text("Customer Logistics Orders (${orders.size})", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
        }
        
        items(orders) { order ->
            PremiumCard(modifier = Modifier.fillMaxWidth()) {
                Text("Order #B00${order.id} | ${order.date}", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                Text(order.itemsSummary, color = Color(0xB3FFFFFF), fontSize = 12.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Total: $${String.format(Locale.US, "%.2f", order.totalCost)}", color = BuildOrangeLight, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    
                    Row {
                        Button(
                            onClick = { viewModel.adminUpdateOrderStatus(order.id, "Shipped") },
                            colors = ButtonDefaults.buttonColors(containerColor = BuildBlueLight),
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                            modifier = Modifier.height(28.dp)
                        ) {
                            Text("Ship", fontSize = 10.sp)
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                        Button(
                            onClick = { viewModel.adminUpdateOrderStatus(order.id, "Delivered") },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF10B981)),
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                            modifier = Modifier.height(28.dp)
                        ) {
                            Text("Deliver", fontSize = 10.sp)
                        }
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(12.dp))
            Text("Vehicle Fleet Rentals (${bookings.size})", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
        }

        items(bookings) { booking ->
            PremiumCard(modifier = Modifier.fillMaxWidth()) {
                Text("${booking.vehicleName} | Start: ${booking.rentalDate}", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                Text("Days: ${booking.durationDays} | Site: ${booking.deliveryLocation}", color = Color(0xB3FFFFFF), fontSize = 12.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Price: $${String.format(Locale.US, "%.2f", booking.totalCost)}", color = BuildOrangeLight, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    
                    Button(
                        onClick = { viewModel.adminUpdateBookingStatus(booking.id, "Completed") },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF10B981)),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                        modifier = Modifier.height(28.dp)
                    ) {
                        Text("Complete", fontSize = 10.sp)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminAddProductDialog(viewModel: AppViewModel, onDismiss: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Bricks") }
    var price by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    var stock by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Catalog Material", color = Color.White) },
        containerColor = DarkSurface,
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Product Name") },
                    textStyle = TextStyle(color = Color.White),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = category,
                    onValueChange = { category = it },
                    label = { Text("Category") },
                    textStyle = TextStyle(color = Color.White),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = price,
                    onValueChange = { price = it },
                    label = { Text("Unit Price ($)") },
                    textStyle = TextStyle(color = Color.White),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = desc,
                    onValueChange = { desc = it },
                    label = { Text("Description") },
                    textStyle = TextStyle(color = Color.White),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = stock,
                    onValueChange = { stock = it },
                    label = { Text("Initial Stock") },
                    textStyle = TextStyle(color = Color.White),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val p = price.toDoubleOrNull() ?: 1.0
                    val s = stock.toIntOrNull() ?: 100
                    viewModel.adminAddProduct(name, category, p, desc, s, 4.5f, "")
                    onDismiss()
                },
                colors = ButtonDefaults.buttonColors(containerColor = BuildPurpleLight)
            ) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss, colors = ButtonDefaults.textButtonColors(contentColor = Color.White)) {
                Text("Cancel")
            }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminAddVehicleDialog(viewModel: AppViewModel, onDismiss: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Excavators") }
    var price by remember { mutableStateOf("") }
    var capacity by remember { mutableStateOf("") }
    var driverAvailable by remember { mutableStateOf(true) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Fleet Vehicle", color = Color.White) },
        containerColor = DarkSurface,
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Vehicle Name") },
                    textStyle = TextStyle(color = Color.White),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = category,
                    onValueChange = { category = it },
                    label = { Text("Category") },
                    textStyle = TextStyle(color = Color.White),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = price,
                    onValueChange = { price = it },
                    label = { Text("Rental Price ($/day)") },
                    textStyle = TextStyle(color = Color.White),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = capacity,
                    onValueChange = { capacity = it },
                    label = { Text("Load Capacity (e.g. 15 Tons)") },
                    textStyle = TextStyle(color = Color.White),
                    modifier = Modifier.fillMaxWidth()
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Checkbox(
                        checked = driverAvailable,
                        onCheckedChange = { driverAvailable = it },
                        colors = CheckboxDefaults.colors(checkedColor = BuildOrangeLight)
                    )
                    Text("Professional Driver Included", color = Color.White, fontSize = 13.sp)
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val p = price.toDoubleOrNull() ?: 100.0
                    viewModel.adminAddVehicle(name, category, p, capacity, driverAvailable, true, "")
                    onDismiss()
                },
                colors = ButtonDefaults.buttonColors(containerColor = BuildOrangeLight)
            ) {
                Text("Save", color = Color.Black)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss, colors = ButtonDefaults.textButtonColors(contentColor = Color.White)) {
                Text("Cancel")
            }
        }
    )
}


// ============================================================================
// 11. GEMINI CLIENT AI CUSTOMER SUPPORT CHAT SCREEN
// ============================================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupportChatScreen(
    viewModel: AppViewModel,
    navController: NavController
) {
    val chatHistory by viewModel.chatMessages.collectAsState()
    val isChatLoading by viewModel.isChatLoading.collectAsState()
    var textInput by remember { mutableStateOf("") }

    BackgroundGradient {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(bottom = 16.dp)
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Column {
                        Text("Buildy AI Support", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text("Online Helper Assistant", color = Color(0xFF10B981), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }

                IconButton(onClick = { viewModel.clearChatHistory() }) {
                    Icon(Icons.Default.DeleteSweep, contentDescription = "Clear Chat", tint = Color(0xB3FFFFFF))
                }
            }

            // Chat Logs Scroll
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item {
                    // Welcome Tip from Buildy
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(20.dp))
                            .background(Color(0x11FFFFFF))
                            .padding(16.dp)
                    ) {
                        Row(verticalAlignment = Alignment.Top) {
                            Icon(Icons.Default.SupportAgent, contentDescription = null, tint = BuildPurpleLight, modifier = Modifier.size(24.dp))
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text("Ask Buildy anything!", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                Text("Get tips on buying high-strength cement, calculating bricks, selecting structural rods, booking excavators, or checking active delivery order states.", color = Color(0xB3FFFFFF), fontSize = 12.sp, lineHeight = 18.sp)
                            }
                        }
                    }
                }

                items(chatHistory) { msg ->
                    ChatBubble(message = msg)
                }

                if (isChatLoading) {
                    item {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .padding(8.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0x16FFFFFF))
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp, color = BuildPurpleLight)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Buildy is thinking...", color = Color(0x99FFFFFF), fontSize = 12.sp)
                        }
                    }
                }
            }

            // Interactive message typing area
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = textInput,
                    onValueChange = { textInput = it },
                    placeholder = { Text("Type support query...", color = Color(0x66FFFFFF)) },
                    textStyle = TextStyle(color = Color.White),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = BuildPurpleLight,
                        unfocusedBorderColor = Color(0x22FFFFFF),
                        focusedContainerColor = Color(0x0AFFFFFF),
                        unfocusedContainerColor = Color(0x0AFFFFFF)
                    ),
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("support_input_field")
                )

                Spacer(modifier = Modifier.width(8.dp))

                IconButton(
                    onClick = {
                        if (textInput.isNotEmpty()) {
                            viewModel.sendSupportMessage(textInput)
                            textInput = ""
                        }
                    },
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(BuildBlueLight, BuildPurpleLight)
                            )
                        )
                        .testTag("support_send_btn")
                ) {
                    Icon(Icons.Default.Send, contentDescription = "Send", tint = Color.White, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}

@Composable
fun ChatBubble(message: ChatMessageEntity) {
    val isUser = message.sender == "user"
    val alignment = if (isUser) Alignment.End else Alignment.Start
    val containerColor = if (isUser) BuildPurpleLight else Color(0x1AFFFFFF)
    val shape = if (isUser) {
        RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomStart = 16.dp, bottomEnd = 2.dp)
    } else {
        RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomStart = 2.dp, bottomEnd = 16.dp)
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = alignment
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.85f)
                .wrapContentWidth(if (isUser) Alignment.End else Alignment.Start)
                .clip(shape)
                .background(containerColor)
                .padding(14.dp)
        ) {
            Text(
                text = message.text,
                color = Color.White,
                fontSize = 13.sp,
                lineHeight = 19.sp
            )
        }
    }
}
