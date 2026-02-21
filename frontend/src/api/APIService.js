import axios from "axios";

const API_BASE_URL = "http://localhost:7070";

const api = axios.create({
    baseURL: API_BASE_URL,
    headers: {
        "Content-Type": "application/json"
    }
});

/*=================== HERO ===================*/
export const getHome = () => api.get("/apiHero/getProfile/1");

/*=================== ABOUT ===================*/
export const getAbout = () => api.get("/apiAbout/getAbout/1");

/*=================== SKILLS ===================*/
export const getSkills = () => api.get("/apiSkills/getSkills/1");

/*=================== PROJECTS ===================*/
export const getProjects = () => api.get("/apiProjects/getProjects/1");