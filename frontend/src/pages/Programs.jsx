import React, {useEffect, useState} from "react";

export default function Programs() {
    const [workouts, setWorkouts] = useState([]);
    const [exerciseMap, setExerciseMap] = useState({});

    useEffect(() => {
        fetch("http://localhost:8100/api/workout")
            .then(res => res.json())
            .then(data => setWorkouts(data))
            .catch(err => console.error("Error fetching workout:", err));
        fetch("http://localhost:8100/api/exercise")
            .then(res => res.json())
            .then(data => {
                const map = {};
                data.forEach(ex => map[ex.id] = ex.name);
                setExerciseMap(map);
            });
    }, []);

    return (
        <div className="dashboard">
            <header className="dashboard-header">
                <h1>Workout programs</h1>
                <input type="text" placeholder="Search by goal or type"/>
            </header>

            <main className="main-content">
                {workouts.length > 0 ? (
                    workouts.map(workout => (
                        <div className="workout-card">
                            <h2>{workout.name}</h2>
                            <p>Goal: {workout.goal}</p>

                            {workout.sessions?.map(session => (
                                <div key={session.sessionType} className="workout-day-card"
                                     onClick={() => navigate(`/session/${session.sessionType}`, {state: {session}})}>
                                    <h3>{session.sessionType}</h3>
                                    <div className="workout-grid">
                                        {session.exercises?.map(stat => (
                                            <div key={stat.id} className="exercise-card">
                                                <h4>{exerciseMap[stat.exerciseId] || "Loading..."}</h4>

                                                <p>{stat.sets} sets x {stat.reps} reps</p>
                                                <p>{stat.kg} kg</p>
                                                {stat.minutes > 0 && <p>Duration: {stat.minutes} min</p>}
                                            </div>
                                        ))}
                                    </div>
                                </div>
                            ))}
                        </div>
                    ))
                ) : (
                    <p>Loading workouts...</p>
                )}
            </main>

        </div>
    )
};
