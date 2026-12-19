import { useState, useEffect } from "react";

interface Venue {
  readonly id: number;
  name: string;
  address: string | null;
  timeZone: string;
  createdAt: string;
}

interface VenueRequest {
  name: string;
  address: string | null;
  timeZone: string;
}

function App() {
  const [list, setList] = useState<Venue[]>([]);
  const [form, setForm] = useState<VenueRequest>({
    name: "",
    address: "",
    timeZone: "",
  });
  const [editingId, setEditingId] = useState<number | null>(null);

  useEffect(() => {
    async function getRestaurant() {
      try {
        const response = await fetch("http://localhost:8081/api/venues");

        if (!response.ok) {
          throw new Error(`HTTP ${response.status}`);
        }

        const data = await response.json();

        setList(data);
      } catch (error) {
        console.error("Error: ", error);
      }
    }

    getRestaurant();
  }, []);

  async function createVenue(e: React.FormEvent<HTMLFormElement>) {
    e.preventDefault();

    try {
      const response = await fetch("http://localhost:8081/api/venues", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify(form),
      });

      if (!response.ok) {
        throw new Error(`HTTP ${response.status}`);
      }

      const result = await response.json();
      setList((prev) => [...prev, result]);

      setForm({ name: "", address: "", timeZone: "" });
    } catch (error) {
      console.error("Помилка POST-запиту:", error);
    }
  }

  async function getVenueById(id: number) {
    try {
      const response = await fetch(`http://localhost:8081/api/venues/${id}`);

      if (!response.ok) {
        throw new Error(`HTTP ${response.status}`);
      }

      const data: Venue = await response.json();
      return data;
    } catch (error) {
      console.error("Error: ", error);
    }
  }

  async function deleteVenue(id: number) {
    try {
      const response = await fetch(`http://localhost:8081/api/venues/${id}`, {
        method: "DELETE",
      });

      if (!response.ok) {
        throw new Error(`HTTP ${response.status}`);
      }

      if (response.status === 204) {
        console.log("Delete");
      }

      setList((prev) => prev.filter((venue) => id !== venue.id));
    } catch (error) {
      console.error("Error: ", error);
    }
  }

  async function editVenue(id: number) {
    const venue = await getVenueById(id);

    if (!venue) return;

    setForm({
      name: venue.name,
      address: venue.address,
      timeZone: venue.timeZone,
    });

    setEditingId(venue.id);
  }

  async function updateVenue(e: React.FormEvent<HTMLFormElement>) {
    e.preventDefault();

    if (editingId === null) return;

    try {
      const response = await fetch(
        `http://localhost:8081/api/venues/${editingId}`,
        {
          method: "PUT",
          headers: {
            "Content-Type": "application/json",
          },
          body: JSON.stringify(form),
        },
      );

      if (!response.ok) {
        throw new Error(`HTTP ${response.status}`);
      }

      const result = await response.json();
      setList((prev) =>
        prev.map((venue) => (venue.id === editingId ? result : venue)),
      );

      setForm({ name: "", address: "", timeZone: "" });
      setEditingId(null);
    } catch (error) {
      console.error("Помилка PUT-запиту:", error);
    }
  }

  return (
    <div>
      <div>
        {list.map((venue) => (
          <div key={venue.id}>
            <h2>{venue.name}</h2>

            <p>{venue.address}</p>
            <p>{venue.timeZone}</p>

            <button
              onClick={async () => {
                const venueData = await getVenueById(venue.id);
                console.log(venueData);
              }}
            >
              Details
            </button>

            <button onClick={() => deleteVenue(venue.id)}>Delete</button>

            <button onClick={() => editVenue(venue.id)}>Edit</button>
          </div>
        ))}
      </div>

      <div>
        <form onSubmit={editingId === null ? createVenue : updateVenue}>
          <div>
            <label htmlFor="name">Name</label>
            <input
              id="name"
              type="text"
              value={form.name}
              onChange={(e) => setForm({ ...form, name: e.target.value })}
            />
          </div>

          <div>
            <label htmlFor="address">Address</label>
            <input
              id="address"
              type="text"
              value={form.address ?? ""}
              onChange={(e) => setForm({ ...form, address: e.target.value })}
            />
          </div>

          <div>
            <label htmlFor="timeZone">Time zone</label>
            <input
              id="timeZone"
              type="text"
              value={form.timeZone}
              onChange={(e) => setForm({ ...form, timeZone: e.target.value })}
            />
          </div>

          <button type="submit">
            {editingId === null ? "Create venue" : "Update venue"}
          </button>
        </form>
      </div>
    </div>
  );
}

export default App;
