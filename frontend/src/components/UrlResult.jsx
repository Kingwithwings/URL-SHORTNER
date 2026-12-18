import { useState, useRef, useEffect } from "react";
import { getUrlStats } from "../api/urlApi";
function UrlResult({ result }) {

    const [copied, setCopied] = useState(false);
    const [clickCount, setClickCount] = useState(0);
    const timerRef = useRef(null);
    

    useEffect(() => {
        return () => clearTimeout(timerRef.current);
    }, []);

    if (!result) {
        return null;
    }

   const shortCode = result?.shortCode;

useEffect(() => {
    if (!shortCode) return;

    const fetchStats = async () => {
        try {
            const stats = await getUrlStats(shortCode);
            setClickCount(stats.clickCount);
        } catch (e) {
            console.error("Failed to fetch statistics", e);
        }
    };

    fetchStats();

    const intervalId = setInterval(fetchStats, 5000);

    return () => {
        clearInterval(intervalId);
    };

}, [shortCode]);

    const handleClick = async () => {
        try {
            await navigator.clipboard.writeText(
                result.shortUrl
            );

            setCopied(true);

            clearTimeout(timerRef.current);

            timerRef.current = setTimeout(() => {
                setCopied(false);
            }, 2000);

        } catch (e) {
            alert("Failed to copy URL");
        }
    };

    return (
        <div className="url-result">

            <p className="success-message">
                ✓ URL shortened successfully
            </p>

            <p className="result-label">
                Your shortened URL
            </p>

            <div className="result-box">

                <a
                    className="short-link"
                    href={result.shortUrl}
                    target="_blank"
                    rel="noopener noreferrer"
                >
                    {result.shortUrl}
                </a>

                <button
                    type="button"
                    className={`copy-btn ${copied ? "copied" : ""}`}
                    onClick={handleClick}
                >
                    {copied ? "✓ Copied!" : "Copy"}
                </button>

            </div>

            <div className="stats">
                <span className="stats-label">
                    Click count
                </span>

                <span className="stats-value">
                    {clickCount}
                </span>
            </div>

        </div>
    );
}

export default UrlResult;