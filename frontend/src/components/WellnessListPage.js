import { useEffect, useState } from "react";
import axios from "axios";
import WellnessCard from "./WellnessCard";
import gatewayClient from "../gateway";
import "../css/WellnessListPage.css";

export default function WellnessListPage() {

    const [services, setServices] = useState([]);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        const fetchWellness = async () => {
            try {
                const response = await gatewayClient.get("/packages/wellness", {
                    headers: {
                        Authorization: `Bearer ${localStorage.getItem("token")}`
                    }
                });
                setServices(response.data);
            } catch (err) {
                console.error("Errore nel caricamento servizi wellness:", err);
            } finally {
                setLoading(false);
            }
        };

        fetchWellness();
    }, []);

    const handleDelete = (id) => {
        setServices(prev => prev.filter(s => s.id !== id));
    };

    if (loading) return <p>Caricamento...</p>;

    return (
        <div className="wellness-list-container">
            <h1>Lista Servizi Wellness</h1>

            <div className="wellness-grid">
                {services.map(service => (
                    <WellnessCard
                        key={service.id}
                        service={service}
                        onDelete={handleDelete}
                    />
                ))}
            </div>
        </div>
    );
}
