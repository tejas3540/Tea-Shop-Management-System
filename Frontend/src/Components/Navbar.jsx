import { Link } from "react-router-dom";
import "../css/Restaurant.css";

function Navbar() {
  return (
    <div className="navbar">

      <h1>☕ Breakfast Cafe</h1>

      <div className="nav-links">
        <Link to="/">Home</Link>
        <Link to="/tea">Tea</Link>
      </div>

    </div>
  );
}

export default Navbar;