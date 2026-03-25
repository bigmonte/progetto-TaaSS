import { useState } from "react";
import { useNavigate } from "react-router-dom";
import "../css/AddHotel.css";
import gatewayClient from "../gateway";
import axios from "axios";

export default function AddHotel() {

    const [form, setForm] = useState({
        name: "",
        location: "",
        stars: "",
        price: "",
        roomType: [""]
    });

    const [message, setMessage] = useState("");
    const navigate = useNavigate();

    const handleChange = (e) => {
        setForm({...form, [e.target.name]: e.target.value});
    };

    const handleRoomTypeChange = (index, value) => {
        const updated = [...form.roomType];
        updated[index] = value;
        setForm({...form, roomType: updated});
    };

    const addRoomTypeField = () => {
        setForm({...form, roomType: [...form.roomType, ""]});
    };

    const handleSubmit = async (e) => {
        e.preventDefault();

        try {
            const payload = {
                name: form.name,
                location: form.location,
                stars: Number(form.stars),
                price: Number(form.price),
                roomType: form.roomType.filter(r => r.trim() !== "")
            };

            await gatewayClient.post("/packages/hotel/create", payload, {
                headers: {
                    Authorization: `Bearer ${localStorage.getItem("token")}`
                }
            });

            setMessage("Hotel aggiunto con successo!");

            setTimeout(() => navigate("/admin"), 1000);

        } catch (err) {
            console.log("STATUS:", err.response?.status);
            console.log("DATA:", err.response?.data);
            console.log("MESSAGE:", err.response?.data?.message);
            console.error(err);
            setMessage("Errore durante l'aggiunta dell'hotel");
        }
    };

    return (
        <div className="add-hotel-container">
            <h1>Aggiungi Hotel</h1>

            <form className="add-hotel-form" onSubmit={handleSubmit}>

                <input
                    type="text"
                    name="name"
                    placeholder="Nome hotel"
                    value={form.name}
                    onChange={handleChange}
                    required
                />

                <input
                    type="text"
                    name="location"
                    placeholder="Location"
                    value={form.location}
                    onChange={handleChange}
                    required
                />

                <input
                    type="number"
                    name="stars"
                    placeholder="Stelle (1-5)"
                    min="1"
                    max="5"
                    value={form.stars}
                    onChange={handleChange}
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

                <label>Tipi di stanza:</label>

                {form.roomType.map((room, index) => (
                    <input
                        key={index}
                        type="text"
                        placeholder="Tipo stanza"
                        value={room}
                        onChange={(e) => handleRoomTypeChange(index, e.target.value)}
                    />
                ))}

                <button type="button" className="add-room-btn" onClick={addRoomTypeField}>
                    + Aggiungi tipo stanza
                </button>

                <button type="submit" className="submit-btn">Invia</button>
            </form>

            {message && <p className="message">{message}</p>}
        </div>
    );
}
