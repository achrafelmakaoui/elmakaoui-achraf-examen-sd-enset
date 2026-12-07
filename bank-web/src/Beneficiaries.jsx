import { useEffect, useState } from 'react'
import { api } from './api.js'

const empty = { nom: '', prenom: '', rib: '', type: 'PHYSIQUE' }

export default function Beneficiaries() {
  const [list, setList] = useState([])
  const [form, setForm] = useState(empty)
  const [message, setMessage] = useState('')

  const load = () => api.get('/beneficiary-service/queries/beneficiaries').then(setList).catch(e => setMessage(e.message))

  useEffect(() => { load() }, [])

  const submit = async (e) => {
    e.preventDefault()
    try {
      await api.post('/beneficiary-service/commands/beneficiaries', form)
      setMessage('Beneficiaire cree')
      setForm(empty)
      setTimeout(load, 500)
    } catch (err) {
      setMessage(err.message)
    }
  }

  const remove = async (id) => {
    await api.del('/beneficiary-service/commands/beneficiaries/' + id)
    setTimeout(load, 500)
  }

  return (
    <div>
      <h2>Beneficiaires</h2>
      <form onSubmit={submit}>
        <input placeholder="Nom" value={form.nom} onChange={e => setForm({ ...form, nom: e.target.value })} />
        <input placeholder="Prenom" value={form.prenom} onChange={e => setForm({ ...form, prenom: e.target.value })} />
        <input placeholder="RIB (24 chiffres)" value={form.rib} onChange={e => setForm({ ...form, rib: e.target.value })} />
        <select value={form.type} onChange={e => setForm({ ...form, type: e.target.value })}>
          <option value="PHYSIQUE">Physique</option>
          <option value="MORALE">Morale</option>
        </select>
        <button type="submit">Ajouter</button>
      </form>
      <p>{message}</p>
      <table>
        <thead>
          <tr><th>ID</th><th>Nom</th><th>Prenom</th><th>RIB</th><th>Type</th><th></th></tr>
        </thead>
        <tbody>
          {list.map(b => (
            <tr key={b.id}>
              <td>{b.id}</td><td>{b.nom}</td><td>{b.prenom}</td><td>{b.rib}</td><td>{b.type}</td>
              <td><button onClick={() => remove(b.id)}>Supprimer</button></td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}
