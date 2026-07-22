import React, { useState, useEffect } from 'react';
import { fetchTraffic, updateTrafficSignal } from '../services/api';

export default function TrafficPage() {
  const [intersections, setIntersections] = useState([]);

  useEffect(() => {
    loadTraffic();
  }, []);

  const loadTraffic = async () => {
    const data = await fetchTraffic();
    setIntersections(data);
  };

  const handleSignalToggle = async (id, currentSignal) => {
    const nextSignal = currentSignal === 'GREEN' ? 'YELLOW' : currentSignal === 'YELLOW' ? 'RED' : 'GREEN';
    await updateTrafficSignal(id, nextSignal, 'MODERATE');
    loadTraffic();
  };

  return (
    <div className="main-view">
      <div>
        <h1 style={{ fontSize: '1.75rem', fontWeight: 800 }}>Smart Traffic & Congestion Control</h1>
        <p style={{ color: 'var(--text-secondary)', fontSize: '0.9rem' }}>Real-time signal phase timing, arterial flow monitoring, and incident mitigation</p>
      </div>

      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(340px, 1fr))', gap: '1.5rem' }}>
        {intersections.map(item => {
          const signalColor = item.signalStatus === 'GREEN' ? '#10b981' : item.signalStatus === 'YELLOW' ? '#f59e0b' : '#ef4444';
          return (
            <div key={item.id} className="glass-card">
              <div className="card-header">
                <h3 className="card-title">🚦 {item.intersectionName}</h3>
                <div style={{
                  display: 'inline-flex',
                  alignItems: 'center',
                  gap: '0.5rem',
                  padding: '0.3rem 0.75rem',
                  borderRadius: 'var(--radius-full)',
                  background: 'rgba(0,0,0,0.4)',
                  border: `1px solid ${signalColor}`,
                  color: signalColor,
                  fontWeight: 800,
                  fontSize: '0.82rem'
                }}>
                  <span style={{ width: '8px', height: '8px', borderRadius: '50%', background: signalColor, boxShadow: `0 0 8px ${signalColor}` }}></span>
                  {item.signalStatus} LIGHT
                </div>
              </div>

              <div style={{ fontSize: '0.85rem', color: 'var(--text-secondary)', marginBottom: '1rem' }}>
                📍 Location: {item.location}
              </div>

              <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', background: 'rgba(255,255,255,0.03)', padding: '0.75rem 1rem', borderRadius: 'var(--radius-sm)', marginBottom: '1.25rem' }}>
                <div>
                  <div style={{ fontSize: '0.75rem', color: 'var(--text-muted)', textTransform: 'uppercase', fontWeight: 700 }}>Congestion Level</div>
                  <div style={{ fontWeight: 800, color: item.congestionLevel === 'SEVERE' ? '#fb7185' : '#60a5fa' }}>{item.congestionLevel}</div>
                </div>
                <div>
                  <div style={{ fontSize: '0.75rem', color: 'var(--text-muted)', textTransform: 'uppercase', fontWeight: 700 }}>Incidents</div>
                  <div style={{ fontWeight: 800, color: item.activeIncidentsCount > 0 ? '#fb7185' : 'var(--text-primary)' }}>{item.activeIncidentsCount} Active</div>
                </div>
              </div>

              <button className="btn btn-secondary" style={{ width: '100%' }} onClick={() => handleSignalToggle(item.id, item.signalStatus)}>
                🔄 Toggle Signal Light Phase
              </button>
            </div>
          );
        })}
      </div>
    </div>
  );
}
