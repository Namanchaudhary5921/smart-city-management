import React, { useState, useEffect } from 'react';
import { fetchAnalyticsSummary, fetchComplaints, fetchEmergencyAlerts } from '../services/api';

export default function DashboardPage({ onNavigate }) {
  const [summary, setSummary] = useState(null);
  const [recentComplaints, setRecentComplaints] = useState([]);
  const [activeSos, setActiveSos] = useState([]);

  useEffect(() => {
    loadDashboard();
  }, []);

  const loadDashboard = async () => {
    const sum = await fetchAnalyticsSummary();
    const comps = await fetchComplaints();
    const sos = await fetchEmergencyAlerts();
    setSummary(sum);
    setRecentComplaints(comps.slice(0, 5));
    setActiveSos(sos.filter(s => s.status !== 'CLOSED'));
  };

  return (
    <div className="main-view">
      {/* Active Emergency Alert Ticker */}
      {activeSos.length > 0 && (
        <div style={{
          background: 'linear-gradient(90deg, rgba(244, 63, 94, 0.25) 0%, rgba(239, 68, 68, 0.15) 100%)',
          border: '1px solid rgba(244, 63, 94, 0.4)',
          borderRadius: 'var(--radius-md)',
          padding: '1rem 1.25rem',
          display: 'flex',
          align-items: 'center',
          justify-content: 'space-between',
          boxShadow: '0 0 20px rgba(244, 63, 94, 0.2)'
        }}>
          <div style={{ display: 'flex', alignItems: 'center', gap: '0.75rem' }}>
            <span style={{ fontSize: '1.4rem' }}>🚨</span>
            <div>
              <div style={{ fontWeight: '800', color: '#fb7185', fontSize: '0.95rem' }}>
                CRITICAL SOS ACTIVE ({activeSos.length})
              </div>
              <div style={{ fontSize: '0.85rem', color: 'var(--text-secondary)' }}>
                {activeSos[0].type} emergency reported at {activeSos[0].locationAddress} — Code: {activeSos[0].sosCode}
              </div>
            </div>
          </div>
          <button className="btn btn-danger btn-sm" onClick={() => onNavigate('emergency')}>
            Open SOS Command
          </button>
        </div>
      )}

      {/* City Command Header */}
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
        <div>
          <h1 style={{ fontSize: '1.75rem', fontWeight: 800 }}>City Command Center</h1>
          <p style={{ color: 'var(--text-secondary)', fontSize: '0.9rem' }}>Real-time municipal telemetry, infrastructure monitoring, and dispatch analytics</p>
        </div>
        <button className="btn btn-primary" onClick={loadDashboard}>
          🔄 Refresh Telemetry
        </button>
      </div>

      {/* KPI Cards */}
      {summary && (
        <div className="kpi-grid">
          <div className="kpi-card" style={{ '--accent-color': 'var(--primary)' }}>
            <div className="kpi-label">Active Complaints</div>
            <div className="kpi-value">{summary.openComplaints}</div>
            <div className="kpi-sub">
              <span>Resolved: {summary.resolvedComplaints}</span> • <span>Total: {summary.totalComplaints}</span>
            </div>
          </div>

          <div className="kpi-card" style={{ '--accent-color': 'var(--accent-cyan)' }}>
            <div className="kpi-label">Smart Parking Availability</div>
            <div className="kpi-value">{summary.availableParkingSpots} <span style={{ fontSize: '1rem', fontWeight: 500, color: 'var(--text-muted)' }}>/ {summary.totalParkingSpots}</span></div>
            <div className="kpi-sub">
              <span>Across {summary.totalParkingLots} Multi-story Garages</span>
            </div>
          </div>

          <div className="kpi-card" style={{ '--accent-color': 'var(--accent-rose)' }}>
            <div className="kpi-label">Critical Waste Bins</div>
            <div className="kpi-value">{summary.criticalWasteBins}</div>
            <div className="kpi-sub">
              <span>Total Bins: {summary.totalWasteBins}</span> • <span style={{ color: '#fb7185' }}>≥90% Full</span>
            </div>
          </div>

          <div className="kpi-card" style={{ '--accent-color': 'var(--accent-purple)' }}>
            <div className="kpi-label">Street Lighting Grids</div>
            <div className="kpi-value">{summary.totalStreetLightGrids}</div>
            <div className="kpi-sub">
              <span>100% Automated Schedule Enabled</span>
            </div>
          </div>
        </div>
      )}

      {/* Recent Complaints & Domain Status */}
      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(400px, 1fr))', gap: '1.5rem' }}>
        <div className="glass-card">
          <div className="card-header">
            <h2 className="card-title">📋 Recent Municipal Complaints</h2>
            <button className="btn btn-secondary btn-sm" onClick={() => onNavigate('complaints')}>View All</button>
          </div>
          <div style={{ display: 'flex', flexDirection: 'column', gap: '0.85rem' }}>
            {recentComplaints.map(c => (
              <div key={c.id} style={{
                background: 'rgba(255, 255, 255, 0.03)',
                border: '1px solid var(--border-card)',
                borderRadius: 'var(--radius-sm)',
                padding: '0.85rem 1rem',
                display: 'flex',
                alignItems: 'center',
                justify-content: 'space-between'
              }}>
                <div>
                  <div style={{ fontWeight: 700, fontSize: '0.9rem', marginBottom: '0.2rem' }}>{c.title}</div>
                  <div style={{ fontSize: '0.78rem', color: 'var(--text-muted)' }}>
                    📍 {c.locationAddress} • Dept: {c.department}
                  </div>
                </div>
                <span className={`badge badge-${c.status.toLowerCase()}`}>{c.status}</span>
              </div>
            ))}
          </div>
        </div>

        <div className="glass-card">
          <div className="card-header">
            <h2 className="card-title">⚡ Quick Infrastructure Actions</h2>
          </div>
          <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr', gap: '1rem' }}>
            <button className="btn btn-secondary" style={{ padding: '1.25rem', flexDirection: 'column', gap: '0.5rem' }} onClick={() => onNavigate('complaints')}>
              <span style={{ fontSize: '1.5rem' }}>✍️</span>
              Log Issue
            </button>
            <button className="btn btn-secondary" style={{ padding: '1.25rem', flexDirection: 'column', gap: '0.5rem' }} onClick={() => onNavigate('parking')}>
              <span style={{ fontSize: '1.5rem' }}>🅿️</span>
              Reserve Parking
            </button>
            <button className="btn btn-secondary" style={{ padding: '1.25rem', flexDirection: 'column', gap: '0.5rem' }} onClick={() => onNavigate('waste')}>
              <span style={{ fontSize: '1.5rem' }}>🗑️</span>
              Waste Telemetry
            </button>
            <button className="btn btn-danger" style={{ padding: '1.25rem', flexDirection: 'column', gap: '0.5rem' }} onClick={() => onNavigate('emergency')}>
              <span style={{ fontSize: '1.5rem' }}>🚨</span>
              Emergency SOS
            </button>
          </div>
        </div>
      </div>
    </div>
  );
}
