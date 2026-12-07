import { useState } from 'react'
import Beneficiaries from './Beneficiaries.jsx'
import Transfers from './Transfers.jsx'
import Chat from './Chat.jsx'

export default function App() {
  const [page, setPage] = useState('beneficiaries')
  return (
    <div className="container">
      <nav>
        <button onClick={() => setPage('beneficiaries')}>Beneficiaires</button>
        <button onClick={() => setPage('transfers')}>Virements</button>
        <button onClick={() => setPage('chat')}>Assistant</button>
      </nav>
      {page === 'beneficiaries' && <Beneficiaries />}
      {page === 'transfers' && <Transfers />}
      {page === 'chat' && <Chat />}
    </div>
  )
}
