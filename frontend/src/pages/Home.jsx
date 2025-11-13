import React, {useEffect, useState} from "react";
import {Link} from "react-router-dom";

export default function Home() {
    const [user, setUser] = useState("");

    /*
    useEffect(() => {
        fetch("http://localhost:8010/api/auth/user", {
            credentials: "include",
            headers: { "Content-Type": "application/json" },
        })
            .then(res => res.json())
            .then(data => setUser(JSON.stringify(data)))
            .catch(err => console.error("Error fetching user:", err));
    }, []);
*/

    useEffect(() => {
        fetch("http://localhost:8100/api/auth/user", {
            credentials: "include",
            headers: { "Content-Type": "application/json" },
        })
            .then(res => res.json())
            .then(data => {
                console.log("User data from server:", data); // <-- add this
                setUser(data); // <-- store as object
            })
            .catch(err => console.error("Error fetching user:", err));
    }, []);

    return (
        <div className="dashboard">
            <header className="dashboard-header">
                <h1>Home</h1>
                <p>Welcome Back, {user.username || "unauthorized guest"}!</p>
            </header>

            <main className="main-content">
                <h2>Quick Actions</h2>
                <div className="button-container">
                    <Link to="/programs">
                        <button>Start new workout</button>
                    </Link>
                    <Link to="/progress">
                        <button>View progress chart</button>
                    </Link>
                </div>
            </main>
        </div>
    )
};