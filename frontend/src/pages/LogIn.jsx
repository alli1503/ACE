import React, {useState} from "react";

export default function LogIn() {
    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");
    const [error, setError] = useState("");

    const handleSubmit = async (e) => {
        e.preventDefault();

        console.log("Log in: ", {username, password});
        try {
            const res = await fetch("http://localhost:8100/api/auth/login", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({ username, password }),
                credentials: "include",
            });
            if (res.ok) {
                setError("");
                window.location.href = "/home"
            } else if (res.status === 401){
                setError("Invalid username or password")
            }
            const data = await res.json();
            console.log(data);
        } catch (err) {
            setError("Server error, please try again");
        }

    };

    return (
        <div className="dashboard">
            <header className="dashboard-header">
                <h1>Welcome!</h1>
                <p>Log in to start your fitness journey!</p>
            </header>
                <form onSubmit={handleSubmit}>
                    <main className="dashboard">
                        <div>
                            <label htmlFor="username">Username:</label>
                            <input
                                type="username"
                                id="username"
                                value={username}
                                onChange={(e) => setUsername(e.target.value)}
                                required
                            />
                        </div>
                        <div>
                            <label htmlFor="password">Password:</label>
                            <input
                                type="password"
                                id="password"
                                value={password}
                                onChange={(e) => setPassword(e.target.value)}
                                required
                            />
                        </div>
                        <button type="submit">Log in</button>
                        <p>{error}</p>
                    </main>
                </form>
        </div>
    )
};