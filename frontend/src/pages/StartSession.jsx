import React, {useEffect, useState} from "react";
import {useLocation, useNavigate} from "react-router-dom";


export default function StartSession() {
    const {state} = useLocation();
    const session = state?.session;
    const navigate = useNavigate();
    console.log("SESSION RECEIVED:", session);

    const [exerciseMap, setExerciseMap] = useState({});
    const [loggedExercises, setLoggedExercises] = useState([]);
    const [workoutStarted, setWorkoutStarted] = useState(false);
    const [startTime, setStartTime] = useState(null);
    const [timePassed, setTimePassed] = useState(0);

    useEffect(() => {
        const fetchExercises = async () => {
            try {
                const res = await fetch("http://localhost:8100/api/exercise");
                const data = await res.json();
                const map = {};
                data.forEach(ex => map[ex.id] = ex.name);
                setExerciseMap(map);

                if (session?.exercisestats) {
                    setLoggedExercises(
                        session.exercisestats.map((ex) => ({
                            ...ex,
                            sets: ex.sets ?? "",
                            reps: ex.reps ?? "",
                            weight: ex.kg ?? "",
                            exerciseId: ex.exerciseId,
                            id: ex.id ?? ex.exerciseId,
                        }))
                    );
                }

            } catch (err) {
                console.error("Error fetching exercises:", err);
            }
        }
        fetchExercises();
    }, [session]);

    useEffect(() => {
        let interval;
        if (workoutStarted && startTime) {
            interval = setInterval(() => {
                setTimePassed(Math.floor((Date.now() - startTime) / 1000));
            }, 1000);
        }
        return () => clearInterval(interval);
    }, [workoutStarted, startTime]);

    const handleStart = () => {
        setWorkoutStarted(true);
        setStartTime(Date.now());
        setTimePassed(0);
    };

    const handleEnd = async () => {
        setWorkoutStarted(false);
        const duration = Math.floor((Date.now() - startTime) / 60000);
        const date = new Date().toISOString().split("T")[0];

        try {

            const statPromises = loggedExercises.map((ex) =>
                fetch(`http://localhost:8100/api/stats/${ex.id}`, {
                    method: "PUT",
                    headers: {"Content-Type": "application/json"},
                    body: JSON.stringify({
                        id: ex.id,
                        exerciseId: ex.exerciseId,
                        sessionId: session.id,
                        minutes: duration,
                        kg: parseFloat(ex.weight),
                        sets: parseInt(ex.sets),
                        reps: parseInt(ex.reps),
                    }),
                })
            );
            await Promise.all(statPromises);

            await fetch("http://localhost:8100/api/tracker", {
                method: "POST",
                headers: {"Content-Type": "application/json"},
                body: JSON.stringify({
                    userId: 1,
                    sessionId: session?.id,
                    date,
                    duration,
                }),
            });

            alert("Session logged!");
        } catch (err) {
            console.error("Error logging session:", err);
        }

        setLoggedExercises([]);
        navigate("/programs");
    };

    const updateExercise = (id, field, value) => {
        setLoggedExercises((prev) =>
            prev.map((ex) => (ex.id === id ? {...ex, [field]: value} : ex))
        );
    };

    const formatTime = (seconds) => {
        const hrs = Math.floor(seconds / 3600);
        const mins = Math.floor((seconds % 3600) / 60);
        const secs = seconds % 60;
        return `${hrs.toString().padStart(2, "0")}:${mins
            .toString()
            .padStart(2, "0")}:${secs.toString().padStart(2, "0")}`;
    };
    console.log("loggedExercises array:", loggedExercises);

    return (
        <div className="dashboard">
            <header className="dashboard-header">
                <h1>{session.sessionType}</h1>
            </header>

            {!workoutStarted ? (
                <div className="start-container">
                    <button onClick={handleStart}>Start Session</button>
                </div>
            ) : (
                <main className="main-content">
                    <div className="workout-header">
                        <div className="timer">{formatTime(timePassed)}</div>
                        <button className="end-button" onClick={handleEnd}>
                            End Session
                        </button>
                    </div>

                    {loggedExercises.map((ex) => (
                        <div key={ex.id} className="exercise-card">
                            {console.log("Logged exercise:", ex)}
                            <h3>{exerciseMap[ex.exerciseId]}</h3>
                            <input
                                type="number"
                                placeholder="Sets"
                                value={ex.sets}
                                onChange={(e) => updateExercise(ex.id, "sets", e.target.value)}
                            />
                            <input
                                type="number"
                                placeholder="Reps"
                                value={ex.reps}
                                onChange={(e) => updateExercise(ex.id, "reps", e.target.value)}
                            />
                            <input
                                type="number"
                                placeholder="Weight"
                                value={ex.weight}
                                onChange={(e) => updateExercise(ex.id, "weight", e.target.value)}
                            />
                        </div>
                    ))}
                </main>
            )}
        </div>
    );
}
