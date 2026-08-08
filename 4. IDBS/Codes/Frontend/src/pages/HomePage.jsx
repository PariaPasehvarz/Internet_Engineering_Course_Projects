import React, { useState, useCallback } from 'react';
import { Link } from 'react-router-dom';
import { getAllArticles, searchArticles } from '../services/api';
import { useFetch } from '../hooks/useFetch';
import ArticleCard from '../components/ArticleCard';
import SearchBar from '../components/SearchBar';
import './HomePage.css';

const HomePage = () => {
    const [query, setQuery] = useState('');

    const fetcher = useCallback(() =>
        query.trim() ? searchArticles(query) : getAllArticles(),
    [query]);

    const { data: articles, loading, error } = useFetch(fetcher, [query]);

    return (
        <div className="home-wrapper">
            <header className="hero-banner">
                {}
                <div className="banner-actions">
                    <Link to="/add" className="btn-add">+ Write Article</Link>
                </div>

                <h1>Explore Scientific Insights</h1>
                <p>Search through thousands of research summaries and articles.</p>

                <div className="search-container">
                    <SearchBar onSearch={(q) => setQuery(q)} />
                    {query && (
                        <button onClick={() => setQuery('')} className="btn-clear">
                            Clear Search
                        </button>
                    )}
                </div>
            </header>

            <main className="content-container">
                {loading && <div className="status-msg">Loading articles...</div>}

                {}
                {error && !loading && <div className="status-msg">Error: {error.message}</div>}

                {!loading && !error && (
                    <div className="article-grid">
                        {articles.length > 0 ? (
                            articles.map((article) => (
                                <ArticleCard key={article.id} article={article} />
                            ))
                        ) : (
                            <div className="empty-state">
                                <h3>{query ? 'No matching articles' : 'The library is empty'}</h3>
                                <p>
                                    {query
                                        ? `We couldn't find anything for "${query}". Try different keywords.`
                                        : "Be the first to share a research insight!"}
                                </p>

                                {query ? (
                                    <button onClick={() => setQuery('')} className="btn-reset">
                                        Clear Search
                                    </button>
                                ) : (
                                    <Link to="/add" className="btn-reset">
                                        Write First Article
                                    </Link>
                                )}
                            </div>
                        )}
                    </div>
                )}
            </main>
        </div>
    );
};

export default HomePage;