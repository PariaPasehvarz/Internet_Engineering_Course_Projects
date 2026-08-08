import React, { useState, useEffect } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import { toast } from 'react-toastify';
import axios from 'axios';
import './ProfileEditPage.css';

const ProfileEditPage = () => {
    const [formData, setFormData] = useState({ email: '', phoneNumber: '' });
    const [loading, setLoading] = useState(false);
    const navigate = useNavigate();

    useEffect(() => {
        const fetchProfile = async () => {
            try {
                const token = localStorage.getItem('token');
                const response = await axios.get('http://localhost:9092/api/user/profile', {
                    headers: { Authorization: `Bearer ${token}` }
                });
                setFormData({
                    email: response.data.email || '',
                    phoneNumber: response.data.phoneNumber || ''
                });
            } catch (error) {
                console.error("Error fetching profile", error);
                toast.error("Could not load profile details.");
            }
        };
        fetchProfile();
    }, []);

    const handleSubmit = async (e) => {
        e.preventDefault();
        setLoading(true);
        try {
            const token = localStorage.getItem('token');
            await axios.put('http://localhost:9092/api/user/update', formData, {
                headers: { Authorization: `Bearer ${token}` }
            });
            toast.success("Profile updated successfully!");
            navigate('/profile');
        } catch (error) {
            console.error("Error updating profile", error);
            toast.error("Failed to update profile. Ensure email/phone are unique.");
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="profile-edit-page">
            <header className="page-header">
                <h1>Edit Profile</h1>
                <p>Update your contact information securely.</p>
            </header>

            <form className="article-form" onSubmit={handleSubmit}>
                <div className="form-group">
                    <label>Email</label>
                    <input
                        type="email"
                        required
                        value={formData.email}
                        onChange={(e) => setFormData({...formData, email: e.target.value})}
                        placeholder="Enter your email"
                    />
                </div>

                <div className="form-group">
                    <label>Phone Number</label>
                    <input
                        type="text"
                        value={formData.phoneNumber}
                        onChange={(e) => setFormData({...formData, phoneNumber: e.target.value})}
                        placeholder="Enter your phone number"
                    />
                </div>

                <button type="submit" className="submit-btn" disabled={loading}>
                    {loading ? "Saving..." : "Save Changes"}
                </button>

                <div className="footer-actions" style={{ marginTop: '20px', textAlign: 'center' }}>
                    <Link to="/profile" className="secondary-button">← Cancel & Return</Link>
                </div>
            </form>
        </div>
    );
};

export default ProfileEditPage;