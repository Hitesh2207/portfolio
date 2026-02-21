const skills = [
  "Java",
  "Spring Boot",
  "React",
  "MySQL",
  "Docker",
  "Git",
];

export default function Skills() {
  return (
    <section className="py-20">
      <h2 className="text-3xl font-bold text-gold mb-8">Skills</h2>

      {/* {Object.keys(skills).map(category => ( */}
        <div key="Language" className="mb-10">
          <h3 className="text-xl text-gold mb-4">Languages</h3>

          <div className="grid md:grid-cols-3 gap-4">
            {/* {skills[category].map(skill => ( */}
              <div
                key="1"
                className="border border-gold p-4 rounded-lg text-center hover:shadow-gold transition"
              >
                <p className="text-white font-semibold">Java</p>
                <p className="text-gray-400 text-sm">Advances</p>
              </div>
            {/* ))} */}
          </div>
        </div>
      {/* ))} */}
    </section>
  );
}
