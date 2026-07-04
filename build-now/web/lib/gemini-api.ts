// Gemini API Service - Call this from your API routes

const GEMINI_API_KEY = process.env.GEMINI_API_KEY || process.env.NEXT_PUBLIC_GEMINI_API_KEY
const BASE_URL = 'https://generativelanguage.googleapis.com/'

export interface GeminiMessage {
  text: string
}

export async function getChatResponse(
  chatHistory: Array<{ role: string; content: string }>
): Promise<string> {
  if (!GEMINI_API_KEY || GEMINI_API_KEY === 'your_gemini_api_key_here') {
    return 'Support service is currently running in local demo mode. How can I assist you with construction materials or vehicle bookings today?'
  }

  const contents = chatHistory.map((msg) => ({
    role: msg.role === 'user' ? 'user' : 'model',
    parts: [{ text: msg.content }],
  }))

  const systemInstruction = {
    parts: [
      {
        text: `You are 'Buildy', the friendly, professional, and knowledgeable AI Customer Support Assistant for the 'Build now' web marketplace. Build now is a one-stop platform where clients can purchase top-tier construction materials (bricks, cement, rebar rods, plumbing/electrical parts, wood, nails) and hire high-performance construction vehicles (trucks, pickup vans, excavators, bulldozers, cranes, concrete mixers, road rollers). Guide the user on rates, material choices, or technical specifications. Keep responses concise, supportive, and clean. If they ask about order checkout or booking status, remind them they can view real-time statuses in their Profile section or use the live order tracking feature.`,
      },
    ],
  }

  try {
    const response = await fetch(
      `${BASE_URL}v1beta/models/gemini-1.5-flash:generateContent?key=${GEMINI_API_KEY}`,
      {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({
          contents,
          systemInstruction,
        }),
      }
    )

    if (!response.ok) {
      throw new Error(`Gemini API error: ${response.status}`)
    }

    const data = await response.json()
    const textContent = data.candidates?.[0]?.content?.parts?.[0]?.text

    if (!textContent) {
      throw new Error('No response from Gemini API')
    }

    return textContent
  } catch (error) {
    console.error('Gemini API call failed:', error)
    return 'Sorry, I encountered an issue. Please try again later.'
  }
}
