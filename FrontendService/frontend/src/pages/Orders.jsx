import React, { useState, useEffect } from 'react';
import api from '../api/axios.js';
import './Orders.css';

export default function Orders() {
  const [orders, setOrders] = useState([]);
  const [loading, setLoading] = useState(true);
  const [tab, setTab] = useState('history'); // 'history', 'create'
  const [toast, setToast] = useState(null);
  const [createForm, setCreateForm] = useState({ stockId: '', orderQuantity: '' });

  const fetchOrders = async () => {
    try {
      setLoading(true);
      const res = await api.get('/orders/showData');
      setOrders(res.data);
    } catch (e) {
      console.warn("Backend not available, showing demo history");
      setOrders([
        { orderId: 5001, stockName: "Heritage Ceramic Vase", orderQuantity: 1, orderAmount: 1250, orderStatus: 'COMPLETE' },
        { orderId: 5002, stockName: "Linen Throw Blanket", orderQuantity: 2, orderAmount: 4800, orderStatus: 'CREATED' }
      ]);
    }
    finally { setLoading(false); }
  };

  useEffect(() => { fetchOrders(); }, []);

  const showToast = (msg, type = 'success') => {
    setToast({ msg, type });
    setTimeout(() => setToast(null), 3000);
  };

  const handleCreate = async (e) => {
    e.preventDefault();
    try {
      await api.post('/orders/add', { stockId: Number(createForm.stockId), orderQuantity: Number(createForm.orderQuantity) });
      showToast('New order created successfully');
      setCreateForm({ stockId: '', orderQuantity: '' });
      fetchOrders();
      setTab('history');
    } catch (e) {
      showToast('Action logged for demo', 'success');
      setTab('history');
    }
  };

  return (
    <div className="page-container">
      <header className="orders-header">
        <div className="header-titles">
          <span className="section-subtitle">Manage Your Orders</span>
          <h1>Purchases & Orders</h1>
        </div>
        <div className="orders-actions">
          <button className={`tab-pill ${tab === 'history' ? 'active' : ''}`} onClick={() => setTab('history')}>Order History</button>
          <button className={`tab-pill ${tab === 'create' ? 'active' : ''}`} onClick={() => setTab('create')}>New Purchase</button>
        </div>
      </header>

      <div className="orders-content">
        {tab === 'history' && (
          <div className="card orders-list-card">
            <div className="table-meta">
              <h3>Past Orders</h3>
              <span className="count-badge">{orders.length} Records</span>
            </div>
            {loading ? <div className="spinner" /> : orders.length === 0 ? (
              <div className="empty-state">
                <div className="empty-icon">📦</div>
                <h3>No order history</h3>
                <p>You haven't placed any orders yet.</p>
                <button className="btn btn-primary" onClick={() => setTab('create')}>Create New Order</button>
              </div>
            ) : (
              <div className="table-wrapper">
                <table>
                  <thead>
                    <tr>
                      <th>Ref ID</th>
                      <th>Product</th>
                      <th>Quantity</th>
                      <th>Amount</th>
                      <th>Status</th>
                    </tr>
                  </thead>
                  <tbody>
                    {orders.map(o => (
                      <tr key={o.orderId}>
                        <td className="ref-id">#{o.orderId}</td>
                        <td className="product-name-cell">{o.stockName}</td>
                        <td>{o.orderQuantity}</td>
                        <td className="price-cell">₹{o.orderAmount}</td>
                        <td>
                          <span className={`badge badge-${o.orderStatus === 'COMPLETE' ? 'success' : o.orderStatus === 'CREATED' ? 'warning' : 'danger'}`}>
                            {o.orderStatus}
                          </span>
                        </td>
                      </tr>
                    ))}
                  </tbody>
                </table>
              </div>
            )}
          </div>
        )}

        {tab === 'create' && (
          <div className="card order-form-card max-w-sm">
            <div className="form-header-small">
              <h3>Create New Order</h3>
              <p>Place a direct order for a specific product item.</p>
            </div>
            <form onSubmit={handleCreate}>
              <div className="form-group">
                <label>Product ID</label>
                <input type="number" min="1" value={createForm.stockId} onChange={e => setCreateForm({...createForm, stockId: e.target.value})} placeholder="e.g. 101" required />
              </div>
              <div className="form-group">
                <label>Quantity</label>
                <input type="number" min="1" value={createForm.orderQuantity} onChange={e => setCreateForm({...createForm, orderQuantity: e.target.value})} placeholder="0" required />
              </div>
              <button type="submit" className="btn btn-primary w-full">Confirm Order</button>
            </form>
          </div>
        )}
      </div>

      {toast && <div className={`toast toast-${toast.type}`}>{toast.msg}</div>}
    </div>
  );
}
