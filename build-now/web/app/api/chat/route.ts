import { getChatResponse } from '@/lib/gemini-api'
import { NextRequest, NextResponse } from 'next/server'

export async function POST(request: NextRequest) {
  try {
    const { messages } = await request.json()

    if (!messages || !Array.isArray(messages)) {
      return NextResponse.json(
        { error: 'Invalid request format' },
        { status: 400 }
      )
    }

    // Convert frontend format to Gemini format
    const chatHistory = messages.map((msg: any) => ({
      role: msg.sender === 'user' ? 'user' : 'model',
      content: msg.text,
    }))

    const response = await getChatResponse(chatHistory)

    return NextResponse.json({ response })
  } catch (error) {
    console.error('Chat API error:', error)
    return NextResponse.json(
      { error: 'Failed to process chat request' },
      { status: 500 }
    )
  }
}
