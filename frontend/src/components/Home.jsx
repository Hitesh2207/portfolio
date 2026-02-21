import { motion } from "framer-motion"
import { getHome } from "../api/APIService";
import { useEffect, useState } from "react";

const Home = () => {

    const [profile, setProfile] = useState(null);

    useEffect(() => {
        const loadHome = async () => {
            try {
                const res = await getHome();
                console.log("API RESPONSE: ", res.data)
                setProfile(res.data);
            } catch (error) {
                console.error(error);
            }
        };
        loadHome();
    }, []);

    if (!profile) return <p className="font-bold text-white">Loading...</p>

    return (
        <section className="min-h-screen flex items-center">
            <div className="grid md:grid-cols-2 gap-10 items-center w-full">

                <div>
                    <motion.h1 initial={{ opacity: 0, y: 40 }} animate={{ opacity: 1, y: 0 }}
                        className="text-5xl md:text-7xl font-bold text-gold">{profile.name}</motion.h1>
                    <p className="text-xl mt-4 text-gray-300">{profile.role}</p>
                    <p className="max-w-xl mt-6 text-gray-400">
                        {profile.description}</p>
                    <div className="flex gap-4 mt-8">
                        <button className="px-6 py-3 border border-gold text-gold hover:bg-gold hover:text-dark transition shadow-gold">
                            Download Resume</button>
                        <button className="px-6 py-3 bg-gold text-dark hover:shadow-gold transition">Contact Me</button>
                    </div>
                    {/* RIGHT IMAGE */}
                </div>
                <motion.div
                    initial={{ opacity: 0, scale: 0.9 }}
                    animate={{ opacity: 1, scale: 1 }}
                    transition={{ duration: 0.6 }}
                    className="flex justify-center">

                    <img
                        src={'/PFLOGOBG.png'}
                        alt="Profile"
                        className="w-64 h-64 md:w-80 md:h-80 rounded-full
                       border-4 border-gold
                       shadow-gold
                       object-cover"
                    />
                </motion.div>

            </div>
        </section >

    );

};

export default Home;