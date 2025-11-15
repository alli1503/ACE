import React, {useEffect, useState} from "react";
import MyBarChart from "../components/Chart.jsx";

export default function Progress () {
    const [progressData, setProgressdata] = useState([]);
    const [exercises, setExercises] = useState([]);
    const [selectedExercise, setSelectedExercise] = useState("");
    const [loading, setLoading] = useState(false);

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
        if (!selectedExercise) return;
        const fetchProgress = async () => {
            try {
                setLoading(true);
                const res = await fetch(`http://localhost:8100/api/progress/1/${selectedExercise}`);
                // change user to dynamic user later when it's fully functional
                const data = await res.json();
                setProgressdata(data);
            } catch (err) {
                console.error("error fetching progress:", err);
            } finally {
                setLoading(false);
            }
        };

        fetchProgress();
    }, [selectedExercise]);

    return (
        <div className="dashboard">
            <header className="dashboard-header">
                <h1>Progress</h1>
                <p>Choose an exercise:</p>
                <select
                    className="select-container"
                    value={selectedExercise}
                    onChange={(e) => setSelectedExercise(e.target.value)}
                >
                    <option value="">Select an exercise</option>
                    {exercises.map((ex) => (
                        <option key={ex.id} value={ex.id}>
                            {ex.name}
                        </option>
                    ))}
                </select>
            </header>

            <main className="main-content">
                {loading && <p>Loading progress...</p>}

                {!loading && progressData.length > 0 && (
                    <>
                        <h2>History</h2>
                        <table className="progress-table">
                            <thead>
                            <tr>
                                <th>Date</th>
                                <th>Program</th>
                                <th>Volume</th>
                                <th>Duration</th>
                                <th>1 Rep Max</th>
                            </tr>
                            </thead>
                            <tbody>
                            {progressData.map((p, index) => (
                                <tr key={index}>
                                    <td>{p.date}</td>
                                    <td>{p.exerciseId}</td>
                                    <td>{p.totalVolume} kg</td>
                                    <td>{p.duration}</td>
                                    <td>{p.oneRepMaxEstimate}</td>
                                </tr>
                            ))}
                            </tbody>
                        </table>

                        <h2>Monthly activity</h2>
                        <div className="graph">
                            <MyBarChart selectedExercise = {selectedExercise}/>
                        </div>
                    </>
                )}
            </main>
        </div>
    )
}
