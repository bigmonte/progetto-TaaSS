import { useState } from "react";
import { useNavigate } from "react-router-dom";
import "../css/AddWellness.css";
import gatewayClient from "../gateway";
import axios from "axios";

export default function AddWellness() {

    const [form, setForm] = useState({
        type: "",
        price: "",
        description: ""
    });

    const [message, setMessage] = useState("");
    const navigate = useNavigate();

    const handleChange = (e) => {
        setForm({ ...form, [e.target.name]: e.target.value });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();

        try {
            const response = await gatewayClient.post("/packages/wellness/create", form, {
                headers: {
                    Authorization: `Bearer ${localStorage.getItem("token")}`
                }
            });
            setMessage("Servizio aggiunto con successo!");
            setTimeout(() => navigate("/admin"), 1000);
        } catch (error) {
            console.error(error);
            setMessage("Errore nella creazione del servizio");
        }
    };

    return (
        <div className="add-wellness-container">
            <h1>Aggiungi Servizio Wellness</h1>

            <form className="add-wellness-form" onSubmit={handleSubmit}>

                <input
                    type="text"
                    name="type"
                    placeholder="Tipo di servizio (es. Spa, Massaggio)"
                    value={form.type}
                    onChange={handleChange}
                    required
                />

                <input
                    type="number"
                    name="price"
                    placeholder="Prezzo"
                    min="1"
                    value={form.price}
                    onChange={handleChange}
                    required
                />

                <textarea
                    name="description"
                    placeholder="Descrizione (opzionale)"
                    value={form.description}
                    onChange={handleChange}
                    rows="4"
                />

                <button type="submit" className="submit-btn">Invia</button>
            </form>

            {message && <p className="message">{message}</p>}
        </div>
    );
}
