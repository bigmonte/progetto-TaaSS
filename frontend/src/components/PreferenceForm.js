import { useState } from "react";
import gatewayClient from "../gateway";
import axios from "axios";

export default function PreferenceForm() {

    const userId = localStorage.getItem("userId");

    const [roomType, setRoomType] = useState("");
    const [allergies, setAllergies] = useState([]);
    const [wellnessNeeds, setWellnessNeeds] = useState([]);
    const [notes, setNotes] = useState("");

    const handleSubmit = async (e) => {
        e.preventDefault();

        const dto = {
            userId: Number(userId),
            roomType,
            allergies,
            wellnessNeeds,
            notes
        };

        try {
            await gatewayClient.post("/preferences", dto, {
                    headers: {
                        Authorization: `Bearer ${localStorage.getItem("token")}`
                    }
                }
            );
            alert("Preferenza salvata!");
            window.location.href = "/user";
        } catch (err) {
            console.error(err);
            alert("Errore nel salvataggio");
        }
    };


    return (
        <div className="preference-form">
            <h2>Inserisci le tue preferenze</h2>

            <form onSubmit={handleSubmit}>

                <label>Tipo di stanza</label>
                <select value={roomType} onChange={e => setRoomType(e.target.value)}>
                    <option value="">Seleziona...</option>
                    <option value="Singola">Singola</option>
                    <option value="Doppia">Doppia</option>
                    <option value="Suite">Suite</option>
                    <option value="Deluxe">Deluxe</option>
                    <option value="Imperial">Imperial</option>
                </select>

                <label>Allergie (separate da virgola)</label>
                <input
                    type="text"
                    onChange={e => setAllergies(e.target.value.split(","))}
                />

                <label>Esigenze wellness (separate da virgola)</label>
                <input
                    type="text"
                    onChange={e => setWellnessNeeds(e.target.value.split(","))}
                />

                <label>Note aggiuntive</label>
                <textarea
                    value={notes}
                    onChange={e => setNotes(e.target.value)}
                />

                <button type="submit" className="user-btn primary">Salva</button>
            </form>
        </div>
    );
}
