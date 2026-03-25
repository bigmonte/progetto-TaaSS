import { useState } from "react";
import { useNavigate } from "react-router-dom";
import "../css/AddTravel.css";
import gatewayClient from "../gateway";
import axios from "axios";

export default function AddTravel() {

    const [form, setForm] = useState({
        transport: "",
        departureFrom: "",
        arrivalTo: "",
        price: ""
    });

    const [message, setMessage] = useState("");
    const navigate = useNavigate();

    const handleChange = (e) => {
        setForm({ ...form, [e.target.name]: e.target.value });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();

        try {
            const response = await gatewayClient.post("/packages/travel/create", form, {
                headers: {
                    Authorization: `Bearer ${localStorage.getItem("token")}`
                }
            });
            setMessage("Viaggio aggiunto con successo!");
            setTimeout(() => navigate("/admin"), 1000);
        } catch (error) {
            console.error(error);
            setMessage("Errore nella creazione del viaggio");
        }
    };


    return (
        <div className="add-travel-container">
            <h1>Aggiungi Viaggio</h1>

            <form className="add-travel-form" onSubmit={handleSubmit}>

                <input
                    type="text"
                    name="transport"
                    placeholder="Trasporto (es. Aereo, Treno)"
                    value={form.transport}
                    onChange={handleChange}
                    required
                />

                <input
                    type="text"
                    name="departureFrom"
                    placeholder="Partenza da"
                    value={form.departureFrom}
                    onChange={handleChange}
                    required
                />

                <input
                    type="text"
                    name="arrivalTo"
                    placeholder="Arrivo a"
                    value={form.arrivalTo}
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

                <button type="submit" className="submit-btn">Invia</button>
            </form>

            {message && <p className="message">{message}</p>}
        </div>
    );
}
