import { useEffect, useState } from "react";
import axios from "axios";
import HotelCard from "./HotelCard";
import "../css/HotelListPage.css";
import gatewayClient from "../gateway";

export default function HotelListPage() {

    const [hotels, setHotels] = useState([]);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        const fetchHotels = async () => {
            try {
                const response = await gatewayClient.get("/packages/hotel", {
                    headers: {
                        Authorization: `Bearer ${localStorage.getItem("token")}`
                    }
                });
                setHotels(response.data);
            } catch (err) {
                console.error("Errore nel caricamento hotel:", err);
            } finally {
                setLoading(false);
            }
        };

        fetchHotels();
    }, []);

    const handleDelete = async (id) => {
        console.log("ID da eliminare:", id);
        try {
            await gatewayClient.delete(
                `/packages/hotel/${id}`,
                {
                    headers: {
                        Authorization: `Bearer ${localStorage.getItem("token")}`
                    }
                }
            );

            // Aggiorna la UI
            setHotels(prev => prev.filter(h => h.id !== id));

        } catch (err) {
            console.error("Errore durante l'eliminazione:", err);
        }
    };

        if (loading) return <p>Caricamento...</p>;

        return (
            <div className="hotel-list-container">
                <h1>Lista Hotel</h1>

                <div className="hotel-grid">
                    {hotels.map(hotel => (
                        <HotelCard
                            key={hotel.id}
                            hotel={hotel}
                            onDelete={handleDelete}
                        />
                    ))}
                </div>
            </div>
        );
    }
