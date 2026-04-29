import React, { useState } from 'react';
import { Link, useLocation, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext.jsx';
import './Navbar.css';

export default function Navbar() {
  const [open, setOpen] = useState(false);
  const location = useLocation();
  const navigate = useNavigate();
  const { user, logout, isLoggedIn } = useAuth();

  const links = [
    { path: '/', label: 'Home' },
    { path: '/stocks', label: 'Products' },
    { path: '/orders', label: 'Orders' },
    { path: '/cart', label: 'Cart' },
    { path: '/notifications', label: 'Notifications' },
  ];

  const handleLogout = () => {
    logout();
    navigate('/');
  };

  return (
    <nav className="navbar" id="main-nav">
      <div className="navbar-inner">
        <Link to="/" className="navbar-brand">
          <span className="brand-logo">Cartly</span>
        </Link>

        <div className="nav-search">
          <input type="text" placeholder="Explore unique finds..." id="search-input" />
          <button className="search-btn" id="search-btn">
            <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2.5" strokeLinecap="round" strokeLinejoin="round">
              <circle cx="11" cy="11" r="8"></circle>
              <line x1="21" y1="21" x2="16.65" y2="16.65"></line>
            </svg>
          </button>
        </div>

        <div className="nav-right">
          {isLoggedIn ? (
            <>
              <div className="nav-account">
                <span className="nav-greeting">Welcome, {user?.userName || 'User'}</span>
                <button className="nav-link-btn" onClick={handleLogout} id="logout-btn">Sign Out</button>
              </div>
              <Link to="/cart" className="nav-link-item nav-cart" title="View Cart">
                <div className="cart-icon-wrapper">
                  <svg width="22" height="22" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round">
                    <path d="M6 2L3 6v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2V6l-3-4Z"></path>
                    <line x1="3" y1="6" x2="21" y2="6"></line>
                    <path d="M16 10a4 4 0 0 1-8 0"></path>
                  </svg>
                </div>
              </Link>
            </>
          ) : (
            <Link to="/login" className="btn btn-primary" id="login-nav-btn">Sign In</Link>
          )}

          <button className="mobile-toggle" onClick={() => setOpen(!open)} id="mobile-menu-toggle">
            {open ? '✕' : '☰'}
          </button>
        </div>
      </div>

      <div className="nav-bottom">
        <div className="nav-bottom-inner">
          <ul className={`navbar-links ${open ? 'open' : ''}`}>
            {links.map((link) => (
              <li key={link.path}>
                <Link
                  to={link.path}
                  className={location.pathname === link.path ? 'active' : ''}
                  onClick={() => setOpen(false)}
                >
                  {link.label}
                </Link>
              </li>
            ))}
          </ul>
        </div>
      </div>
    </nav>
  );
}
