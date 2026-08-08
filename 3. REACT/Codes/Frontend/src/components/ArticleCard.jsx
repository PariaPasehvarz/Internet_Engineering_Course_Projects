import React from 'react';
import { Link } from 'react-router-dom';
import "./ArticleCard.css";

const ArticleCard = ({ article }) => (
  <div className="article-card">
    {}
    <div className="article-meta">
      <span>{new Date(article.createdAt).toLocaleDateString(undefined, {
        year: 'numeric',
        month: 'short',
        day: 'numeric'
      })}</span>
    </div>

    <h3>{article.title}</h3>
    <p>{article.summary}</p>

    <div style={{ marginTop: '20px' }}>
      <Link to={`/article/${encodeURIComponent(article.title)}`}>Read More</Link>
    </div>
  </div>
);

export default ArticleCard;