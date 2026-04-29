import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import { useAuth } from '../context/AuthContext.jsx';
import api from '../api/axios.js';
import './Home.css';

export default function Home() {
  const { user, isLoggedIn } = useAuth();
  const [stocks, setStocks] = useState([]);
  const [loading, setLoading] = useState(true);

  // Mock data for demonstration when backend is not connected
  const mockStocks = [
    { stockId: 1, stockName: "Heritage Ceramic Vase", stockPrice: 1250, category: "Home Decor" },
    { stockId: 2, stockName: "Linen Throw Blanket", stockPrice: 2400, category: "Bedding" },
    { stockId: 3, stockName: "Artisan Coffee Mug", stockPrice: 450, category: "Kitchen" },
    { stockId: 4, stockName: "Hand-poured Soy Candle", stockPrice: 890, category: "Wellness" },
  ];

  useEffect(() => {
    const fetchStocks = async () => {
      try {
        const res = await api.get('/stocks/showData');
        setStocks(res.data);
      } catch (e) {
        console.warn("Backend not available, using mock data");
        setStocks(mockStocks);
      } finally {
        setLoading(false);
      }
    };
    fetchStocks();
  }, []);

  return (
    <div className="home-page">
      {/* Hero Section */}
      <section className="hero-section">
        <div className="hero-overlay"></div>
        <div className="hero-container">
          <div className="hero-content">
            <span className="hero-badge">New Collection 2026</span>
            <h1>Curated Essentials for <span className="text-accent">Modern Living</span></h1>
            <p>Discover a handpicked selection of premium products designed to elevate your everyday experiences.</p>
            <div className="hero-actions">
              <Link to="/stocks" className="btn btn-primary">Browse Collection</Link>
              {!isLoggedIn && <Link to="/login" className="btn btn-ghost">Create Account</Link>}
            </div>
          </div>
        </div>
      </section>

      <div className="page-container">
        {/* Features Section */}
        <section className="features-grid">
          <div className="feature-item">
            <div className="feature-icon">✨</div>
            <h3>Premium Quality</h3>
            <p>Every item is vetted for craftsmanship and durability.</p>
          </div>
          <div className="feature-item">
            <div className="feature-icon">🚚</div>
            <h3>Fast Shipping</h3>
            <p>Express delivery to your doorstep within 48 hours.</p>
          </div>
          <div className="feature-item">
            <div className="feature-icon">🛡️</div>
            <h3>Secure Payment</h3>
            <p>Your transactions are protected by industry-leading security.</p>
          </div>
        </section>

        {/* Categories / Promo Section */}
        <section className="promo-section">
          <div className="promo-card primary-promo">
            <div className="promo-content">
              <h3>Summer Essentials</h3>
              <p>Up to 40% off on selected items</p>
              <Link to="/stocks" className="promo-link">Explore Now →</Link>
            </div>
          </div>
          <div className="promo-secondary-grid">
            <div className="promo-card secondary-promo decor">
              <h3>Home Decor</h3>
              <Link to="/stocks" className="promo-link">View All</Link>
            </div>
            <div className="promo-card secondary-promo tech">
              <h3>Lifestyle</h3>
              <Link to="/stocks" className="promo-link">View All</Link>
            </div>
          </div>
        </section>

        {/* Featured Products */}
        <section className="home-section">
          <div className="section-header">
            <div>
              <span className="section-subtitle">Trending Now</span>
              <h2>Featured Products</h2>
            </div>
            <Link to="/stocks" className="view-all-link">View All Products →</Link>
          </div>
          
          {loading ? (
            <div className="spinner" />
          ) : (
            <div className="product-grid">
              {stocks.map((s) => (
                <div className="product-card" key={s.stockId}>
                  <div className="product-image">
                    <span className="product-tag">{s.category || 'New'}</span>
                    <div className="image-placeholder">🛍️</div>
                    <button className="add-quick-btn" title="Quick Add">+</button>
                  </div>
                  <div className="product-info">
                    <h3>{s.stockName}</h3>
                    <div className="product-meta">
                      <span className="product-price">₹{s.stockPrice}</span>
                      <div className="product-rating">
                        <span className="star">★</span> 4.8
                      </div>
                    </div>
                  </div>
                </div>
              ))}
            </div>
          )}
        </section>

        {/* Newsletter / CTA */}
        {!isLoggedIn && (
          <section className="cta-banner">
            <div className="cta-content">
              <h2>Join the Cartly Community</h2>
              <p>Sign up to get early access to new drops and exclusive member-only offers.</p>
              <Link to="/login" className="btn btn-secondary">Get Started Today</Link>
            </div>
          </section>
        )}
      </div>
    </div>
  );
}
