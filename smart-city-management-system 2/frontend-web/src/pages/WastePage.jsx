import React, { useState, useEffect } from 'react';
import { fetchWasteBins, updateWasteFill } from '../services/api';

export default function WastePage() {
  const [bins, setBins] = useState([]);

  useEffect(() => {
    loadBins();
  }, []);

  const loadBins = async () => {
    const data = await fetchWasteBins();
    setBins(data);
  };

  const handleFillChange = async (binId, fillLevel) => {
    await updateWasteFill(binId, fillLevel);
    loadBins();
  };

  return (
    <div className="main-view">
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
        <div>
          <h1 style={{ fontSize: '1.75rem', fontWeight: 800 }}>Smart Waste Collection & IoT Telemetry</h1>
          <p style={{ color: 'var(--text-secondary)', fontSize: '0.9rem' }}>Real-time bin fill telemetry, critical spill alerts, and automated truck route optimization</p>
        </div>
      </div>

      {/* Waste Bins Grid */}
      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(320px, 1fr))', gap: '1.5rem' }}>
        {bins.map(bin => {
          const isCritical = bin.fillLevel >= 90;
          const isNearFull = bin.fillLevel >= 70 && bin.fillLevel < 90;
          return (
            <div key={bin.id} className="glass-card" style={{
              borderColor: isCritical ? 'rgba(244, 63, 94, 0.4)' : isNearFull ? 'rgba(245, 158, 11, 0.4)' : 'var(--border-card)'
            }}>
              <div className="card-header">
                <h3 className="card-title">🗑️ {bin.binCode}</h3>
                <span className={`badge badge-${bin.status.toLowerCase()}`}>{bin.status}</span>
              </div>
              <div style={{ fontSize: '0.85rem', color: 'var(--text-secondary)', marginBottom: '1.25rem' }}>
                📍 {bin.location} • Capacity: {bin.capacityLiters}L
              </div>

              {/* Fill Gauge */}
              <div style={{ marginBottom: '1.25rem' }}>
                <div style={{ display: 'flex', justifyContent: 'space-between', fontSize: '0.85rem', marginBottom: '0.4rem', fontWeight: 700 }}>
                  <span>Fill Telemetry:</span>
                  <span style={{ color: isCritical ? '#fb7185' : isNearFull ? '#fbbf24' : '#34d399' }}>{bin.fillLevel}% Full</span>
                </div>
                <div className="progress-bar-bg" style={{ height: '10px' }}>
                  <div 
                    className="progress-bar-fill" 
                    style={{ 
                      width: `${bin.fillLevel}%`, 
                      background: isCritical ? 'var(--accent-rose)' : isNearFull ? 'var(--accent-amber)' : 'var(--accent-emerald)' 
                    }}
                  ></div>
                </div>
              </div>

              {/* Interactive Telemetry Slider (Demo IoT simulator) */}
              <div style={{ background: 'rgba(0, 0, 0, 0.3)', padding: '0.75rem', borderRadius: 'var(--radius-sm)', border: '1px solid var(--border-card)' }}>
                <div style={{ fontSize: '0.75rem', color: 'var(--text-muted)', marginBottom: '0.4rem', fontWeight: 600 }}>
                  Simulate IoT Sensor Reading:
                </div>
                <input 
                  type="range" 
                  min="0" 
                  max="100" 
                  value={bin.fillLevel}
                  style={{ width: '100%', cursor: 'pointer' }}
                  onChange={e => handleFillChange(bin.id, Number(e.target.value))}
                />
              </div>
            </div>
          );
        })}
      </div>
    </div>
  );
}
