import { useState } from "react";
import { useNavigate } from "react-router-dom";
import "../css//RegisterPage.css";
import gatewayClient from "../gateway";
import axios from "axios";

export default function RegisterPage() {

    const [form, setForm] = useState({
        firstName: "",
        lastName: "",
        email: "",
        password: "",
        role: ""
    });

    const [countdown, setCountdown] = useState(10);
    const [message, setMessage] = useState("");

    const navigate = useNavigate();
    const handleChange = (e) => {
        setForm({ ...form, [e.target.name]: e.target.value });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            const response = await gatewayClient.post("/users/register", form);

            setMessage("Registrazione completata! Verrai reindirizzato alla Home tra 10 secondi...");

            let timeLeft = 10;
            const interval = setInterval(() => {
                timeLeft--;
                setCountdown(timeLeft);

                if (timeLeft === 0) {
                    clearInterval(interval);
                    navigate("/");
                }
            }, 1000);

        } catch (error) {
            if (error.response && typeof error.response.data === "object") {
                const firstKey = Object.keys(error.response.data)[0];
                setMessage(error.response.data[firstKey]);
            } else {
                setMessage(error.response?.data || "Errore durante la registrazione");
            }
        }
    };

    return (
        <div className="register-container">
            <h1>Registrati</h1>

            <form className="register-form" onSubmit={handleSubmit}>

                <input
                    type="text"
                    name="firstName"
                    placeholder="Nome"
                    value={form.firstName}
                    onChange={handleChange}
                    required
                />

                <input
                    type="text"
                    name="lastName"
                    placeholder="Cognome"
                    value={form.lastName}
                    onChange={handleChange}
                    required
                />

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

                <select
                    name="role"
                    value={form.role}
                    onChange={handleChange}
                    required
                >
                    <option value="">Seleziona ruolo</option>
                    <option value="USER">USER</option>
                    <option value="ADMIN">ADMIN</option>
                </select>

                <button type="submit">Invia</button>
            </form>

            {message && <p className="message">{message}</p>}
        </div>
    );
}
