import React, {useEffect, useState} from 'react'
import {Bar} from 'react-chartjs-2'
import {Chart, registerables} from 'chart.js'

Chart.register(...registerables)

export const options = {
    responsive: true,
    plugins: {
        legend: { display: false, },
        title: { display: false, },

        tooltip: {
            callbacks: {
                title: () => '',
                label:  (context) => {
                    const label = context.dataset.label || ''
                    const value = context.parsed.y ?? 0

                    return `${value} ${label}`
                },
            },
            usePointStyle: false,
            showShadow: true,
        },
    },
    scales: {
        x: {
            display: true,
            ticks: {
                color: "#999",
                font: {size:10},
                callback: function(_, index) {
                    return this.chart.data.labels[index].charAt(0);
                }
            },
            grid: { display: false }
        },
        y: {
            grid: { display: true, },
            border: { display: false, },
            ticks: { display: false, },
        }
    }
}

const months = [
    'January', 'February', 'March', 'April', 'May', 'June',
    'July', 'August', 'September', 'October', 'November', 'December',
];


const BarGraph = ({ selectedExercise }) => {
    const [chartData, setChartData] = useState(null);

    useEffect(() => {
        fetchWorkoutHistory();
    }, []);

    const fetchWorkoutHistory = async () => {
        try {
            const res = await fetch(`http://localhost:8006/api/progress/1/${selectedExercise}`);
            const tracker = await res.json();

            const now = new Date();
            const workoutCount = new Array(12).fill(0);

            tracker.forEach((entry) => {
                const date = new Date(entry.date);
                const diffMonths =
                    (now.getFullYear() - date.getFullYear()) * 12 +
                    (now.getMonth() - date.getMonth());

                if (diffMonths >= 0 && diffMonths < 12) {
                    // Flip index so oldest -> first, newest -> last
                    workoutCount[11 - diffMonths]++;
                }
            });
            const currentMonth = new Date().getMonth()
            const lastTwelveMonths = Array.from({ length: 12 }, (_, i) => {
                const monthIndex = (currentMonth - 11 + i + 12) % 12;
                return months[monthIndex];
            });

            setChartData({
                labels: lastTwelveMonths,
                datasets: [
                    {
                        label: "workouts",
                        backgroundColor: "#e03a3a",
                        data: workoutCount,
                        barPercentage: 1,
                        borderRadius: 10,
                        borderSkipped: false,
                    },
                ],
            });
        } catch(err){
            console.error("Error loading workout history", err);
        }
    }

    if (!chartData) return <p>Loading graph...</p>;

    return (
        <div className="bar-graph-container">
            <Bar data={chartData} options={options} />
        </div>
    );
};

export default BarGraph