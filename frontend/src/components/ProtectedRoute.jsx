import React, {useContext, useEffect, useState} from "react";
import { Navigate } from "react-router-dom";
import {UserContext} from "./UserContext.jsx";

export default function ProtectedRoute({ children }) {
   const {user, loading} = useContext(UserContext);

    if (loading) return <p>Loading...</p>;

    if (!user) return <Navigate to="/" replace />;

    return children;
}
