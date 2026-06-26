import { BrowserRouter, Routes, Route } from "react-router-dom";

import Navbar from "./Components/Navbar";
import Home from "./Components/Home";
import Teapage from "./Components/Teapage";

function App() {

  return (
    <BrowserRouter>

      <Navbar />

      <Routes>
        <Route path="/" element={<Home />} />
        <Route path="/tea" element={<Teapage />} />
      </Routes>

    </BrowserRouter>
  );
}

export default App;