interface VenueCardProps {
  name: string;
  address: string;
  timeZone: string;
}

function VenueCard({ name, address, timeZone }: VenueCardProps) {
  return (
    <article>
      <h3>{name}</h3>
      <p>{address}</p>
      <p>{timeZone}</p>
    </article>
  );
}

export default VenueCard;
