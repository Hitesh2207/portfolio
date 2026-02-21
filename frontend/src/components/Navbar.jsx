import "../styles/Navbar.css"
import { Link } from "react-router-dom"
import { motion } from "framer-motion"
import "../index.css"

const Navbar = () => {
    return (
        <nav className="navbar">
            <div className="grid md:grid-cols-2 gap-10 items-center w-full">

                <motion.div
                    initial={{ opacity: 0, scale: 0.9 }}
                    animate={{ opacity: 1, scale: 1 }}
                    transition={{ duration: 0.6 }}
                    className="flex justify-center">

                    <img
                        src={'/PFLOGOBG.png'}
                        alt="Profile"
                        //     className="w-64 h-64 md:w-80 md:h-80 rounded-full
                        //    border-4 border-gold
                        //    shadow-gold
                        //    object-cover"
                        className="barLogo"
                    />
                </motion.div>

            </div>
            <ul>
                <li><Link to="/">Home</Link></li>
                <li><Link to="/about">About</Link></li>
                <li><Link to="/skills">Skills</Link></li>
                <li><Link to="/projects">Projects</Link></li>
            </ul>
        </nav>
    );
};

export default Navbar;