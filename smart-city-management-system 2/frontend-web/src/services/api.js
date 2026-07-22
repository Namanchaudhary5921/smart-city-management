// Smart City REST API Service Client with Seamless Hybrid Live/Fallback Mode

const API_BASE = '/api/v1';

let initialComplaints = [
  {
    id: 1,
    title: 'Overflowing Garbage Bin near City Park',
    description: 'The main waste bin near the park south entrance has been overflowing for 2 days causing odor issues.',
    category: 'Sanitation',
    severity: 'HIGH',
    status: 'IN_PROGRESS',
    submittedBy: { fullName: 'Alice Cooper', username: 'citizen_alice' },
    assignedTo: { fullName: 'Dave Miller', username: 'worker_dave' },
    department: 'Sanitation Dept',
    locationAddress: '104 Park Avenue, Zone 4',
    createdAt: '2026-07-22T10:30:00'
  },
  {
    id: 2,
    title: 'Deep Pothole on 5th Avenue Intersection',
    description: 'Hazardous pothole causing traffic slowdowns and potential vehicle axle damage.',
    category: 'Roads',
    severity: 'CRITICAL',
    status: 'ASSIGNED',
    submittedBy: { fullName: 'Bob Dylan', username: 'citizen_bob' },
    assignedTo: { fullName: 'Sarah Jenkins', username: 'worker_sarah' },
    department: 'Transportation Dept',
    locationAddress: '5th Ave & 23rd St Crossroad',
    createdAt: '2026-07-22T11:15:00'
  },
  {
    id: 3,
    title: 'Broken Streetlight on Elm Street',
    description: 'Streetlight bulb flickering and unlit at night, creating unsafe pedestrian walkway.',
    category: 'Electricity',
    severity: 'MEDIUM',
    status: 'SUBMITTED',
    submittedBy: { fullName: 'Alice Cooper', username: 'citizen_alice' },
    assignedTo: null,
    department: 'Electrical Grid Dept',
    locationAddress: '88 Elm Street, West Ward',
    createdAt: '2026-07-22T12:00:00'
  }
];

let initialParkingLots = [
  { id: 1, name: 'Metro Central Garage', location: 'Downtown Center Plaza', totalSpots: 150, availableSpots: 42, hourlyRate: 4.50, status: 'ACTIVE' },
  { id: 2, name: 'Financial District Underground', location: 'Wall St & Broadway', totalSpots: 300, availableSpots: 89, hourlyRate: 6.00, status: 'ACTIVE' },
  { id: 3, name: 'Waterfront Deck A', location: 'Pier 17 Esplanade', totalSpots: 100, availableSpots: 8, hourlyRate: 3.50, status: 'ACTIVE' },
  { id: 4, name: 'Civic Center North Lot', location: 'City Hall Square', totalSpots: 80, availableSpots: 0, hourlyRate: 5.00, status: 'ACTIVE' }
];

let initialWasteBins = [
  { id: 1, binCode: 'BIN-101', location: 'Central Park Main Gate', fillLevel: 92, status: 'CRITICAL', capacityLiters: 200 },
  { id: 2, binCode: 'BIN-102', location: 'Broadway & 42nd St', fillLevel: 78, status: 'NEAR_FULL', capacityLiters: 200 },
  { id: 3, binCode: 'BIN-103', location: 'Union Square North', fillLevel: 45, status: 'OK', capacityLiters: 150 },
  { id: 4, binCode: 'BIN-104', location: 'Grand Central Station', fillLevel: 30, status: 'OK', capacityLiters: 300 },
  { id: 5, binCode: 'BIN-105', location: 'Hudson Yards Promenade', fillLevel: 95, status: 'CRITICAL', capacityLiters: 200 }
];

let initialTrafficIntersections = [
  { id: 1, intersectionName: 'Times Square Crossing', location: '7th Ave & 45th St', signalStatus: 'GREEN', congestionLevel: 'HIGH', activeIncidentsCount: 1 },
  { id: 2, intersectionName: 'Grand Central Terminal Arterial', location: 'Park Ave & 42nd St', signalStatus: 'RED', congestionLevel: 'MODERATE', activeIncidentsCount: 0 },
  { id: 3, intersectionName: 'Lincoln Tunnel Approach', location: '10th Ave & 39th St', signalStatus: 'YELLOW', congestionLevel: 'SEVERE', activeIncidentsCount: 2 }
];

