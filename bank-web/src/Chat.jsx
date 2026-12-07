import { useState } from 'react'
import { api } from './api.js'

export default function Chat() {
  const [query, setQuery] = useState('')
  const [messages, setMessages] = useState([])

  const send = async (e) => {
    e.preventDefault()
    const question = query
    setQuery('')
    try {
      const answer = await api.get('/chat-bot-service/chat?query=' + encodeURIComponent(question))
      setMessages(m => [...m, { question, answer }])
    } catch (err) {
      setMessages(m => [...m, { question, answer: err.message }])
    }
  }

  return (
    <div>
      <h2>Assistant</h2>
      {messages.map((m, i) => (
        <div key={i}>
          <p><b>Vous :</b> {m.question}</p>
          <p><b>Assistant :</b> {m.answer}</p>
        </div>
      ))}
      <form onSubmit={send}>
        <input className="wide" placeholder="Votre question" value={query} onChange={e => setQuery(e.target.value)} />
        <button type="submit">Envoyer</button>
      </form>
    </div>
  )
}
