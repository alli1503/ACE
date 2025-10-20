import React from "react";

export default function Programs () {
    return (
        <div className="dashboard">
            <header className="dashboard-header">
                <h1>Workout programs</h1>
                <input type="text" value="Search by goal or type"/>
            </header>

            <main className="main-content">
                <div className="button-container">
                    <button>Push/Pull/Legs</button>
                    <button>HIIT</button>
                </div>
            </main>
        </div>
    )
};
