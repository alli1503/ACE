import React, { createContext, useState, useEffect } from "react";

export const UserContext = createContext();

export function UserProvider({ children }) {
    const [user, setUser] = useState(null);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        fetch("http://localhost:8100/api/auth/user", {
            credentials: "include",
            headers: { "Content-Type": "application/json" },
        })
            .then(res => (res.ok ? res.json() : null))
            .then(data => {
                setUser(data && data.username ? data : null);
            })
            .catch(() => setUser(null))
            .finally(() => setLoading(false));
    }, []);

    return (
        <UserContext.Provider value={{ user, loading }}>
            {children}
        </UserContext.Provider>
    );
}
