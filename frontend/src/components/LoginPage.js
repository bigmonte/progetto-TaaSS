import { useState } from "react";
import "../css/LoginPage.css";
import axios from "axios";
import gatewayClient from "../gateway";

export default function LoginPage() {

    const [form, setForm] = useState({
        email: "",
        password: ""
    });

    const [message, setMessage] = useState("");

    const handleSubmit = async (e) => {
        e.preventDefault();

        try {
            const res = await gatewayClient.post("/auth/login", {
                email: form.email,
                password: form.password
            });

            // Salvo i dati dell'utente
            localStorage.setItem("token", res.data.token);
            localStorage.setItem("username", res.data.username);
            localStorage.setItem("role", res.data.role);
            localStorage.setItem("userId", res.data.userId);

            // Redirect in base al ruolo
            if (res.data.role === "ADMIN") {
                window.location.href = "/admin";
            } else {
                window.location.href = "/user";
            }

        } catch (err) {
            console.error(err);
            setMessage("Credenziali non valide");
        }
    }

    const handleChange = (e) => {
        setForm({ ...form, [e.target.name]: e.target.value });
    };


    return (
        <div className="login-container">
            <h1>Accedi</h1>

            <form className="login-form" onSubmit={handleSubmit}>

                <input
                    type="email"
                    name="email"
                    placeholder="Email"
                    value={form.email}
                    onChange={handleChange}
                    required
                />

                <input
                    type="password"
                    name="password"
                    placeholder="Password"
                    value={form.password}
                    onChange={handleChange}
                    required
                />

                <button type="submit">Accedi</button>
            </form>
        </div>
    );
}