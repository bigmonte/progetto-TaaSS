import "../css/WellnessCard.css";
import gatewayClient from "../gateway";
import axios from "axios";
import { useNavigate } from "react-router-dom";

export default function WellnessCard({ service, onDelete }) {

    const navigate = useNavigate();

    const handleDelete = async () => {
        if (!window.confirm("Sei sicuro di voler eliminare questo servizio?")) return;

        try {
            await gatewayClient.delete(`/packages/wellness/${service.id}`,{ headers: {
                    Authorization: `Bearer ${localStorage.getItem("token")}`
                }
            });
            onDelete(service.id);
        } catch (err) {
            console.error("Errore eliminazione servizio:", err);
        }
    };

    return (
        <div className="wellness-card">
            <div className="wellness-image-container">
            <img
                className="wellness-image"
                src="https://images.unsplash.com/photo-1506126613408-eca07ce68773"
                alt="Immagine benessere"
            />
            </div>

            <div className="wellness-content">
                <h2 className="wellness-title">{service.type}</h2>

                <div className="wellness-field">
                    <label>Prezzo</label>
                    <p>€{service.price}</p>
                </div>

                <div className="wellness-field">
                    <label>Descrizione</label>
                    <p>{service.description}</p>
                </div>

                <div className="wellness-actions">
                    <button className="delete-btn" onClick={handleDelete}>Elimina</button>
                </div>
            </div>
        </div>
    );
}
