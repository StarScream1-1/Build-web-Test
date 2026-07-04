package com.example.data

import com.example.BuildConfig
import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Query
import java.util.concurrent.TimeUnit

// --- Gemini API Moshi Models ---

@JsonClass(generateAdapter = true)
data class GeminiRequest(
    val contents: List<Content>,
    val systemInstruction: Content? = null
)

@JsonClass(generateAdapter = true)
data class Content(
    val parts: List<Part>
)

@JsonClass(generateAdapter = true)
data class Part(
    val text: String
)

@JsonClass(generateAdapter = true)
data class GeminiResponse(
    val candidates: List<Candidate>?
)

@JsonClass(generateAdapter = true)
data class Candidate(
    val content: Content?
)

// --- Retrofit Interface ---

interface GeminiApiService {
    @POST("v1beta/models/gemini-3.5-flash:generateContent")
    suspend fun generateContent(
        @Query("key") apiKey: String,
        @Body request: GeminiRequest
    ): GeminiResponse
}

// --- API Service Client ---

object GeminiClient {
    private const val BASE_URL = "https://generativelanguage.googleapis.com/"

    private val moshi = Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()

    val service: GeminiApiService = retrofit.create(GeminiApiService::class.java)

    /**
     * Call the Gemini API to get a chat response
     */
    suspend fun getChatResponse(chatHistory: List<ChatMessageEntity>): String {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
            return "Support service is currently running in local demo mode. How can I assist you with construction materials or vehicle bookings today?"
        }

        // Map ChatMessageEntity to Gemini content structures
        val contentList = chatHistory.map { msg ->
            Content(
                parts = listOf(Part(text = msg.text))
            )
        }

        val systemInstruction = Content(
            parts = listOf(
                Part(
                    text = "You are 'Buildy', the friendly, professional, and knowledgeable AI Customer Support Assistant for the 'Build now' mobile marketplace. Build now is a one-stop app where clients can purchase top-tier construction materials (bricks, cement, rebar rods, plumbing/electrical parts, wood, nails) and hire high-performance construction vehicles (trucks, pickup vans, excavators, bulldozers, cranes, concrete mixers, road rollers). Guide the user on rates, material choices, or technical specifications. Keep responses concise, supportive, and clean. If they ask about order checkout or booking status, remind them they can view real-time statuses in their Profile tab or use the live order tracking feature."
                )
            )
        )

        val request = GeminiRequest(
            contents = contentList,
            systemInstruction = systemInstruction
        )

        return try {
            val response = service.generateContent(apiKey, request)
            response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                ?: "I apologize, but I could not process your request at this moment. Is there anything else I can help you find?"
        } catch (e: Exception) {
            "Offline demo assistant: I'd be happy to guide you on purchasing cement, hiring a bulldozer, or scheduling delivery. (Local simulation mode active: ${e.localizedMessage ?: "Network Timeout"})"
        }
    }
}
