import React, { useState, useEffect } from 'react';
import { fetchEmergencyAlerts, triggerSos } from '../services/api';

export default function EmergencyPage() {
  const [alerts, setAlerts] = useState([]);
  const [showModal, setShowModal] = useState(false);
  const [type, setType] = useState('MEDICAL');
  const [locationAddress, setLocationAddress] = useState('');
  const [description, setDescription] = useState('');

  useEffect(() => {
    loadEmergencyAlerts();
  }, []);

  const loadEmergencyAlerts = async () => {
    const data = await fetchEmergencyAlerts();
    setAlerts(data);
  };

  const handleTrigger = async (e) => {
    e.preventDefault();
    await triggerSos({ type, locationAddress, description });
    setShowModal(false);
    setLocationAddress('');
    setDescription('');
    loadEmergencyAlerts();
  };

  return (
    <div className="main-view">
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
        <div>
          <h1 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#fb7185' }}>🚨 Emergency SOS & Dispatch Center</h1>
          <p style={{ color: 'var(--text-secondary)', fontSize: '0.9rem' }}>High-priority emergency alerts, location telemetry, and first responder unit dispatch</p>
        </div>
        <button className="btn btn-danger" onClick={() => setShowModal(true)} style={{ padding: '0.85rem 1.5rem', fontSize: '1rem' }}>
          🆘 Broadcast SOS Alert
        </button>
      </div>

      {/* Emergency Alert List */}
      <div className="glass-card">
        <div className="table-container">
          <table className="data-table">
            <thead>
              <tr>
                <th>SOS Code</th>
                <th>Emergency Type</th>
                <th>Location & Description</th>
                <th>Status</th>
                <th>Assigned First Responder</th>
                <th>Timestamp</th>
              </tr>
            </thead>
            <tbody>
              {alerts.map(a => (
                <tr key={a.id}>
                  <td style={{ fontWeight: 800, color: '#fb7185' }}>{a.sosCode}</td>
                  <td>
                    <span style={{
                      fontWeight: 800,
                      padding: '0.2rem 0.6rem',
                      borderRadius: 'var(--radius-sm)',
                      background: 'rgba(244, 63, 94, 0.2)',
                      color: '#fb7185'
                    }}>
                      {a.type}
                    </span>
                  </td>
                  <td>
                    <div style={{ fontWeight: 700 }}>{a.description}</div>
                    <div style={{ fontSize: '0.78rem', color: 'var(--text-muted)' }}>📍 {a.locationAddress}</div>
                  </td>
                  <td>
                    <span className={`badge ${a.status === 'TRIGGERED' ? 'badge-critical' : 'badge-in_progress'}`}>
                      {a.status}
                    </span>
                  </td>
                  <td style={{ fontWeight: 700, color: 'var(--accent-cyan)' }}>{a.responderUnit}</td>
                  <td style={{ fontSize: '0.8rem', color: 'var(--text-muted)' }}>{new Date(a.createdAt).toLocaleTimeString()}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>

      {/* SOS Trigger Modal */}
      {showModal && (
        <div className="modal-backdrop" onClick={() => setShowModal(false)}>
          <div className="modal-content" style={{ border: '2px solid #ef4444' }} onClick={e => e.stopPropagation()}>
            <div className="modal-header">
              <h2 className="modal-title" style={{ color: '#fb7185' }}>🆘 Broadcast Emergency SOS Signal</h2>
              <button className="close-btn" onClick={() => setShowModal(false)}>✕</button>
            </div>
            <form onSubmit={handleTrigger}>
              <div className="form-group">
                <label className="form-label">Emergency Category</label>
                <select 
                  className="form-select"
                  value={type}
                  onChange={e => setType(e.target.value)}
                >
                  <option value="MEDICAL">🚑 MEDICAL EMERGENCY</option>
                  <option value="FIRE">🚒 FIRE & RESCUE</option>
                  <option value="POLICE">🚓 POLICE & CRIME DISPATCH</option>
                  <option value="HAZARD">⚠️ INFRASTRUCTURE HAZARD</option>
                </select>
              </div>

              <div className="form-group">
                <label className="form-label">Exact Location Address</label>
                <input 
                  type="text" 
                  className="form-input" 
                  required 
                  placeholder="e.g. 5th Avenue & 42nd St Gate 4"
                  value={locationAddress}
                  onChange={e => setLocationAddress(e.target.value)}
                />
              </div>

              <div className="form-group">
                <label className="form-label">Incident Description</label>
                <textarea 
                  className="form-textarea" 
                  rows="3" 
                  required 
                  placeholder="Describe emergency condition..."
                  value={description}
                  onChange={e => setDescription(e.target.value)}
                ></textarea>
              </div>

              <div style={{ display: 'flex', justifyContent: 'flex-end', gap: '0.75rem', marginTop: '1.5rem' }}>
                <button type="button" className="btn btn-secondary" onClick={() => setShowModal(false)}>Cancel</button>
                <button type="submit" className="btn btn-danger">Broadcast Immediate SOS</button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
}
