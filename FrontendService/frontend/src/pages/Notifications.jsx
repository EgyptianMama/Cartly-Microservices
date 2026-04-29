import React, { useState, useEffect } from 'react';
import api from '../api/axios.js';
import './Notifications.css';

export default function Notifications() {
  const [notifications, setNotifications] = useState([]);
  const [loading, setLoading] = useState(true);
  const [filter, setFilter] = useState('');

  const fetchAll = async () => {
    try {
      setLoading(true);
      const res = await api.get('/notifications');
      setNotifications(res.data);
    } catch (e) {
      console.warn("Backend not available, showing demo notifications");
      setNotifications([
        { id: 1, subject: "Order #5001 Shipped", recipientEmail: "alex@example.com", status: "SENT", createdAt: new Date().toISOString() },
        { id: 2, subject: "Welcome to Cartly!", recipientEmail: "alex@example.com", status: "SENT", createdAt: new Date(Date.now() - 86400000).toISOString() }
      ]);
    }
    finally { setLoading(false); }
  };

  const fetchByEmail = async (email) => {
    if (!email) { fetchAll(); return; }
    try {
      setLoading(true);
      const res = await api.get(`/notifications/email/${encodeURIComponent(email)}`);
      setNotifications(res.data);
    } catch (e) { console.error(e); }
    finally { setLoading(false); }
  };

  useEffect(() => { fetchAll(); }, []);

  const handleSearch = (e) => {
    e.preventDefault();
    fetchByEmail(filter);
  };

  const formatTime = (ts) => {
    if (!ts) return '';
    const d = new Date(ts);
    return d.toLocaleDateString('en-IN', { day: 'numeric', month: 'short', year: 'numeric' }) + ' · ' +
           d.toLocaleTimeString('en-IN', { hour: '2-digit', minute: '2-digit' });
  };

  return (
    <div className="page-container">
      <header className="notif-header">
        <span className="section-subtitle">Stay Updated</span>
        <h1>Notifications</h1>
        <p>Manage and track all alerts and communications sent to your account.</p>
      </header>

      <div className="notif-filters-bar card">
        <form className="notif-filters" onSubmit={handleSearch}>
          <div className="search-box">
            <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2.5" strokeLinecap="round" strokeLinejoin="round">
              <circle cx="11" cy="11" r="8"></circle>
              <line x1="21" y1="21" x2="16.65" y2="16.65"></line>
            </svg>
            <input value={filter} onChange={e => setFilter(e.target.value)} placeholder="Search by recipient email..." />
          </div>
          <button type="submit" className="btn btn-primary">Filter</button>
          <button type="button" className="btn btn-ghost" onClick={() => { setFilter(''); fetchAll(); }}>Reset</button>
        </form>
      </div>

      {loading ? <div className="spinner" /> : notifications.length === 0 ? (
        <div className="card empty-state">
          <div className="empty-icon">🔔</div>
          <h3>No notifications found</h3>
          <p>Alerts regarding your orders and payments will appear here.</p>
        </div>
      ) : (
        <div className="notif-list">
          {notifications.map((n) => (
            <div className="card notif-card-item" key={n.id}>
              <div className="notif-icon-box">
                <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round">
                  <path d="M18 8A6 6 0 0 0 6 8c0 7-3 9-3 9h18s-3-2-3-9"></path>
                  <path d="M13.73 21a2 2 0 0 1-3.46 0"></path>
                </svg>
              </div>
              <div className="notif-info">
                <h4>{n.subject}</h4>
                <p className="notif-email-addr">{n.recipientEmail}</p>
                <div className="notif-time-badge">{formatTime(n.createdAt)}</div>
              </div>
              <div className="notif-status-side">
                <span className={`badge badge-${n.status === 'SENT' ? 'success' : 'danger'}`}>{n.status}</span>
              </div>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}
