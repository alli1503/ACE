import React from "react";

export default function Progress () {
    return (
        <div className="dashboard">
            <header className="dashboard-header">
                <h1>Progress</h1>
                <p>Progress Chart</p>
            </header>

            <main className="main-content">
                <h2>History</h2>
                <table className="progress-table">
                    <thead>
                    <tr>
                        <th>Date</th>
                        <th>Program</th>
                        <th>Volume</th>
                        <th>Duration</th>
                    </tr>
                    </thead>
                    <tbody>
                    <tr>
                        <td>October 13</td>
                        <td>Legs B</td>
                        <td>10,500 kg</td>
                        <td>05 min</td>
                    </tr>
                    <tr>
                        <td>October 11</td>
                        <td>Push A</td>
                        <td>12,400 kg</td>
                        <td>70 min</td>
                    </tr>
                    </tbody>
                </table>
            </main>
        </div>
    )
};
