import React, { useState, useEffect } from 'react';
import { fetchParkingLots, reserveParking } from '../services/api';

export default function ParkingPage() {
  const [lots, setLots] = useState([]);
  const [selectedLot, setSelectedLot] = useState(null);
  const [vehicleNumber, setVehicleNumber] = useState('');
  const [durationHours, setDurationHours] = useState(2);
  const [activeTicket, setActiveTicket] = useState(null);

  useEffect(() => {
    loadParkingLots();
  }, []);

  const loadParkingLots = async () => {
    const data = await fetchParkingLots();
    setLots(data);
  };

  const handleReserve = async (e) => {
    e.preventDefault();
    if (!selectedLot) return;
    const ticket = await reserveParking({
      parkingLotId: selectedLot.id,
      vehicleNumber,
      durationHours: Number(durationHours)
    });
    setActiveTicket(ticket);
    loadParkingLots();
  };

  return (
    <div className="main-view">
      <div>
        <h1 style={{ fontSize: '1.75rem', fontWeight: 800 }}>Smart Parking & QR Ticket Portal</h1>
        <p style={{ color: 'var(--text-secondary)', fontSize: '0.9rem' }}>Real-time parking lot occupancy, instant slot reservation, and digital QR passes</p>
      </div>

      {/* Active Ticket Banner / QR View */}
      {activeTicket && (
        <div className="glass-card" style={{ border: '2px solid var(--accent-cyan)', boxShadow: '0 0 30px rgba(6, 182, 212, 0.2)' }}>
          <div className="card-header">
            <h2 className="card-title" style={{ color: 'var(--accent-cyan)' }}>🎟️ Reservation Confirmed! Pass Issued</h2>
            <button className="btn btn-secondary btn-sm" onClick={() => setActiveTicket(null)}>Close Pass</button>
          </div>
          <div style={{ display: 'flex', gap: '2rem', flexWrap: 'wrap', alignItems: 'center' }}>
            <div className="qr-ticket-box">
              <div style={{ fontWeight: 800, fontSize: '1.1rem' }}>TICKET #{activeTicket.ticketNumber}</div>
              <div className="qr-matrix"></div>
              <div style={{ fontSize: '0.78rem', color: '#666' }}>Scan at Gate Scanner</div>
            </div>
            <div style={{ display: 'flex', flexDirection: 'column', gap: '0.75rem' }}>
              <div><strong style={{ color: 'var(--text-muted)' }}>Parking Facility:</strong> <span style={{ fontSize: '1.1rem', fontWeight: 700 }}>{activeTicket.parkingLot?.name}</span></div>
              <div><strong style={{ color: 'var(--text-muted)' }}>Vehicle Registered:</strong> <span style={{ fontSize: '1rem', fontWeight: 700 }}>{activeTicket.vehicleNumber}</span></div>
              <div><strong style={{ color: 'var(--text-muted)' }}>Valid Until:</strong> <span>{new Date(activeTicket.endTime).toLocaleTimeString()}</span></div>
              <div><strong style={{ color: 'var(--text-muted)' }}>Total Calculated Fee:</strong> <span style={{ color: 'var(--accent-emerald)', fontWeight: 800, fontSize: '1.25rem' }}>${activeTicket.fee?.toFixed(2)}</span></div>
            </div>
          </div>
        </div>
      )}

      {/* Parking Lots Grid */}
      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(300px, 1fr))', gap: '1.5rem' }}>
        {lots.map(lot => {
          const occPercent = Math.round(((lot.totalSpots - lot.availableSpots) / lot.totalSpots) * 100);
          return (
            <div key={lot.id} className="glass-card">
              <div className="card-header">
                <h3 className="card-title" style={{ fontSize: '1.1rem' }}>{lot.name}</h3>
                <span className="badge badge-assigned">${lot.hourlyRate.toFixed(2)}/hr</span>
              </div>
              <div style={{ fontSize: '0.85rem', color: 'var(--text-secondary)', marginBottom: '1rem' }}>
                📍 {lot.location}
              </div>

              {/* Spots telemetry */}
              <div style={{ marginBottom: '1.25rem' }}>
                <div style={{ display: 'flex', justifyContent: 'space-between', fontSize: '0.85rem', marginBottom: '0.4rem', fontWeight: 700 }}>
                  <span>Available: {lot.availableSpots} / {lot.totalSpots}</span>
                  <span style={{ color: occPercent >= 90 ? '#fb7185' : '#60a5fa' }}>{occPercent}% Occupied</span>
                </div>
                <div className="progress-bar-bg">
                  <div 
                    className="progress-bar-fill" 
                    style={{ 
                      width: `${occPercent}%`, 
                      background: occPercent >= 90 ? 'var(--accent-rose)' : 'var(--primary)' 
                    }}
                  ></div>
                </div>
              </div>

              <button 
                className="btn btn-primary" 
                style={{ width: '100%' }}
                disabled={lot.availableSpots <= 0}
                onClick={() => setSelectedLot(lot)}
              >
                {lot.availableSpots > 0 ? 'Reserve Slot' : 'Lot Full'}
              </button>
            </div>
          );
        })}
      </div>

      {/* Reservation Modal */}
      {selectedLot && (
        <div className="modal-backdrop" onClick={() => setSelectedLot(null)}>
          <div className="modal-content" onClick={e => e.stopPropagation()}>
            <div className="modal-header">
              <h2 className="modal-title">Reserve Spot at {selectedLot.name}</h2>
              <button className="close-btn" onClick={() => setSelectedLot(null)}>✕</button>
            </div>
            <form onSubmit={handleReserve}>
              <div className="form-group">
                <label className="form-label">Vehicle License Plate</label>
                <input 
                  type="text" 
                  className="form-input" 
                  required 
                  placeholder="e.g. ABC-9876"
                  value={vehicleNumber}
                  onChange={e => setVehicleNumber(e.target.value)}
                />
              </div>

              <div className="form-group">
                <label className="form-label">Parking Duration (Hours)</label>
                <select 
                  className="form-select"
                  value={durationHours}
                  onChange={e => setDurationHours(e.target.value)}
                >
                  <option value="1">1 Hour (${(selectedLot.hourlyRate * 1).toFixed(2)})</option>
                  <option value="2">2 Hours (${(selectedLot.hourlyRate * 2).toFixed(2)})</option>
                  <option value="4">4 Hours (${(selectedLot.hourlyRate * 4).toFixed(2)})</option>
                  <option value="8">8 Hours (${(selectedLot.hourlyRate * 8).toFixed(2)})</option>
                </select>
              </div>

              <div style={{ display: 'flex', justifyContent: 'flex-end', gap: '0.75rem', marginTop: '1.5rem' }}>
                <button type="button" className="btn btn-secondary" onClick={() => setSelectedLot(null)}>Cancel</button>
                <button type="submit" className="btn btn-primary">Generate QR Pass</button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
}
