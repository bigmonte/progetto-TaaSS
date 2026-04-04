import "../css/HotelCard.css";
import {useNavigate} from "react-router-dom";
import gatewayClient from "../gateway";
import axios from "axios";

export default function HotelCard({ hotel, onDelete }) {
    const navigate = useNavigate();

    const handleDelete = async () => {
        if (!window.confirm("Sei sicuro di voler eliminare questo hotel?")) return;

        try {
            await gatewayClient.delete(`/packages/hotel/${hotel.id}`, {
                headers: {
                    Authorization: `Bearer ${localStorage.getItem("token")}`
                }
            });
            onDelete(hotel.id); // aggiorna la lista nel componente padre
        } catch (err) {
            console.error("Errore eliminazione hotel:", err);
        }
    };

    return (
        <div className="hotel-card">
            <div className="hotel-image-container">
              <img
                className="hotel-image"
                src="https://images.unsplash.com/photo-1566073771259-6a8506099945?w=800&q=80"
                alt="Hotel"
              />
            </div>

            <div className="hotel-info">
                <h2>{hotel.name}</h2>
                <p><strong>Location:</strong> {hotel.location}</p>
                <p><strong>Stelle:</strong> {hotel.stars}</p>
                <p><strong>Prezzo:</strong> €{hotel.price}</p>

                <p><strong>Tipi di stanza:</strong></p>
                <ul>
                    {hotel.roomType.map((room, index) => (
                        <li key={index}>{room}</li>
                    ))}
                </ul>
                <div className="hotel-actions">
                    <button className="delete-btn" onClick={handleDelete}>Elimina</button>
                </div>
            </div>
        </div>
    );
}
