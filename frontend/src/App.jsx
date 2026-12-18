import { useState } from "react";
import UrlForm from "./components/UrlForm";
import UrlResult from "./components/UrlResult";
import { shortenUrl } from "./api/urlApi";
import "./App.css";

function App() {
    const [result, setResult] = useState(null);
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState("");

    const handleShorten = async (url, customAlias) => {
        setLoading(true);
        setError("");
        setResult(null);

        try {
            const response = await shortenUrl(url, customAlias);
            setResult(response);
        } catch (e) {
            setError(
                e.response?.data?.message ||
                "Failed to shorten URL"
            );
        } finally {
            setLoading(false);
        }
       
    };

    return (
        <div className="app">

            <nav className="navbar">
                <div className="logo">
                    <span className="logo-icon">🔗</span>
                    ShortLink
                </div>

                <span className="nav-tag">
                    URL Shortener
                </span>
            </nav>

            <main className="main-content">

                <section className="hero">
                    <h1>
                        Long links.
                        <br />
                        <span>Short solutions.</span>
                    </h1>

                    <p>
                        Transform lengthy URLs into short,
                        shareable links in seconds.
                    </p>
                </section>

                <section className="shortener-card">

                    <UrlForm
                        onShorten={handleShorten}
                        loading={loading}
                    />

                    {error && (
                        <p className="error" role="alert">
                            {error}
                        </p>
                    )}

                    <UrlResult
                        key={result?.shortCode}
                        result={result}
                    />

                </section>

                <section className="features">

                    <div className="feature">
                        <span className="feature-icon">⚡</span>
                        <h3>Lightning Fast</h3>
                        <p>Generate short links in seconds.</p>
                    </div>

                    <div className="feature">
                        <span className="feature-icon">📊</span>
                        <h3>Click Tracking</h3>
                        <p>Track visits to your shortened links.</p>
                    </div>

                    <div className="feature">
                        <span className="feature-icon">🔗</span>
                        <h3>Easy Sharing</h3>
                        <p>Clean links, ready to share anywhere.</p>
                    </div>

                </section>

            </main>

            <footer className="footer">
                Built with React, Spring Boot & PostgreSQL
            </footer>

        </div>
    );
}

export default App;