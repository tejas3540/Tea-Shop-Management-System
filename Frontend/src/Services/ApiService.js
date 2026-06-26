import axios from "axios";

const BASE_URL = "http://localhost:8080/breakfast";

class ApiService {

    getAllTea() {
        return axios.get(BASE_URL + "/getAllteas");
    }
}

const apiService = new ApiService();

export default apiService;