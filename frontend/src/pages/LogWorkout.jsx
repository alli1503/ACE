import React, {useEffect, useState} from "react";

export default function LogWorkout() {
    const [exercises, setExercises] = useState([]);
    const [workoutStarted, setWorkoutStarted] = useState(false);
    const [selectedExercise, setSelectedExercise] = useState("");
    const [sets, setSets] = useState("");
    const [reps, setReps] = useState("");
    const [weight, setWeight] = useState("");
    const [loggedExercises, setLoggedExercises] = useState([]);
    const [workoutName, setWorkoutName] = useState("");


    const [startTime, setStartTime] = useState(null);
    const [endTime, setEndTime] = useState(null);
    const [timePassed, setTimePassed] = useState(0);

    useEffect(() => {
        const fetchExercises = async () => {
            try {
                const res = await fetch("http://localhost:8100/api/exercise");
                const data = await res.json();
                setExercises(data);
            } catch (err) {
                console.error("Error fetching exercises: ", err);
            }
        }
        fetchExercises();
    }, []);

    useEffect(() => {
        let interval;
        if (workoutStarted && startTime) {
            interval = setInterval(() => {
                setTimePassed(Math.floor((Date.now() - startTime)/1000));
            }, 1000);
        }
        return () => clearInterval(interval);
    }, [workoutStarted, startTime]);

    const handleAddExercise = () => {
        if(!selectedExercise) return;

        const newEntry = {
            id: Date.now(),
            exerciseId: selectedExercise.id,
            name: selectedExercise.name,
            sets,
            reps, weight
        };

        setLoggedExercises([...loggedExercises, newEntry]);

        setSelectedExercise(null);
        setSets("");
        setReps("");
        setWeight("");
    }

    const handleStartWorkout = () => {
        const name = window.prompt("Name your workout (e.g. Push day):");
        if (!name) return;

        const now = Date.now();
        setWorkoutStarted(true);
        setStartTime(now);
        setEndTime(null);
        setTimePassed(0);
        setWorkoutName(name);
    }

    const handleEndWorkout = async () => {
        const now = Date.now();
        setWorkoutStarted(false);
        setEndTime(now);

        const duration = Math.floor((now - startTime) / 60000);
        const day = new Date(now).toLocaleString("en-US", { weekday: "long" });

        try {
            console.log("START POSTING WORKOUT");

            // create workout
            console.log("creating workout...");
            const workoutRes = await fetch("http://localhost:8100/api/workout", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({
                    name: workoutName,
                    goal: "Custom logged workout",
                }),
            });
            const workoutText = await workoutRes.text();
            console.log("workout response:", workoutRes.status, workoutText);

            if (!workoutRes.ok) throw new Error(`Workout failed: ${workoutText}`);

            const workout = JSON.parse(workoutText);
            const workoutId = workout.id;
            console.log("workout created with id:", workoutId);

            // create Session
            console.log("creating session...");
            const sessionRes = await fetch("http://localhost:8100/api/session", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({
                    day,
                    sessionType: "Custom session",
                    workoutId,
                }),
            });
            const sessionText = await sessionRes.text();
            console.log("session response:", sessionRes.status, sessionText);

            if (!sessionRes.ok) throw new Error(`Session failed: ${sessionText}`);

            const session = JSON.parse(sessionText);
            const sessionId = session.id;
            console.log("session created with id:", sessionId);

            // create stats
            console.log("creating stats for each exercise...");
            const statPromises = loggedExercises.map(async (ex) => {
                const res = await fetch("http://localhost:8100/api/stats", {
                    method: "POST",
                    headers: { "Content-Type": "application/json" },
                    body: JSON.stringify({
                        exerciseId: ex.exerciseId,
                        sessionId,
                        minutes: duration,
                        kg: parseFloat(ex.weight),
                        sets: parseInt(ex.sets),
                        reps: parseInt(ex.reps),
                    }),
                });
                const txt = await res.text();
                console.log(`Stat response for ${ex.name} and session id ${ex.getSession}:`, res.status, txt);
                if (!res.ok) throw new Error(`Stats failed for ${ex.name}: ${txt}`);
            });
            await Promise.all(statPromises);

            console.log("Starting to track the workout...");
            const trackerRes = await fetch("http://localhost:8100/api/tracker", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({
                    userId: 1,
                    sessionId,
                    date: new Date(),
                    timePassed,
                }),
            });
            const trackerText = await trackerRes.text();
            console.log("Tracker response:", trackerRes.status, trackerText);

            if (!workoutRes.ok) throw new Error(`Workout failed: ${workoutText}`);

            alert("Workout successfully logged!");
            setLoggedExercises([]);
        } catch (err) {
            console.error("Error posting workout:", err);
        }
    };

    const formatTime = (seconds) => {
        const hrs = Math.floor(seconds / 3600);
        const mins = Math.floor((seconds % 3600) / 60);
        const secs = seconds % 60;
        return `${hrs.toString().padStart(2, "0")}:${mins
            .toString()
            .padStart(2, "0")}:${secs.toString().padStart(2, "0")}`;
    };

    return (
        <div className="dashboard">
            <header className="dashboard-header">
                <h1>My Workout</h1>
            </header>

            {!workoutStarted ? (
                <div className="start-container">
                    <button onClick={handleStartWorkout}>Start workout</button>
                    {startTime && endTime && (
                        <div className="workout-summary">
                            <p>Start: {new Date(startTime).toLocaleTimeString()}</p>
                            <p>End: {new Date(endTime).toLocaleTimeString()}</p>
                            <p>Duration: {formatTime(Math.floor((endTime - startTime) / 1000))}</p>
                        </div>
                    )}
                </div>
            ) : (
                <main className="main-content">
                    <div className="workout-header">
                        <h2>{workoutName}</h2>
                        <div className="timer">
                            <span>{formatTime(timePassed)}</span>
                        </div>
                        <button className="end-button" onClick={handleEndWorkout}>
                            End workout
                        </button>
                    </div>

                    {/* Logged exercises */}
                    <div className="logged-exercises">
                        {loggedExercises.map((ex) => (
                            <div key={ex.id} className="exercise-card">
                                <strong>{ex.name}</strong> - {ex.sets}x{ex.reps} @ {ex.weight}kg
                            </div>
                        ))}
                    </div>

                    {/* Add new exercise form */}
                    <div className="add-exercise-form">
                        <select
                            className="select-container"
                            value={selectedExercise?.id || ""}
                            onChange={(e) => {
                                const exercise = exercises.find(ex => ex.id === parseInt(e.target.value));
                                setSelectedExercise(exercise);
                            }}
                        >
                            <option value="">Select exercise</option>
                            {exercises.length > 0 ? (
                                exercises.map((exercise) => (
                                    <option key={exercise.id} value={exercise.id}>
                                        {exercise.name}
                                    </option>
                                ))
                            ) : (
                                <option disabled>Loading exercises...</option>
                            )}
                        </select>

                        <form className="form-container">
                            <input
                                type="text"
                                placeholder="Sets"
                                value={sets}
                                onChange={(e) => setSets(e.target.value)}
                            />
                            <input
                                type="text"
                                placeholder="Reps"
                                value={reps}
                                onChange={(e) => setReps(e.target.value)}
                            />
                            <input
                                type="text"
                                placeholder="Weight"
                                value={weight}
                                onChange={(e) => setWeight(e.target.value)}
                            />
                        </form>

                        <button type="button" onClick={handleAddExercise}>
                            Add Exercise
                        </button>
                    </div>
                </main>
            )}
        </div>
    );
}