import React from "react";
import { Routes, Route } from "react-router-dom";
import Home from "./pages/Home";
import Programs from "./pages/Programs";
import LogWorkout from "./pages/LogWorkout";
import Navbar from "./components/Navbar";
import Progress from "./pages/Progress";
import LogIn from "./pages/LogIn.jsx";

export default function App() {
    return (
        <div className="app-root">
            <Navbar />
            <main className="container">
                <Routes>
                    <Route path="/" element={<LogIn />} />
                    <Route path="/home" element={<Home />} />
                    <Route path="/programs" element={<Programs />} />
                    <Route path="/log" element={<LogWorkout />} />
                    <Route path="/progress" element={<Progress />} />
                </Routes>
            </main>
        </div>
    );
}
