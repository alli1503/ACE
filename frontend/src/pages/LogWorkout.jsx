import React, {useEffect, useState} from "react";

export default function LogWorkout() {
    const [exercises, setExercises] = useState([]);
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


    return (
        <div className="dashboard">
            <header className="dashboard-header">
                <h1>Log Workout</h1>
            </header>

            <main className="main-content">
                <h2>Exercises</h2>
                <select className="select-container">
                    {exercises.length > 0 ? (
                        exercises.map((exercises) => (
                        <option key={exercises.id} value={exercises.name}>
                            {exercises.name}
                        </option>
                    ))
                    ) : (
                        <option disabled>Loading exercises...</option>
                    )}
                </select>
                <form className="form-container">
                    <input type="text" id="sets" placeholder="Sets"/><br/>
                    <input type="text" id="reps" placeholder="Reps"/><br/>
                </form>
            </main>
        </div>
    )
};