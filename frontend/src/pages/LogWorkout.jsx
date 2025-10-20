import React from "react";

export default function LogWorkout () {
    return (
        <div className="dashboard">
            <header className="dashboard-header">
                <h1>Log Workout</h1>
            </header>

            <main className="main-content">
                <h2>Exercises</h2>
                <select className="select-container">
                    <option name="squats">Squats</option>
                    <option name="deadlift">Deadlift</option>
                    <option name="bench press">Bench Press</option>
                    <option name="bicecurl">Bicep curl</option>
                </select>
                <form className="form-container">
                    <input type="text" id="sets" value="Sets"/><br/>
                    <input type="text" id="reps" value="Reps"/><br/>
                </form>
            </main>
        </div>
    )
};