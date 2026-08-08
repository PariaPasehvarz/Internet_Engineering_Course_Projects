import React, { useState, useEffect } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import { getAllArticles, createArticle } from '../services/api';
import { useMutation } from '../hooks/useMutation';
import { toast } from 'react-toastify';
import "./AddArticlePage.css";

const AddArticlePage = () => {
    const [allArticles, setAllArticles] = useState([]);
    const [formData, setFormData] = useState({ title: '', summary: '', body: '', references: [] });
    const navigate = useNavigate();

    useEffect(() => {
        getAllArticles().then(setAllArticles).catch(() => toast.error("Could not load references"));
    }, []);

    const { execute: submitArticle, loading: isSubmitting } = useMutation(createArticle);

    const handleChange = ({ target: { name, value } }) => {
        setFormData(prev => ({ ...prev, [name]: value }));
    };

    const toggleReference = (title) => {
        setFormData(prev => ({
            ...prev,
            references: prev.references.includes(title)
                ? prev.references.filter(r => r !== title)
                : [...prev.references, title]
        }));
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            await submitArticle(formData);
            toast.success("Article created successfully!");
            navigate('/');
        } catch (error) {
            toast.error("Failed to create article.");
        }
    };

    return (
        <div className="add-article-page">
            <header className="page-header">
                <h1>Submit New Article</h1>
                <p>Share your research with the scientific community.</p>
            </header>

            <form className="article-form" onSubmit={handleSubmit}>
                <div className="form-group">
                    <label>Title</label>
                    <input name="title" required value={formData.title} onChange={handleChange} placeholder="Enter article title" />
                </div>

                <div className="form-group">
                    <label>Summary</label>
                    <textarea name="summary" required value={formData.summary} onChange={handleChange} placeholder="Brief abstract..." />
                </div>

                <div className="form-group">
                    <label>Full Content</label>
                    <textarea name="body" required value={formData.body} onChange={handleChange} placeholder="Write the main content here..." />
                </div>

                <div className="form-group">
                    <label>Select References</label>
                    <div className="reference-list">
                        {allArticles.map(art => (
                            <label key={art.title} className="ref-checkbox">
                                <input
                                    type="checkbox"
                                    checked={formData.references.includes(art.title)}
                                    onChange={() => toggleReference(art.title)}
                                />
                                {art.title}
                            </label>
                        ))}
                    </div>
                </div>

                <button type="submit" className="submit-btn" disabled={isSubmitting}>
                    {isSubmitting ? "Submitting..." : "Publish Article"}
                </button>

                <div className="footer-actions" style={{ marginTop: '20px', textAlign: 'center' }}>
                    <Link to="/" className="secondary-button">← Return to Dashboard</Link>
                </div>
            </form>
        </div>

    );
};

export default AddArticlePage;