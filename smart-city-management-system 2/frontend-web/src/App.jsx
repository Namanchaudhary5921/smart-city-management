import React, { useState } from 'react';
import DashboardPage from './pages/DashboardPage';
import ComplaintsPage from './pages/ComplaintsPage';
import ParkingPage from './pages/ParkingPage';
import WastePage from './pages/WastePage';
import TrafficPage from './pages/TrafficPage';
import EmergencyPage from './pages/EmergencyPage';
import StreetLightsPage from './pages/StreetLightsPage';
import AuditLogsPage from './pages/AuditLogsPage';

export default function App() {
  const [activeTab, setActiveTab] = useState('dashboard');
  const [currentRole, setCurrentRole] = useState('ROLE_ADMIN');
  const [searchQuery, setSearchQuery] = useState('');

  const renderView = () => {
    switch (activeTab) {
      case 'dashboard':
        return <DashboardPage onNavigate={setActiveTab} />;
      case 'complaints':
        return <ComplaintsPage currentRole={currentRole} />;
      case 'parking':
        return <ParkingPage />;
      case 'waste':
        return <WastePage />;
      case 'traffic':
        return <TrafficPage />;
      case 'emergency':
        return <EmergencyPage />;
      case 'lights':
        return <StreetLightsPage />;
      case 'audit':
        return <AuditLogsPage searchQuery={searchQuery} />;
      default:
        return <DashboardPage onNavigate={setActiveTab} />;
    }
  };

  return (
    <div className="app-container">
      {/* Top Header Navbar */}
      <header className="navbar">
        <div className="brand">
          <span>🏙️ SmartCity OS</span>
          <span className="brand-badge">Enterprise v1.0</span>
        </div>

        <div className="nav-controls">
          {/* Global Search Bar */}
          <div className="global-search-container">
            <span className="search-icon">🔍</span>
            <input 
              type="text" 
              className="search-input" 
              placeholder="Global Search (Tickets, Bins, SOS)..."
              value={searchQuery}
              onChange={e => {
                setSearchQuery(e.target.value);
                if (e.target.value.length > 0 && activeTab !== 'audit') {
                  setActiveTab('audit');
                }
              }}
            />
          </div>

          {/* Role Switching Selector */}
          <div className="role-picker">
            <button 
              className={`role-btn ${currentRole === 'ROLE_CITIZEN' ? 'active' : ''}`}
              onClick={() => setCurrentRole('ROLE_CITIZEN')}
            >
              Citizen
            </button>
            <button 
              className={`role-btn ${currentRole === 'ROLE_WORKER' ? 'active' : ''}`}
              onClick={() => setCurrentRole('ROLE_WORKER')}
            >
              Field Worker
            </button>
            <button 
              className={`role-btn ${currentRole === 'ROLE_DEPT_MANAGER' ? 'active' : ''}`}
              onClick={() => setCurrentRole('ROLE_DEPT_MANAGER')}
            >
              Dept Manager
            </button>
            <button 
              className={`role-btn ${currentRole === 'ROLE_ADMIN' ? 'active' : ''}`}
              onClick={() => setCurrentRole('ROLE_ADMIN')}
            >
              City Admin
            </button>
          </div>
        </div>
      </header>

      {/* Main Workspace Layout */}
      <div className="workspace">
        {/* Navigation Sidebar */}
        <aside className="sidebar">
          <button className={`nav-item ${activeTab === 'dashboard' ? 'active' : ''}`} onClick={() => setActiveTab('dashboard')}>
            <span className="nav-item-icon">📊</span> Command Center
          </button>
          <button className={`nav-item ${activeTab === 'complaints' ? 'active' : ''}`} onClick={() => setActiveTab('complaints')}>
            <span className="nav-item-icon">📋</span> Complaints Portal
          </button>
          <button className={`nav-item ${activeTab === 'parking' ? 'active' : ''}`} onClick={() => setActiveTab('parking')}>
            <span className="nav-item-icon">🅿️</span> Smart Parking & QR
          </button>
          <button className={`nav-item ${activeTab === 'waste' ? 'active' : ''}`} onClick={() => setActiveTab('waste')}>
            <span className="nav-item-icon">🗑️</span> Waste Collection
          </button>
          <button className={`nav-item ${activeTab === 'traffic' ? 'active' : ''}`} onClick={() => setActiveTab('traffic')}>
            <span className="nav-item-icon">🚦</span> Traffic Signals
          </button>
          <button className={`nav-item ${activeTab === 'emergency' ? 'active' : ''}`} onClick={() => setActiveTab('emergency')}>
            <span className="nav-item-icon">🚨</span> Emergency SOS
          </button>
          <button className={`nav-item ${activeTab === 'lights' ? 'active' : ''}`} onClick={() => setActiveTab('lights')}>
            <span className="nav-item-icon">💡</span> Street Lighting
          </button>
          <button className={`nav-item ${activeTab === 'audit' ? 'active' : ''}`} onClick={() => setActiveTab('audit')}>
            <span className="nav-item-icon">🛡️</span> Audit Trail & Logs
          </button>
        </aside>

        {/* Dynamic View Container */}
        {renderView()}
      </div>
    </div>
  );
}
