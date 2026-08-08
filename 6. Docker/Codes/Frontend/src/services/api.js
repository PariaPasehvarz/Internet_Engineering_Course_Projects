import axios from 'axios';

const api = axios.create({ 
    baseURL: '/api' 
});

export default api;

api.interceptors.request.use((config) => {
    const token = localStorage.getItem('token');
    if (token) {
        config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
});

export const getAllArticles = async () => {
    const response = await api.get('/articles');
    return response.data;
};

export const getArticleByTitle = async (title) => {
    const response = await api.get(`/articles/${encodeURIComponent(title)}`);
    return response.data;
};

export const createArticle = async (articleData) => {
    const response = await api.post('/articles', articleData);
    return response.data;
};

export const searchArticles = async (query) => {
    const response = await api.get('/articles/search', {
        params: { q: query }
    });
    return response.data;
};
