import React from "react";
import {Routes, Route} from "react-router-dom";
import Home from "./pages/Home";
import Programs from "./pages/Programs";
import LogWorkout from "./pages/LogWorkout";
import Navbar from "./components/Navbar";
import Progress from "./pages/Progress";
import LogIn from "./pages/LogIn.jsx";
import StartSession from "./pages/StartSession.jsx";
import ProtectedRoute from "./components/ProtectedRoute.jsx";

export default function App() {
    return (
        <div className="app-root">
            <Navbar/>
            <main className="container">
                <Routes>
                    <Route path="/" element={<LogIn/>}/>
                    <Route path="/home" element={<ProtectedRoute><Home/></ProtectedRoute>}/>
                    <Route path="/programs" element={<ProtectedRoute><Programs/></ProtectedRoute>}/>
                    <Route path="/log" element={<ProtectedRoute><LogWorkout/></ProtectedRoute>}/>
                    <Route path="/progress" element={<ProtectedRoute><Progress/></ProtectedRoute>}/>
                    <Route path="/session/:sessionType" element={<ProtectedRoute><StartSession/></ProtectedRoute>}/>
                </Routes>
            </main>
        </div>
    );
}
