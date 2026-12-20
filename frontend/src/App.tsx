import Header from "./components/Header";
import VenueCard from "./components/VenueCard";
import "./App.css";

const venues = [
  {
    id: 1,
    name: "Smart Bistro",
    address: "Rynek 10, Wroclaw",
    timezone: "Europe/Warszaw",
  },
  {
    id: 2,
    name: "Central Restaurant",
    address: "Swidnicka 15, Wroclaw",
    timezone: "Europe/Warszaw",
  },
  {
    id: 3,
    name: "Schotlander",
    address: "Rynek 7, Wroclaw",
    timezone: "Europe/Warszaw",
  },
];

function App() {
  return (
    <div>
      <Header />

      <h2>Venue Management</h2>
      <p>Manage your restaurant locations.</p>

      {venues.map((venue) => (
        <VenueCard
          key={venue.id}
          name={venue.name}
          address={venue.address}
          timezone={venue.timezone}
        />
      ))}
    </div>
  );
}

export default App;
