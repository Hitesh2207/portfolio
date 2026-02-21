import plugin from "eslint-plugin-react-hooks";
import { color } from "framer-motion";

export default {
    content: ["./index.html", "./src/**/*.{js,jsx}"],
    theme: {
        extends: {
            colors: {
                dark: "#0B0B0B",
                gold: "#D4AF37",
                accent: "#7C3AED",
            },
            boxShadow: {
                gold: "0 0 20px rgba(212,175,55,0.4)",
            },
        },
    },
    plugins: [],
};
