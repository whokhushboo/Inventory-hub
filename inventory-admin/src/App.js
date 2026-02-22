import Warehouse from "./pages/Warehouse";
import Categories from "./pages/Categories";
import Products from "./pages/Products";
import { BrowserRouter, Routes, Route } from "react-router-dom";
import AppLayout from "./pages/index";


export default function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<AppLayout />}>
          <Route index element={<Warehouse />} />
          <Route path="/warehouse" element={<Warehouse />} />
          <Route path="/products" element={<Products />} />
          <Route path="/categories" element={<Categories />} />
        </Route>
      </Routes>
    </BrowserRouter>
  );
}
