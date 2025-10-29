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
                const res = await fetch("http://localhost:8001/api/exercise");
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
            name: selectedExercise,
            sets,
            reps, weight
        };

        setLoggedExercises([...loggedExercises, newEntry]);

        setSelectedExercise("");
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

    const handleEndWorkout = () => {
        const now = Date.now();
        setWorkoutStarted(false);
        setEndTime(now);

        const duration = Math.floor((now - startTime) / 1000);

        //tests
        console.log("start time:", new Date(startTime).toLocaleTimeString());
        console.log("end time: ", new Date(now).toLocaleTimeString());
        console.log("duration", duration);
        console.log(loggedExercises);

        //SHOULD SEND TO BACKEND LATER
        setLoggedExercises([]);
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
                <h1>Log Workout</h1>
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
                            value={selectedExercise}
                            onChange={(e) => setSelectedExercise(e.target.value)}
                        >
                            <option value="">Select exercise</option>
                            {exercises.length > 0 ? (
                                exercises.map((exercise) => (
                                    <option key={exercise.id} value={exercise.name}>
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