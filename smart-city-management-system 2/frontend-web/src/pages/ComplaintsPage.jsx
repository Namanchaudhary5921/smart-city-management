import React, { useState, useEffect } from 'react';
import { fetchComplaints, createComplaint, assignWorker, updateComplaintStatus } from '../services/api';

export default function ComplaintsPage({ currentRole }) {
  const [complaints, setComplaints] = useState([]);
  const [showModal, setShowModal] = useState(false);
  const [filterCategory, setFilterCategory] = useState('ALL');
  
  // New Complaint Form State
  const [formData, setFormData] = useState({
    title: '',
    description: '',
    category: 'Sanitation',
    severity: 'MEDIUM',
    locationAddress: '',
    department: 'Sanitation Dept'
  });

  useEffect(() => {
    loadComplaints();
  }, []);

  const loadComplaints = async () => {
    const data = await fetchComplaints();
    setComplaints(data);
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    await createComplaint(formData);
    setShowModal(false);
    setFormData({ title: '', description: '', category: 'Sanitation', severity: 'MEDIUM', locationAddress: '', department: 'Sanitation Dept' });
    loadComplaints();
  };

  const handleAssign = async (complaintId) => {
    await assignWorker(complaintId, 101); // Demo worker ID
    loadComplaints();
  };

  const handleStatusChange = async (complaintId, newStatus) => {
    await updateComplaintStatus(complaintId, newStatus, 'Resolution notes added by worker');
    loadComplaints();
  };

  const filtered = filterCategory === 'ALL' 
    ? complaints 
    : complaints.filter(c => c.category.toLowerCase() === filterCategory.toLowerCase());

  return (
    <div className="main-view">
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
        <div>
          <h1 style={{ fontSize: '1.75rem', fontWeight: 800 }}>Municipal Issue & Complaint Portal</h1>
          <p style={{ color: 'var(--text-secondary)', fontSize: '0.9rem' }}>Report issues, track resolution lifecycle, and assign field personnel</p>
        </div>
        <button className="btn btn-primary" onClick={() => setShowModal(true)}>
          ➕ Log New Issue
        </button>
      </div>

      {/* Category Filter Pills */}
      <div style={{ display: 'flex', gap: '0.5rem', flexWrap: 'wrap' }}>
        {['ALL', 'Sanitation', 'Roads', 'Electricity', 'Water'].map(cat => (
          <button 
            key={cat} 
            className={`btn btn-sm ${filterCategory === cat ? 'btn-primary' : 'btn-secondary'}`}
            onClick={() => setFilterCategory(cat)}
          >
            {cat}
          </button>
        ))}
      </div>

      {/* Complaints Table */}
      <div className="glass-card">
        <div className="table-container">
          <table className="data-table">
            <thead>
              <tr>
                <th>ID</th>
                <th>Issue Title & Location</th>
                <th>Category</th>
                <th>Severity</th>
                <th>Department</th>
                <th>Assigned Worker</th>
                <th>Status</th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {filtered.map(c => (
                <tr key={c.id}>
                  <td style={{ fontWeight: 700, color: 'var(--text-muted)' }}>#{c.id}</td>
                  <td>
                    <div style={{ fontWeight: 700 }}>{c.title}</div>
                    <div style={{ fontSize: '0.78rem', color: 'var(--text-secondary)' }}>📍 {c.locationAddress || 'Central City'}</div>
                  </td>
                  <td>{c.category}</td>
                  <td>
                    <span style={{
                      color: c.severity === 'CRITICAL' ? '#fb7185' : c.severity === 'HIGH' ? '#fbbf24' : '#60a5fa',
                      fontWeight: 700,
                      fontSize: '0.8rem'
                    }}>
                      {c.severity}
                    </span>
                  </td>
                  <td>{c.department || 'City Services'}</td>
                  <td>{c.assignedTo ? c.assignedTo.fullName || c.assignedTo.username : 'Unassigned'}</td>
                  <td>
                    <span className={`badge badge-${c.status.toLowerCase()}`}>{c.status}</span>
                  </td>
                  <td>
                    <div style={{ display: 'flex', gap: '0.4rem' }}>
                      {currentRole === 'ROLE_DEPT_MANAGER' && c.status === 'SUBMITTED' && (
                        <button className="btn btn-secondary btn-sm" onClick={() => handleAssign(c.id)}>
                          Assign Worker
                        </button>
                      )}
                      {(currentRole === 'ROLE_WORKER' || currentRole === 'ROLE_ADMIN' || currentRole === 'ROLE_DEPT_MANAGER') && c.status === 'ASSIGNED' && (
                        <button className="btn btn-primary btn-sm" onClick={() => handleStatusChange(c.id, 'IN_PROGRESS')}>
                          Start Work
                        </button>
                      )}
                      {(currentRole === 'ROLE_WORKER' || currentRole === 'ROLE_ADMIN' || currentRole === 'ROLE_DEPT_MANAGER') && c.status === 'IN_PROGRESS' && (
                        <button className="btn btn-primary btn-sm" style={{ background: 'var(--accent-emerald)' }} onClick={() => handleStatusChange(c.id, 'RESOLVED')}>
                          Mark Resolved
                        </button>
                      )}
                    </div>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>

      {/* New Issue Modal */}
      {showModal && (
        <div className="modal-backdrop" onClick={() => setShowModal(false)}>
          <div className="modal-content" onClick={e => e.stopPropagation()}>
            <div className="modal-header">
              <h2 className="modal-title">Log Municipal Complaint</h2>
              <button className="close-btn" onClick={() => setShowModal(false)}>✕</button>
            </div>
            <form onSubmit={handleSubmit}>
              <div className="form-group">
                <label className="form-label">Issue Title</label>
                <input 
                  type="text" 
                  className="form-input" 
                  required 
                  placeholder="e.g. Water leak on Oak Street"
                  value={formData.title}
                  onChange={e => setFormData({ ...formData, title: e.target.value })}
                />
              </div>

              <div className="form-group">
                <label className="form-label">Category</label>
                <select 
                  className="form-select"
                  value={formData.category}
                  onChange={e => setFormData({ ...formData, category: e.target.value })}
                >
                  <option value="Sanitation">Sanitation</option>
                  <option value="Roads">Roads & Traffic</option>
                  <option value="Electricity">Electricity & Streetlights</option>
                  <option value="Water">Water & Sewage</option>
                </select>
              </div>

              <div className="form-group">
                <label className="form-label">Severity Level</label>
                <select 
                  className="form-select"
                  value={formData.severity}
                  onChange={e => setFormData({ ...formData, severity: e.target.value })}
                >
                  <option value="LOW">LOW</option>
                  <option value="MEDIUM">MEDIUM</option>
                  <option value="HIGH">HIGH</option>
                  <option value="CRITICAL">CRITICAL</option>
                </select>
              </div>

              <div className="form-group">
                <label className="form-label">Location Address</label>
                <input 
                  type="text" 
                  className="form-input" 
                  required 
                  placeholder="e.g. 104 Park Avenue, Zone 4"
                  value={formData.locationAddress}
                  onChange={e => setFormData({ ...formData, locationAddress: e.target.value })}
                />
              </div>

              <div className="form-group">
                <label className="form-label">Detailed Description</label>
                <textarea 
                  className="form-textarea" 
                  rows="3" 
                  required
                  placeholder="Describe the problem in detail..."
                  value={formData.description}
                  onChange={e => setFormData({ ...formData, description: e.target.value })}
                ></textarea>
              </div>

              <div style={{ display: 'flex', justifyContent: 'flex-end', gap: '0.75rem', marginTop: '1.5rem' }}>
                <button type="button" className="btn btn-secondary" onClick={() => setShowModal(false)}>Cancel</button>
                <button type="submit" className="btn btn-primary">Submit Ticket</button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
}
