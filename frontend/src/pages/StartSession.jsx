import { useLocation } from "react-router-dom";

export default function StartSession() {
    const { state } = useLocation();
    const session = state?.session;

    return (
        <div className="dashboard">
            <header className="dashboard-header">
                <h1>{session?.sessionType}</h1>
            </header>

            <main className="main-content">
                    <div className="exercise-card">
                        <p> Reps Sets kg</p>
                    </div>
                ))
            </main>
        </div>
    );
}
