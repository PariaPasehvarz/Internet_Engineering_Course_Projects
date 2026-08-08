import React, { useState } from 'react';
import axios from 'axios';
import { toast } from 'react-toastify';
import { useNavigate, Link } from 'react-router-dom';
import './RegisterPage.css';
import api from '../services/api'; 

const RegisterPage = () => {
    const [formData, setFormData] = useState({ username: '', password: '', email: '', phone: '' });
    const navigate = useNavigate();

    const handleChange = (e) => {
        setFormData({ ...formData, [e.target.name]: e.target.value });
    };

    const handleRegister = async (e) => {
        e.preventDefault();

        if (!formData.email && !formData.phone) {
            toast.error("Please provide either an Email or a Phone number.");
            return;
        }

        const passwordRegex = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d).{6,}$/;
        if (!passwordRegex.test(formData.password)) {
            toast.error("Password must be at least 6 characters and include uppercase, lowercase, and a number.");
            return;
        }

        try {
            await api.post('/auth/register', formData);
            toast.success("Registration successful! Please log in.");
            navigate('/login');
        } catch (error) {
            toast.error("Registration failed. Please ensure your username/email/phone are unique.");
        }
    };

    return (
        <div className="auth-page">
            <h2>Create Account</h2>
            <form onSubmit={handleRegister} className="auth-form">
                <input name="username" placeholder="Username" required onChange={handleChange} />
                <input name="email" type="email" placeholder="Email" onChange={handleChange} />
                <input name="phone" type="tel" placeholder="Phone Number" onChange={handleChange} />
                <input name="password" type="password" placeholder="Password" required onChange={handleChange} />
                <button type="submit">Register</button>
            </form>
            <p>
                <strong>Already have an account?</strong> <Link to="/login">Login here</Link>
            </p>
        </div>
    );
};

export default RegisterPage;