let initialEmergencySos = [
  { id: 1, sosCode: 'SOS-90812', type: 'MEDICAL', description: 'Pedestrian collapse near bus terminal', locationAddress: 'Port Authority Bus Terminal', status: 'DISPATCHED', responderUnit: 'Ambulance Unit 402', createdAt: '2026-07-22T13:10:00' },
  { id: 2, sosCode: 'SOS-44109', type: 'FIRE', description: 'Transformer spark and smoke detected', locationAddress: 'Industrial Park Building 12', status: 'TRIGGERED', responderUnit: 'Engine Co 18', createdAt: '2026-07-22T14:05:00' }
];

let initialStreetLights = [
  { id: 1, gridCode: 'GRID-DOWNTOWN-01', zoneName: 'Downtown Business District', totalLights: 500, activeLights: 498, operationalStatus: 'ON', energyConsumptionKwh: 1240.50 },
  { id: 2, gridCode: 'GRID-PARKWAY-02', zoneName: 'North Riverside Parkway', totalLights: 350, activeLights: 350, operationalStatus: 'AUTOMATIC', energyConsumptionKwh: 890.20 },
  { id: 3, gridCode: 'GRID-INDUSTRIAL-03', zoneName: 'East Industrial Zone', totalLights: 280, activeLights: 260, operationalStatus: 'FAULT', energyConsumptionKwh: 650.00 }
];

let initialAuditLogs = [
  { id: 1, username: 'admin', userRole: 'ROLE_ADMIN', action: 'SYSTEM_BOOT', entityName: 'Platform', entityId: 'SYS-1', details: 'Initialized Enterprise Monolith Engine', timestamp: '2026-07-22T08:00:00' },
  { id: 2, username: 'manager_sanitation', userRole: 'ROLE_DEPT_MANAGER', action: 'COMPLAINT_ASSIGN_WORKER', entityName: 'Complaint', entityId: '1', details: 'Assigned worker_dave to complaint #1', timestamp: '2026-07-22T10:45:00' },
  { id: 3, username: 'citizen_alice', userRole: 'ROLE_CITIZEN', action: 'PARKING_RESERVE', entityName: 'ParkingTicket', entityId: 'TKT-99', details: 'Reserved slot at Metro Central Garage', timestamp: '2026-07-22T11:20:00' }
];

export async function fetchAnalyticsSummary() {
  try {
    const res = await fetch(`${API_BASE}/analytics/summary`);
    if (res.ok) return await res.json();
  } catch (e) {
    // Fallback mode
  }
  return {
    totalComplaints: initialComplaints.length,
    openComplaints: initialComplaints.filter(c => c.status !== 'RESOLVED' && c.status !== 'VERIFIED').length,
    resolvedComplaints: initialComplaints.filter(c => c.status === 'RESOLVED' || c.status === 'VERIFIED').length,
    totalParkingLots: initialParkingLots.length,
    totalParkingSpots: initialParkingLots.reduce((acc, p) => acc + p.totalSpots, 0),
    availableParkingSpots: initialParkingLots.reduce((acc, p) => acc + p.availableSpots, 0),
    totalWasteBins: initialWasteBins.length,
    criticalWasteBins: initialWasteBins.filter(b => b.status === 'CRITICAL').length,
    activeEmergencyAlerts: initialEmergencySos.filter(s => s.status !== 'CLOSED').length,
    totalStreetLightGrids: initialStreetLights.length
  };
}

export async function fetchComplaints() {
  try {
    const res = await fetch(`${API_BASE}/complaints`);
    if (res.ok) return await res.json();
  } catch (e) {}
  return [...initialComplaints];
}

export async function createComplaint(complaintData) {
  try {
    const res = await fetch(`${API_BASE}/complaints`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(complaintData)
    });
    if (res.ok) return await res.json();
  } catch (e) {}

  const newComplaint = {
    id: Date.now(),
    ...complaintData,
    status: 'SUBMITTED',
    submittedBy: { fullName: 'Current User', username: 'current_user' },
    assignedTo: null,
    createdAt: new Date().toISOString()
  };
  initialComplaints.unshift(newComplaint);
  return newComplaint;
}

export async function assignWorker(complaintId, workerId) {
  try {
    const res = await fetch(`${API_BASE}/complaints/${complaintId}/assign`, {
      method: 'PUT',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ workerId })
    });
    if (res.ok) return await res.json();
  } catch (e) {}

  const comp = initialComplaints.find(c => c.id === complaintId);
  if (comp) {
    comp.status = 'ASSIGNED';
    comp.assignedTo = { fullName: 'Assigned Worker', username: 'worker_dave' };
  }
  return comp;
}

export async function updateComplaintStatus(complaintId, status, resolutionNotes) {
  try {
    const res = await fetch(`${API_BASE}/complaints/${complaintId}/status`, {
      method: 'PUT',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ status, resolutionNotes })
    });
    if (res.ok) return await res.json();
  } catch (e) {}

  const comp = initialComplaints.find(c => c.id === complaintId);
  if (comp) {
    comp.status = status;
    if (resolutionNotes) comp.resolutionNotes = resolutionNotes;
  }
  return comp;
}

