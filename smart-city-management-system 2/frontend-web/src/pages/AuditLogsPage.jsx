import React, { useState, useEffect } from 'react';
import { fetchAuditLogs } from '../services/api';

export default function AuditLogsPage({ searchQuery }) {
  const [logs, setLogs] = useState([]);

  useEffect(() => {
    loadAuditLogs();
  }, []);

  const loadAuditLogs = async () => {
    const data = await fetchAuditLogs();
    setLogs(data);
  };

  const filteredLogs = searchQuery 
    ? logs.filter(l => 
        l.username.toLowerCase().includes(searchQuery.toLowerCase()) ||
        l.action.toLowerCase().includes(searchQuery.toLowerCase()) ||
        l.details.toLowerCase().includes(searchQuery.toLowerCase())
      )
    : logs;

  return (
    <div className="main-view">
      <div>
        <h1 style={{ fontSize: '1.75rem', fontWeight: 800 }}>Enterprise Audit Trail & System Security Logs</h1>
        <p style={{ color: 'var(--text-secondary)', fontSize: '0.9rem' }}>Comprehensive mutation tracker logging user identity, roles, actions, IP addresses, and state changes</p>
      </div>

      <div className="glass-card">
        <div className="table-container">
          <table className="data-table">
            <thead>
              <tr>
                <th>Log ID</th>
                <th>Actor Username</th>
                <th>Role</th>
                <th>Action Code</th>
                <th>Target Entity</th>
                <th>Audit Event Details</th>
                <th>Timestamp</th>
              </tr>
            </thead>
            <tbody>
              {filteredLogs.map(l => (
                <tr key={l.id}>
                  <td style={{ fontWeight: 700, color: 'var(--text-muted)' }}>#{l.id}</td>
                  <td style={{ fontWeight: 700 }}>{l.username}</td>
                  <td>
                    <span className="brand-badge">{l.userRole}</span>
                  </td>
                  <td style={{ fontWeight: 700, color: 'var(--accent-cyan)', fontSize: '0.8rem' }}>{l.action}</td>
                  <td>{l.entityName} #{l.entityId}</td>
                  <td style={{ fontSize: '0.85rem' }}>{l.details}</td>
                  <td style={{ fontSize: '0.78rem', color: 'var(--text-muted)' }}>{new Date(l.timestamp).toLocaleString()}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
}
