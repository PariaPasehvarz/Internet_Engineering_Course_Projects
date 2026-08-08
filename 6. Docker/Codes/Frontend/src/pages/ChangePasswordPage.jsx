import React, { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import { toast } from 'react-toastify';
import axios from 'axios';
import './ChangePasswordPage.css';
import api from '../services/api'; 

const ChangePasswordPage = () => {
    const [formData, setFormData] = useState({ oldPassword: '', newPassword: '' });
    const [loading, setLoading] = useState(false);
    const navigate = useNavigate();

    const handleSubmit = async (e) => {
        e.preventDefault();
        setLoading(true);
        try {
            const token = localStorage.getItem('token');
            await api.post('/user/change-password', formData, {
                headers: { Authorization: `Bearer ${token}` }
            });
            toast.success("Password changed successfully!");
            navigate('/profile');
        } catch (error) {
            console.error("Error changing password", error);
            toast.error("Failed to change password. Ensure your old password is correct.");
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="change-password-page">
            <header className="page-header">
                <h1>Change Password</h1>
                <p>Ensure your account is using a secure password.</p>
            </header>

            <form className="article-form" onSubmit={handleSubmit}>
                <div className="form-group">
                    <label>Current Password</label>
                    <input
                        type="password"
                        value={formData.oldPassword}
                        onChange={(e) => setFormData({...formData, oldPassword: e.target.value})}
                        placeholder="Enter current password"
                        required
                    />
                </div>

                <div className="form-group">
                    <label>New Password</label>
                    <input
                        type="password"
                        value={formData.newPassword}
                        onChange={(e) => setFormData({...formData, newPassword: e.target.value})}
                        placeholder="Enter new password"
                        required
                    />
                </div>

                <button type="submit" className="submit-btn" disabled={loading}>
                    {loading ? "Updating..." : "Update Password"}
                </button>

                <div className="footer-actions" style={{ marginTop: '20px', textAlign: 'center' }}>
                    <Link to="/profile" className="secondary-button">← Cancel & Return</Link>
                </div>
            </form>
        </div>
    );
};

export default ChangePasswordPage;