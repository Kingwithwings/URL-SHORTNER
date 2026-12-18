import axios from "axios";

const api = axios.create({
    baseURL: import.meta.env.VITE_API_BASE_URL
});

export const shortenUrl = async (originalUrl, customAlias) => {

    const payload = { originalUrl };

if (customAlias?.trim()) {
    payload.customAlias = customAlias.trim();
}

    const response = await api.post("/urls", payload);

    return response.data;
};

export const getUrlStats = async (shortCode) => {
    const response = await api.get(`/urls/${shortCode}/stats`);
    return response.data;
};