import React, { useState, useContext } from 'react';
import axios from 'axios';
import { AuthContext } from '../context/AuthContext';
import { useNavigate, Link } from 'react-router-dom';
import { toast } from 'react-toastify';
import './LoginPage.css';
import api from '../services/api'; 

const LoginPage = () => {
    const [username, setUsername] = useState('');
    const [password, setPassword] = useState('');
    const { login } = useContext(AuthContext);
    const navigate = useNavigate();

    const handleLogin = async (e) => {
        e.preventDefault();
        try {
            const response = await api.post('/auth/login', {
                username,
                password
            });

            login(response.data);
            toast.success("Login successful!");
            navigate('/');
        } catch (error) {
            if (error.response && error.response.status === 401) {
                toast.error("Incorrect username or password. Please try again.");
            } else if (error.request) {
                toast.error("Unable to connect to the server. Please check if the backend is running.");
            } else {
                toast.error("An unexpected error occurred during login.");
            }
        }
    };

    return (
        <div className="auth-page">
            <h2>Welcome Back</h2>
            <form onSubmit={handleLogin} className="auth-form">
                <input
                    type="text"
                    placeholder="Username"
                    value={username}
                    onChange={(e) => setUsername(e.target.value)}
                    required
                />
                <input
                    type="password"
                    placeholder="Password"
                    value={password}
                    onChange={(e) => setPassword(e.target.value)}
                    required
                />
                <button type="submit">Login</button>
            </form>
            <p>
                <strong>Don't have an account?</strong> <Link to="/register">Register in Article Hub</Link>
            </p>
        </div>
    );
};

export default LoginPage;