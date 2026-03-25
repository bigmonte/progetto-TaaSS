import "../css/AdminDashboard.css";
import {Link} from "react-router-dom";

export default function AdminDashboard() {
    return (
        <div className="admin-container">
            <h1 className="admin-title">Pannello Amministratore</h1>
            <div className="admin-buttons">
                <Link to="/admin/add-hotel">
                    <button className="admin-btn add">+ Aggiungi Hotel</button>
                </Link>
                <Link to="/admin/add-travel">
                    <button className="admin-btn add">+ Aggiungi Viaggio</button>
                </Link>
                <Link to="/admin/add-wellness">
                    <button className="admin-btn add">+ Aggiungi Servizi</button>
                </Link>
                <Link to="/admin/hotels">
                    <button className="admin-btn remove">Vedi Hotel</button>
                </Link>
                <Link to="/admin/travels">
                    <button className="admin-btn remove">Vedi Viaggi</button>
                </Link>
                <Link to="/admin/wellness">
                    <button className="admin-btn remove">Vedi Servizi</button>
                </Link>

                <button className="admin-btn logout" onClick={() => {localStorage.clear(); window.location.href = "/";}}>Logout</button>
            </div>
        </div>
    );
}