export async function fetchParkingLots() {
  try {
    const res = await fetch(`${API_BASE}/parking/lots`);
    if (res.ok) return await res.json();
  } catch (e) {}
  return [...initialParkingLots];
}

export async function reserveParking(reservationData) {
  try {
    const res = await fetch(`${API_BASE}/parking/reserve`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(reservationData)
    });
    if (res.ok) return await res.json();
  } catch (e) {}

  const lot = initialParkingLots.find(p => p.id === Number(reservationData.parkingLotId));
  if (lot && lot.availableSpots > 0) {
    lot.availableSpots -= 1;
  }
  const ticketNumber = 'SCT-' + Math.random().toString(36).substring(2, 9).toUpperCase();
  return {
    id: Date.now(),
    ticketNumber,
    qrCodeData: JSON.stringify({ ticket: ticketNumber, lot: lot ? lot.name : 'Central Garage', vehicle: reservationData.vehicleNumber }),
    parkingLot: lot,
    vehicleNumber: reservationData.vehicleNumber,
    startTime: new Date().toISOString(),
    endTime: new Date(Date.now() + 7200000).toISOString(),
    fee: lot ? lot.hourlyRate * 2 : 9.00,
    status: 'ACTIVE'
  };
}

export async function fetchWasteBins() {
  try {
    const res = await fetch(`${API_BASE}/waste/bins`);
    if (res.ok) return await res.json();
  } catch (e) {}
  return [...initialWasteBins];
}

export async function updateWasteFill(binId, fillLevel) {
  try {
    const res = await fetch(`${API_BASE}/waste/bins/${binId}/telemetry`, {
      method: 'PUT',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ fillLevel })
    });
    if (res.ok) return await res.json();
  } catch (e) {}

  const bin = initialWasteBins.find(b => b.id === binId);
  if (bin) {
    bin.fillLevel = fillLevel;
    bin.status = fillLevel >= 90 ? 'CRITICAL' : fillLevel >= 70 ? 'NEAR_FULL' : 'OK';
  }
  return bin;
}

export async function fetchTraffic() {
  try {
    const res = await fetch(`${API_BASE}/traffic/intersections`);
    if (res.ok) return await res.json();
  } catch (e) {}
  return [...initialTrafficIntersections];
}

export async function updateTrafficSignal(id, signalStatus, congestionLevel) {
  try {
    const res = await fetch(`${API_BASE}/traffic/intersections/${id}?signalStatus=${signalStatus}&congestionLevel=${congestionLevel}`, {
      method: 'PUT'
    });
    if (res.ok) return await res.json();
  } catch (e) {}

  const item = initialTrafficIntersections.find(t => t.id === id);
  if (item) {
    if (signalStatus) item.signalStatus = signalStatus;
    if (congestionLevel) item.congestionLevel = congestionLevel;
  }
  return item;
}

export async function fetchEmergencyAlerts() {
  try {
    const res = await fetch(`${API_BASE}/emergency/sos`);
    if (res.ok) return await res.json();
  } catch (e) {}
  return [...initialEmergencySos];
}

export async function triggerSos(sosData) {
  try {
    const res = await fetch(`${API_BASE}/emergency/sos/trigger`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(sosData)
    });
    if (res.ok) return await res.json();
  } catch (e) {}

  const newSos = {
    id: Date.now(),
    sosCode: 'SOS-' + Math.floor(10000 + Math.random() * 90000),
    ...sosData,
    status: 'TRIGGERED',
    responderUnit: 'Dispatching Unit...',
    createdAt: new Date().toISOString()
  };
  initialEmergencySos.unshift(newSos);
  return newSos;
}

export async function fetchStreetLights() {
  try {
    const res = await fetch(`${API_BASE}/lighting/grids`);
    if (res.ok) return await res.json();
  } catch (e) {}
  return [...initialStreetLights];
}

export async function toggleStreetLight(id, status) {
  try {
    const res = await fetch(`${API_BASE}/lighting/grids/${id}/toggle?status=${status}`, { method: 'PUT' });
    if (res.ok) return await res.json();
  } catch (e) {}

  const grid = initialStreetLights.find(g => g.id === id);
  if (grid) {
    grid.operationalStatus = status;
  }
  return grid;
}

export async function fetchAuditLogs() {
  try {
    const res = await fetch(`${API_BASE}/audit/logs`);
    if (res.ok) return await res.json();
  } catch (e) {}
  return [...initialAuditLogs];
}
