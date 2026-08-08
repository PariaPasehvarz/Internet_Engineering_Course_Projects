const BASE_URL = 'http://localhost:9092/api/articles';

export const getAllArticles = async () => {
    const response = await fetch(BASE_URL);
    if (!response.ok) throw new Error('Failed to fetch articles');
    return response.json();
};

export const getArticleByTitle = async (title) => {
    const response = await fetch(`${BASE_URL}/${encodeURIComponent(title)}`);
    if (!response.ok) throw new Error('Article not found');
    return response.json();
};

export const createArticle = async (articleData) => {
    const response = await fetch(BASE_URL, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify(articleData),
    });

    if (!response.ok) {
        throw new Error('Failed to create article');
    }
    return response.json();
};

export const searchArticles = async (query) => {
    const response = await fetch(`http://localhost:9092/api/articles/search?q=${encodeURIComponent(query)}`);
    if (!response.ok) throw new Error('Search failed');
    return await response.json();
};