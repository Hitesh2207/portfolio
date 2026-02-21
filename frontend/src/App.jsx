import { BrowserRouter, Route, Routes } from 'react-router-dom';

import './App.css'
import Home from './components/Home'
import About from './components/About'
import Skills from './components/Skills';
import Projects from './components/Projects';
import Navbar from './components/Navbar';

function App() {

  return (
    <BrowserRouter>
      <Navbar />
      <Routes>
        <Route path="/" element={<Home />} ></Route>
        <Route path="/about" element={<About />}></Route>
        <Route path="/skills" element={<Skills />}></Route>
        <Route path="/projects" element={<Projects />}></Route>
      </Routes>
    </BrowserRouter>
  );
}

export default App
