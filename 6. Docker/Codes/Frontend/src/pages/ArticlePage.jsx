import React, { useCallback } from 'react';
import { useParams, Link } from 'react-router-dom';
import { getArticleByTitle } from '../services/api';
import { useFetch } from '../hooks/useFetch';
import "./ArticlePage.css";

const ArticlePage = () => {
    const { title } = useParams();

    const fetcher = useCallback(() => getArticleByTitle(title), [title]);

    const { data: article, loading, error } = useFetch(fetcher, [title]);

    if (loading) return <div>Loading article details...</div>;
    if (error) return <div>Error: {error.message}</div>;
    if (!article) return <div>Article not found.</div>;

    return (
        <article className="article-page">
            {}
            <header className="article-header">
                <h1>{article.title}</h1>
            </header>

            {}
            <section className="summary-box">
                <h3>Summary</h3>
                <p>{article.summary}</p>
            </section>

            {}
            <section className="article-body">
                {article.body}
            </section>

            {article.references?.length > 0 && (
                <section className="references-section">
                    <h3>References</h3>
                    {}
                    <div className="references-grid">
                        {article.references.map((ref) => (
                            <Link
                                key={ref.id} // Use the unique ID from the database
                                to={`/article/${encodeURIComponent(ref.title)}`}
                                className="ref-item"
                            >
                                {ref.title}
                            </Link>
                        ))}
                    </div>
                </section>
            )}

            <div className="footer-actions">
                <Link to="/" className="secondary-button">← Return to Dashboard</Link>
            </div>
        </article>
    );
};

export default ArticlePage;