import React, { useEffect, useState } from 'react';
import axios from 'axios';
import { useNavigate, Link } from 'react-router-dom';
import './ProfilePage.css';
import api from '../services/api'; 

const ProfilePage = () => {
    const [user, setUser] = useState(null);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);
    const navigate = useNavigate();

    useEffect(() => {
        const fetchProfile = async () => {
            try {
                const token = localStorage.getItem('token');
                const response = await api.get('/user/profile', {
                    headers: { Authorization: `Bearer ${token}` }
                });
                setUser(response.data);
            } catch (err) {
                console.error("Error fetching profile", err);
                setError("Failed to load profile data.");
            } finally {
                setLoading(false);
            }
        };

        fetchProfile();
    }, []);

    if (loading) return <div className="loading-state">Loading...</div>;
    if (error) return <div className="error-state">{error}</div>;
    if (!user) return <div className="not-found-state">No user data found.</div>;

    const safeArticles = Array.isArray(user.articles) ? user.articles : [];

    return (
        <div className="profile-page">
            <header className="page-header">
                <h1>User Profile</h1>
                <p>Manage your account details and view your published research.</p>
            </header>

            <div className="profile-card">
                <div className="user-info">
                    <p><strong>Username:</strong> {user.username}</p>
                    <p><strong>Email:</strong> {user.email}</p>
                    <p><strong>Phone:</strong> {user.phoneNumber || "Not provided"}</p>
                </div>

                <div className="profile-actions-top">
                    <button className="secondary-btn" onClick={() => navigate('/edit-profile')}>Edit Email & Phone</button>
                    <button className="secondary-btn" onClick={() => navigate('/change-password')}>Change Password</button>
                </div>
            </div>

            <section className="published-section">
                <h3>My Published Articles</h3>
                {safeArticles.length === 0 ? (
                    <p className="no-articles">You haven't published any articles yet.</p>
                ) : (
                    <div className="article-list-grid">
                        {safeArticles.map(article => (
                            <div
                                key={article.id}
                                className="profile-article-card"
                                onClick={() => navigate(`/article/${article.id}`)}
                            >
                                <h4>{article.title}</h4>
                                <p>{article.summary ? `${article.summary.substring(0, 80)}...` : "No summary available."}</p>
                            </div>
                        ))}
                    </div>
                )}
            </section>

            <div className="footer-actions" style={{ marginTop: '30px', textAlign: 'center' }}>
                <button className="danger-btn" onClick={() => {
                    localStorage.removeItem('token');
                    navigate('/login');
                }}>Logout</button>
                <div style={{ marginTop: '15px' }}>
                    <Link to="/" className="secondary-button">← Return to Dashboard</Link>
                </div>
            </div>
        </div>
    );
};

export default ProfilePage;