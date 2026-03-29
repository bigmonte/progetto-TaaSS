import { useEffect, useState } from "react";
import axios from "axios";
import gatewayClient from "../gateway";
import TravelCard from "./TravelCard";
import "../css/TravelListPage.css";

export default function TravelListPage() {

    const [travels, setTravels] = useState([]);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        const fetchTravels = async () => {
            try {
                const response = await gatewayClient.get("/packages/travel", {
                    headers: {
                        Authorization: `Bearer ${localStorage.getItem("token")}`
                    }
                });
                setTravels(response.data);
            } catch (err) {
                console.error("Errore nel caricamento viaggi:", err);
            } finally {
                setLoading(false);
            }
        };

        fetchTravels();
    }, []);

    const handleDelete = (id) => {
        setTravels(prev => prev.filter(t => t.id !== id));
    };

    if (loading) return <p>Caricamento...</p>;

    return (
        <div className="travel-list-container">
            <h1>Lista Viaggi</h1>

            <div className="travel-grid">
                {travels.map(travel => (
                    <TravelCard
                        key={travel.id}
                        travel={travel}
                        onDelete={handleDelete}
                    />
                ))}
            </div>
        </div>
    );
}
