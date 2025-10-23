import React, {useEffect, useState} from "react";

export default function Programs() {
    const [workout, setWorkout] = useState(null);

    useEffect(() => {
        fetch("http://localhost:8002/api/workout")
            .then((res) => res.json())
            .then((data) => setWorkout(data))
            .catch((err) => console.error("Error fetching workout:", err));
    }, []);

    return (
        <div className="dashboard">
            <header className="dashboard-header">
                <h1>Workout programs</h1>
                <input type="text" placeholder="Search by goal or type"/>
            </header>

            <main className="main-content">
                {workout ? (
                    <div className="workout-card">
                        <h2>{workout.name}</h2>
                        <p>Goal: {workout.goal}</p>

                        {workout.days.map((day) => (
                            <div key={day.dayName} className="workout-day">
                                <h3>{day.dayName} Day</h3>
                                <div className="workout-grid">
                                    {Object.entries(day.exercises).map(([exerciseName, stats]) => (
                                        <div key={exerciseName} className="exercise-card">
                                            <h4>{exerciseName}</h4>
                                            <p>
                                                {stats.sets} sets x {stats.reps} reps
                                            </p>
                                            <p>{stats.kg} kg</p>
                                            {stats.minutes > 0 && <p>Duration: {stats.minutes} min</p>}
                                        </div>
                                    ))}
                                </div>
                            </div>
                        ))}
                    </div>
                ) : (
                    <p>Loading workouts...</p>
                )}
            </main>

        </div>
    )
};
