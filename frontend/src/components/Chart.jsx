import ReactDOM from 'react-dom'
import React from 'react'
import {Bar} from 'react-chartjs-2'
import {Chart, registerables} from 'chart.js'
import {Chart as ChartJS} from 'chart.js'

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
        x: { display: false, },
        y: {
            grid: { display: true, },
            border: { display: false, },
            ticks: { display: false, },
        },
    },
}

const months = [
    'January', 'February', 'March', 'April', 'May', 'June',
    'July', 'August', 'September', 'October', 'November', 'December',
]

const currentMonth = new Date().getMonth()
const lastTwelveMonths = Array.from({ length: 12 }, (_, i) => {
    const monthIndex = (currentMonth - 11 + i + 12) % 12
    return months[monthIndex]
})

// Generate sample data
const graphData = Array.from({ length: 12 }, () => Math.floor(Math.random() * 12))

export const data = {
    title: 'Workouts',
    labels: lastTwelveMonths,
    datasets: [
        {
            label: 'Workouts',
            backgroundColor: '#e03a3a',
            data: graphData,
            barPercentage: 1,
            borderRadius: 10,
            borderSkipped: false,
        },
    ],
}

const BarGraph = () => {
    return (
        <div className="bar-graph-container">
            <Bar data={data} options={options} />
        </div>
    )
}

export default BarGraph