import axios from "axios";

const gatewayClient = axios.create({
    baseURL: process.env.REACT_APP_GATEWAY_URL,
    headers: { "Content-Type": "application/json" }
});

export default gatewayClient;
