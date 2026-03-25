import Navbar from "./Navbar";
import "../css/HomePage.css";

export default function HomePage() {
    return (
        <div className="home-container">
            <Navbar />

            <div className="home-content">
                <h1 className="home-title">
                    Parti e rilassati: la tua vacanza perfetta
                </h1>
            </div>
        </div>
    );
}
