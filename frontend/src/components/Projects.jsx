export default function Projects() {
  return (
    <section className="py-20">
      <h2 className="text-3xl font-bold text-gold mb-6">Projects</h2>

      <div className="grid md:grid-cols-2 gap-6">
        <div className="border border-gold p-6 rounded-xl hover:shadow-gold transition">
          <h3 className="text-xl text-gold">Restaurant Management System</h3>
          <p className="text-gray-400 mt-2">
            Billing, stock, and staff management using Spring Boot & React.
          </p>
        </div>

        <div className="border border-gold p-6 rounded-xl hover:shadow-gold transition">
          <h3 className="text-xl text-gold">Portfolio Website</h3>
          <p className="text-gray-400 mt-2">
            Modern black & gold portfolio built with React + Vite.
          </p>
        </div>
      </div>
    </section>
  );
}
