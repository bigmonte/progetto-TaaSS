import { Link } from "react-router-dom";
import "../css/Navbar.css";

export default function Navbar() {
    return (
        <nav className="navbar">
            <div className="navbar-right">
                <Link to="/login">
                    <button className="nav-btn">Accedi</button>
                </Link>
                <Link to="/register">
                    <button className="nav-btn primary">Registrati</button>
                </Link>
            </div>
        </nav>
    );
}
