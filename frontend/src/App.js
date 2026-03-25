import { BrowserRouter, Routes, Route } from "react-router-dom";
import HomePage from "./components/HomePage";
import RegisterPage from "./components/RegisterPage";
import LoginPage from "./components/LoginPage";
import AdminDashboard from "./components/AdminDashboard";
import AddHotel from "./components/AddHotel";
import AddTravel from "./components/AddTravel";
import AddWellness from "./components/AddWellness";
import HotelListPage from "./components/HotelListPage";
import TravelListPage from "./components/TravelListPage";
import WellnessListPage from "./components/WellnessListPage";
import UserDashboard from "./components/UserDashboard";
import PreferenceForm from "./components/PreferenceForm";
import PreferenceView from "./components/PreferenceView";

function App() {
    return (
        <BrowserRouter>
            <Routes>
                <Route path="/" element={<HomePage />} />
                <Route path="/register" element={<RegisterPage />} />
                <Route path="/login" element={<LoginPage />} />
                <Route path="/admin" element={<AdminDashboard />} />
                <Route path="/admin/add-hotel" element={<AddHotel />} />
                <Route path="/admin/add-travel" element={<AddTravel/>} />
                <Route path="/admin/add-wellness" element={<AddWellness/>} />
                <Route path="/admin/hotels" element={<HotelListPage />} />
                <Route path="/admin/travels" element={<TravelListPage />} />
                <Route path="/admin/wellness" element={<WellnessListPage />} />
                <Route path="/user" element={<UserDashboard/>}/>
                <Route path="/user/preferences" element={<PreferenceForm />} />
                <Route path="/user/view" element={<PreferenceView />} />
            </Routes>
        </BrowserRouter>
    );
}

export default App;
