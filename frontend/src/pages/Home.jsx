import React, {useContext, useEffect, useState} from "react";
import {Link} from "react-router-dom";
import {UserContext} from "../components/UserContext.jsx";

export default function Home() {
    const {user} = useContext(UserContext);

    return (
        <div className="dashboard">
            <header className="dashboard-header">
                <h1>Home</h1>
                <p>Welcome back, {user?.username || "guest"}!</p>
            </header>

            <main className="main-content">
                <h2>Quick Actions</h2>
                <div className="button-container">
                    <Link to="/programs">
                        <button>Start new workout</button>
                    </Link>
                    <Link to="/progress">
                        <button>View progress chart</button>
                    </Link>
                </div>
            </main>
        </div>
    )
        ;


    /*const [user, setUser] = useState("");

    useEffect(() => {
        fetch("http://localhost:8100/api/auth/user", {
            credentials: "include",
            headers: {"Content-Type": "application/json"},
        })
            .then(res => res.json())
            .then(data => {
                console.log("User data from server:", data);
                setUser(data);
            })
            .catch(err => console.error("Error fetching user:", err));
    }, []);

    return (
        <div className="dashboard">
            <header className="dashboard-header">
                <h1>Home</h1>
                <p>Welcome Back, {user.username}!</p>
            </header>

            <main className="main-content">
                <h2>Quick Actions</h2>
                <div className="button-container">
                    <Link to="/programs">
                        <button>Start new workout</button>
                    </Link>
                    <Link to="/progress">
                        <button>View progress chart</button>
                    </Link>
                </div>
            </main>
        </div>
    )*/
};