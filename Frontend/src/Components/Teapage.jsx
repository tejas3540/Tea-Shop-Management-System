import React, { useEffect, useState } from "react";
import ApiService from "../Services/ApiService";
import "../css/Restaurant.css";

function Teapage() {

    const [teaList, setTeaList] = useState([]);

    useEffect(() => {
        ApiService.getAllTea()
            .then((response) => {
                setTeaList(response.data);
            })
            .catch((error) => {
                console.log(error);
            });
    }, []);

    return (
        <div className="container">

            <h1 className="title">☕ Tea Menu</h1>

            <div className="card-container">

                {teaList.map((tea) => (
                    <div className="card" key={tea.teaId}>

                        <div className="food-image">☕</div>

                        <h2>{tea.teaType}</h2>

                        <p className="description">
                            Premium freshly brewed tea.
                        </p>

                        <div className="price">
                            ₹ {tea.teaCost}
                        </div>

                    </div>
                ))}

            </div>

        </div>
    );
}

export default Teapage;