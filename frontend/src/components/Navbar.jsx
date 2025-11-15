import React from "react";
import {Link} from "react-router-dom";

export default function Navbar () {
    return (
        <nav className="navbar">
            <div className="logo">
                <span className="logo-red">ACE</span>
                <span className="logo-white">FITNESS</span>
            </div>
            <div className="nav-links">
                <Link to="/home">Home</Link>
                <Link to="/programs">Workout Plans</Link>
                <Link to="/log">My Workout</Link>
                <Link to="/progress">Progress</Link>
            </div>
        </nav>
    )
};