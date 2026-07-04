package com.example.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// --- Premium Branding Palette ---
val BuildBlue = Color(0xFF2563EB) // Vibrant Professional Blue
val BuildBlueLight = Color(0xFF3B82F6) // Bright Blue
val BuildPurple = Color(0xFF9333EA) // Vibrant Professional Purple
val BuildPurpleLight = Color(0xFFA855F7) // Vivid Violet
val BuildOrange = Color(0xFFF97316) // Vibrant Professional Orange
val BuildOrangeLight = Color(0xFFFB923C) // Golden Orange

// --- Background and Surface Colors ---
val DarkBackground = Color(0xFF0F172A) // Rich Dark Slate
val DarkSurface = Color(0xFF1E293B) // Dark Slate Card
val LightBackground = Color(0xFFF8FAFC) // Smooth Off-White
val LightSurface = Color(0xFFFFFFFF) // Pure White Card

// --- Accent Gradients ---
val BrandGradient = Brush.linearGradient(
    colors = listOf(BuildBlueLight, BuildPurpleLight, BuildOrangeLight)
)

val DarkBrandGradient = Brush.linearGradient(
    colors = listOf(BuildBlue, BuildPurple, BuildOrange)
)

val GlassGradientDark = Brush.verticalGradient(
    colors = listOf(Color(0x22FFFFFF), Color(0x05FFFFFF))
)

val GlassGradientLight = Brush.verticalGradient(
    colors = listOf(Color(0x88FFFFFF), Color(0x33FFFFFF))
)
