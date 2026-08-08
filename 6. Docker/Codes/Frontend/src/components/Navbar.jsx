import { useContext } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { AuthContext } from '../context/AuthContext';
import './Navbar.css';

const Navbar = () => {
    const { token, logout } = useContext(AuthContext);
    const navigate = useNavigate();

    const handleLogout = () => {
        logout();
        navigate('/login');
    };

    return (
        <nav className="navbar">
            <div className="nav-brand">Scientific Hub</div>
            <ul className="nav-links">
                <li><Link to="/">Home</Link></li>

                {token ? (
                    <>
                        <li><Link to="/profile">Profile</Link></li>
                        <li><Link to="/add">Submit Article</Link></li>
                        <li><button onClick={handleLogout} className="nav-btn">Logout</button></li>
                    </>
                ) : (
                    <>
                        <li><Link to="/register">Register</Link></li>
                        <li><Link to="/login" className="nav-btn">Login</Link></li>
                    </>
                )}
            </ul>
        </nav>
    );
};

export default Navbar;