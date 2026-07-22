import React, { useState, useEffect } from 'react';
import { fetchStreetLights, toggleStreetLight } from '../services/api';

export default function StreetLightsPage() {
  const [grids, setGrids] = useState([]);

  useEffect(() => {
    loadGrids();
  }, []);

  const loadGrids = async () => {
    const data = await fetchStreetLights();
    setGrids(data);
  };

  const handleToggle = async (id, currentStatus) => {
    const nextStatus = currentStatus === 'ON' ? 'OFF' : currentStatus === 'OFF' ? 'AUTOMATIC' : 'ON';
    await toggleStreetLight(id, nextStatus);
    loadGrids();
  };

  return (
    <div className="main-view">
      <div>
        <h1 style={{ fontSize: '1.75rem', fontWeight: 800 }}>Smart Street Lighting Grid</h1>
        <p style={{ color: 'var(--text-secondary)', fontSize: '0.9rem' }}>Automated night schedules, energy consumption telemetry, and lighting grid overrides</p>
      </div>

      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(320px, 1fr))', gap: '1.5rem' }}>
        {grids.map(g => (
          <div key={g.id} className="glass-card">
            <div className="card-header">
              <h3 className="card-title">💡 {g.zoneName}</h3>
              <span className={`badge badge-${g.operationalStatus === 'ON' || g.operationalStatus === 'AUTOMATIC' ? 'ok' : 'critical'}`}>
                {g.operationalStatus}
              </span>
            </div>
            <div style={{ fontSize: '0.85rem', color: 'var(--text-secondary)', marginBottom: '1.25rem' }}>
              Grid Code: {g.gridCode}
            </div>

            <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr', gap: '1rem', background: 'rgba(255,255,255,0.03)', padding: '0.85rem', borderRadius: 'var(--radius-sm)', marginBottom: '1.25rem' }}>
              <div>
                <div style={{ fontSize: '0.72rem', color: 'var(--text-muted)', textTransform: 'uppercase', fontWeight: 700 }}>Active Luminaires</div>
                <div style={{ fontWeight: 800, color: 'var(--text-primary)' }}>{g.activeLights} / {g.totalLights}</div>
              </div>
              <div>
                <div style={{ fontSize: '0.72rem', color: 'var(--text-muted)', textTransform: 'uppercase', fontWeight: 700 }}>Energy Load</div>
                <div style={{ fontWeight: 800, color: 'var(--accent-cyan)' }}>{g.energyConsumptionKwh} kWh</div>
              </div>
            </div>

            <button className="btn btn-secondary" style={{ width: '100%' }} onClick={() => handleToggle(g.id, g.operationalStatus)}>
              ⚡ Switch Mode (ON / OFF / AUTOMATIC)
            </button>
          </div>
        ))}
      </div>
    </div>
  );
}
