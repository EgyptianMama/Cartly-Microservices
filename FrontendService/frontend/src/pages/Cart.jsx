import React, { useState, useEffect } from 'react';
import { useAuth } from '../context/AuthContext.jsx';
import api from '../api/axios.js';
import './Cart.css';

export default function Cart() {
  const { user } = useAuth();
  const userId = user?.userName || 'demo-user';

  const [cart, setCart] = useState(null);
  const [loading, setLoading] = useState(true);
  const [toast, setToast] = useState(null);

  // Mock data for demo
  const sampleCart = {
    items: [
      { id: 1, stockId: 101, stockName: "Heritage Ceramic Vase", price: 1250, quantity: 1, totalPrice: 1250 },
      { id: 2, stockId: 102, stockName: "Linen Throw Blanket", price: 2400, quantity: 1, totalPrice: 2400 }
    ],
    totalAmount: 3650,
    totalItems: 2
  };

  const fetchCart = async () => {
    try {
      setLoading(true);
      const res = await api.get(`/cart/${userId}`);
      setCart(res.data);
    } catch (e) {
      console.warn("Backend not available, using sample cart");
      setCart(sampleCart);
    }
    finally { setLoading(false); }
  };

  useEffect(() => { fetchCart(); }, []);

  const showToast = (msg, type = 'success') => { setToast({ msg, type }); setTimeout(() => setToast(null), 3000); };

  const updateQty = async (stockId, qty) => {
    if (qty < 1) return;
    try {
      await api.put(`/cart/${userId}/item/${stockId}?quantity=${qty}`);
      fetchCart();
    } catch (e) { showToast('Action logged for demo', 'success'); }
  };

  const removeItem = async (stockId) => {
    try {
      await api.delete(`/cart/${userId}/item/${stockId}`);
      showToast('Item removed from bag');
      fetchCart();
    } catch (e) { showToast('Action logged for demo', 'success'); }
  };

  return (
    <div className="page-container">
      <header className="cart-header">
        <h1>Your Shopping Bag</h1>
        <p>Review your items before we prepare your package.</p>
      </header>

      {loading ? <div className="spinner" /> : (
        <div className="cart-layout">
          <div className="cart-main">
            {(!cart || cart.items.length === 0) ? (
              <div className="card empty-state">
                <div className="empty-icon">🛍️</div>
                <h3>Your bag is empty</h3>
                <p>Looks like you haven't added any unique finds yet.</p>
                <button className="btn btn-primary" onClick={() => window.location.href = '/'}>Start Shopping</button>
              </div>
            ) : (
              <div className="cart-items-list">
                {cart.items.map(item => (
                  <div className="card cart-item-card" key={item.id}>
                    <div className="item-visual">
                      <div className="item-thumb">🎁</div>
                    </div>
                    <div className="item-details">
                      <div className="item-info-top">
                        <span className="item-category">Product #{item.stockId}</span>
                        <h3>{item.stockName}</h3>
                      </div>
                      <div className="item-controls">
                        <div className="qty-selector">
                          <button onClick={() => updateQty(item.stockId, item.quantity - 1)}>−</button>
                          <span>{item.quantity}</span>
                          <button onClick={() => updateQty(item.stockId, item.quantity + 1)}>+</button>
                        </div>
                        <button className="btn-remove" onClick={() => removeItem(item.stockId)}>Remove</button>
                      </div>
                    </div>
                    <div className="item-price-side">
                      <span className="unit-price">₹{item.price} each</span>
                      <span className="total-item-price">₹{item.totalPrice}</span>
                    </div>
                  </div>
                ))}
              </div>
            )}
          </div>

          <aside className="cart-summary-side">
            <div className="card summary-card">
              <h3>Order Summary</h3>
              <div className="summary-details">
                <div className="summary-line">
                  <span>Subtotal ({cart?.totalItems || 0} items)</span>
                  <span>₹{cart?.totalAmount || 0}</span>
                </div>
                <div className="summary-line">
                  <span>Shipping</span>
                  <span className="text-free">Calculated at next step</span>
                </div>
                <div className="summary-line total">
                  <span>Estimated Total</span>
                  <span>₹{cart?.totalAmount || 0}</span>
                </div>
              </div>
              <button className="btn btn-primary w-full checkout-btn" disabled={!cart || cart.items.length === 0}>
                Checkout Now
              </button>
              <div className="trust-badges">
                <span>Secure Checkout</span>
                <span>30-Day Returns</span>
              </div>
            </div>
          </aside>
        </div>
      )}
      {toast && <div className={`toast toast-${toast.type}`}>{toast.msg}</div>}
    </div>
  );
}
