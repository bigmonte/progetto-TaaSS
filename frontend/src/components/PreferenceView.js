import { useEffect, useState } from "react";
import gatewayClient from "../gateway";
import axios from "axios";
import "../css/PreferenceView.css";

export default function PreferenceView() {
    const [preference, setPreference] = useState(null);
    const [hotels, setHotels] = useState([]);
    const [wellness, setWellness] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);

    const userId = localStorage.getItem("userId");
    const token = localStorage.getItem("token");

    useEffect(() => {
        const fetchData = async () => {
            try {
                const prefRes = await gatewayClient.get(
                    `/preferences/${userId}`,
                    { headers: { Authorization: `Bearer ${token}` } }
                );
                setPreference(prefRes.data);

                const hotelRes = await gatewayClient.get(
                    `/preferences/${userId}/recommended-hotels`,
                    { headers: { Authorization: `Bearer ${token}` } }
                );
                setHotels(hotelRes.data);

                const wellnessRes = await gatewayClient.get(
                    `/preferences/${userId}/recommended-wellness`,
                    { headers: { Authorization: `Bearer ${token}` } }
                );
                setWellness(wellnessRes.data);

            } catch (err) {
                console.error(err);
                setError("Errore nel caricamento delle offerte");
            } finally {
                setLoading(false);
            }
        };

        fetchData();
    }, [userId, token]);

    if (loading) return <div className="loading">Caricamento...</div>;
    if (error) return <div className="error">{error}</div>;
    if (!preference) return <div className="error">Nessuna preferenza trovata</div>;

    return (
        <div className="preference-view-container">
            <h1>Offerte consigliate per te</h1>

            {/* Preferenze utente */}
            <div className="preferences-box">
                <h2>Le tue preferenze</h2>
                <p><strong>Tipo di stanza:</strong> {preference.roomType}</p>
                <p><strong>Allergie:</strong> {preference.allergies?.join(", ")}</p>
                <p><strong>Wellness preferiti:</strong> {preference.wellnessNeeds?.join(", ")}</p>
                <p><strong>Note:</strong> {preference.notes}</p>
            </div>

            {/* Hotel */}
            <section>
                <h2>Hotel consigliati</h2>
                <div className="card-grid">
                    {hotels.map(hotel => (
                        <div key={hotel.id} className="offer-card">
                            <h3>{hotel.name}</h3>
                            <p><strong>Location:</strong> {hotel.location}</p>
                            <p><strong>Stelle:</strong> {hotel.stars}</p>
                            <p><strong>Prezzo:</strong> €{hotel.price}</p>
                            <p><strong>Tipi stanza:</strong> {hotel.roomType.join(", ")}</p>
                        </div>
                    ))}
                </div>
            </section>

            {/* Wellness */}
            <section>
                <h2>Servizi Wellness consigliati</h2>
                <div className="card-grid">
                    {wellness.map(w => (
                        <div key={w.id} className="offer-card">
                            <h3>{w.type}</h3>
                            <p><strong>Prezzo:</strong> €{w.price}</p>
                            <p>{w.description}</p>
                        </div>
                    ))}
                </div>
            </section>
        </div>
    );
}
