import { useState } from "react";

function UrlForm({ onShorten, loading }) {

    const [originalUrl, setOriginalUrl] = useState("");
    const [customAlias, setCustomAlias] = useState("");

    const handleSubmit = (e) => {
        e.preventDefault();

        if (!originalUrl.trim() || loading) {
            return;
        }

        onShorten(originalUrl.trim(), customAlias.trim());
    };

    return (
        <form
            className="url-form"
            onSubmit={handleSubmit}
        >
            <label
                className="input-label"
                htmlFor="original-url"
            >
                Enter your long URL
            </label>

            <input
                id="original-url"
                className="url-input"
                type="url"
                value={originalUrl}
                onChange={(e) =>
                    setOriginalUrl(e.target.value)
                }
                placeholder="https://www.example.com/long-url"
                required
            />

             <label
                className="input-label"
                htmlFor="original-url"
            >
                Enter your Custom Alias (Optional)
            </label>

            <input
                id="original-url"
                className="url-input"
                type="text"
                value={customAlias}
                onChange={(e) =>
                    setCustomAlias(e.target.value)
                }
                placeholder="mygoogle"
                
            />



            <button
                className="shorten-btn"
                type="submit"
                disabled={loading || !originalUrl.trim()}
            >
                {loading
                    ? "Shortening..."
                    : "Shorten URL →"}
            </button>
        </form>
    );
}

export default UrlForm;