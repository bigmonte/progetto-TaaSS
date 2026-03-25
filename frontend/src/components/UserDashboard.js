import "../css/UserDashboard.css";
import {Link} from "react-router-dom";

export default function UserDashboard() {

    const username = localStorage.getItem("username");

    return (
        <div className="user-dashboard">
            <h1>Ciao {username}</h1>
            <div className="user-actions">
                <Link to="/user/preferences">
                <button className="user-btn">Inserisci preferenza</button>
                </Link>
                <Link to="/user/view">
                <button className="user-btn">
                    Visualizza offerte
                </button>
                </Link>
                <button className="user-btn primary" onClick={() => {localStorage.clear(); window.location.href = "/";}}>Logout</button>
            </div>
        </div>
    );
}
