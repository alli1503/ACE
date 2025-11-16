import React, {useContext} from "react";
import {Link} from "react-router-dom";
import {UserContext} from "../components/UserContext.jsx";

export default function Home() {
    const {user} = useContext(UserContext);

    return (
        <div className="dashboard">
            <header className="dashboard-header">
                <h1>Home</h1>
                <p>Welcome back, {user?.username || "guest"}!</p>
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
    );
};