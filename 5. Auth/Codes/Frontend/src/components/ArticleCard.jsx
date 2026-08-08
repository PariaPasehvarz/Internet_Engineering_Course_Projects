import React from 'react';
import { Link } from 'react-router-dom';
import "./ArticleCard.css";

const ArticleCard = ({ article }) => {
  const truncateText = (text, maxLength = 80) => {
    if (!text) return "";
    return text.length > maxLength ? `${text.substring(0, maxLength)}...` : text;
  };

  return (
    <div className="article-card">
      <div className="article-meta">
        <span>{new Date(article.createdAt).toLocaleDateString(undefined, {
          year: 'numeric',
          month: 'short',
          day: 'numeric'
        })}</span>
      </div>

      <h3>{article.title}</h3>
      <p>{truncateText(article.summary)}</p>

      <div className="card-footer">
        <Link to={`/article/${encodeURIComponent(article.title)}`}>Read More</Link>
      </div>
    </div>
  );
};

export default ArticleCard;