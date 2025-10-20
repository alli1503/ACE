import React from "react";

export default function Home () {
    return (
        <div className="dashboard">
            <header className="dashboard-header">
                <h1>Home</h1>
                <p>Welcome Back, user!</p>
            </header>

            <main className="main-content">
                <h2>Quick Actions</h2>
                <div className="button-container">
                    <button>Start new workout</button>
                    <button>View progress chart</button>
                </div>
            </main>
        </div>
    )
};