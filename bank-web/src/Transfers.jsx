import { useEffect, useState } from 'react'
import { api } from './api.js'

const empty = { beneficiaryId: '', sourceRib: '', amount: '', description: '', type: 'NORMAL' }

export default function Transfers() {
  const [list, setList] = useState([])
  const [beneficiaries, setBeneficiaries] = useState([])
  const [form, setForm] = useState(empty)
  const [message, setMessage] = useState('')

  const load = () => api.get('/transfer-service/queries/transfers').then(setList).catch(e => setMessage(e.message))

  useEffect(() => {
    load()
    api.get('/beneficiary-service/queries/beneficiaries').then(setBeneficiaries).catch(() => {})
  }, [])

  const submit = async (e) => {
    e.preventDefault()
    try {
      await api.post('/transfer-service/commands/transfers', { ...form, amount: Number(form.amount) })
      setMessage('Virement cree')
      setForm(empty)
      setTimeout(load, 500)
    } catch (err) {
      setMessage(err.message)
    }
  }

  const changeStatus = async (id, status) => {
    try {
      await api.put('/transfer-service/commands/transfers/' + id + '/status', { status })
      setMessage('Etat modifie : ' + status)
      setTimeout(load, 500)
    } catch (err) {
      setMessage(err.message)
    }
  }

  return (
    <div>
      <h2>Virements</h2>
      <form onSubmit={submit}>
        <select value={form.beneficiaryId} onChange={e => setForm({ ...form, beneficiaryId: e.target.value })}>
          <option value="">Beneficiaire</option>
          {beneficiaries.map(b => <option key={b.id} value={b.id}>{b.nom} {b.prenom}</option>)}
        </select>
        <input placeholder="RIB debite" value={form.sourceRib} onChange={e => setForm({ ...form, sourceRib: e.target.value })} />
        <input placeholder="Montant" type="number" value={form.amount} onChange={e => setForm({ ...form, amount: e.target.value })} />
        <input placeholder="Description" value={form.description} onChange={e => setForm({ ...form, description: e.target.value })} />
        <select value={form.type} onChange={e => setForm({ ...form, type: e.target.value })}>
          <option value="NORMAL">Normal</option>
          <option value="INSTANTANE">Instantane</option>
        </select>
        <button type="submit">Envoyer</button>
      </form>
      <p>{message}</p>
      <table>
        <thead>
          <tr><th>Beneficiaire</th><th>RIB debite</th><th>Montant</th><th>Description</th><th>Date</th><th>Type</th><th>Etat</th><th>Actions</th></tr>
        </thead>
        <tbody>
          {list.map(t => (
            <tr key={t.id}>
              <td>{t.beneficiaryId}</td><td>{t.sourceRib}</td><td>{t.amount}</td><td>{t.description}</td>
              <td>{new Date(t.date).toLocaleString()}</td><td>{t.type}</td><td>{t.status}</td>
              <td>
                <button onClick={() => changeStatus(t.id, 'EXECUTED')}>Executer</button>
                <button onClick={() => changeStatus(t.id, 'REJECTED')}>Rejeter</button>
                <button onClick={() => changeStatus(t.id, 'CANCELED')}>Annuler</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}
