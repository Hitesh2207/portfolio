import { useEffect, useState } from "react";
import { getAbout } from "../api/APIService";

const About = () => {

    const [about, setAbout] = useState(null);

    useEffect(() => {
        const loadAbout = async () => {
            try {
                const res = await getAbout();
                console.log("API RESPONSE: ", res.data)
                setAbout(res.data);
            } catch (error) {
                console.error(error);
            }
        };
        loadAbout();
    }, []);

    if (!about) return <p>Loading............</p>;

    return (
        <section className="py-20">
            {/* <h2>{about.name}</h2>
            <h3>{about.role}</h3>
            <p>{about.description}</p> */}
            <h2 className="text-3xl font-bold text-gold mb-6">About Me</h2>
            <div className="bg-black/40 border border-gold p-6 rounded-xl"><p className="text-gray-300">{about.about}</p></div>

        </section>
    );
};


export default About;