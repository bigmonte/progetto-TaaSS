import "../css/TravelCard.css";
import gatewayClient from "../gateway";
import axios from "axios";
import { useNavigate } from "react-router-dom";

export default function TravelCard({ travel, onDelete }) {

    const navigate = useNavigate();

    const handleDelete = async () => {
        if (!window.confirm("Sei sicuro di voler eliminare questo viaggio?")) return;

        try {
            await gatewayClient.delete(`/packages/travel/${travel.id}`, { headers: {
                Authorization: `Bearer ${localStorage.getItem("token")}`
            }
        });
            onDelete(travel.id);
        } catch (err) {
            console.error("Errore eliminazione viaggio:", err);
        }
    };

    return (
        <div className="travel-card">
            <div className="travel-image-container">
            <img
                className="wellness-image"
                src="https://images.unsplash.com/photo-1436491865332-7a61a109cc05?w=800&q=80"
                alt="Viaggio in aereo"
            />
            </div>

            <div className="travel-content">
                <h2 className="travel-title">{travel.transport}</h2>

                <div className="travel-field">
                    <label>Partenza da</label>
                    <p>{travel.departureFrom}</p>
                </div>

                <div className="travel-field">
                    <label>Arrivo a</label>
                    <p>{travel.arrivalTo}</p>
                </div>

                <div className="travel-field">
                    <label>Prezzo</label>
                    <p>€{travel.price}</p>
                </div>

                <div className="travel-actions">
                    <button className="delete-btn" onClick={handleDelete}>Elimina</button>
                </div>
            </div>
        </div>
    );
}
