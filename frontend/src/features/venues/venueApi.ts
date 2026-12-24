import { request } from "../../api/client";
import type { components } from "../../api/schema";

export type VenueResponse = components["schemas"]["VenueResponse"];
export type VenueRequest = components["schemas"]["VenueRequest"];

export function getVenues() {
  return request<VenueResponse[]>("/api/venues");
}

export function getVenueById(id: number) {
  return request<VenueResponse>(`/api/venues/${id}`);
}

export function createVenue(body: VenueRequest) {
  return request<VenueResponse>("/api/venues", {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify(body),
  });
}

export function updateVenue(id: number, body: VenueRequest) {
  return request<VenueResponse>(`/api/venues/${id}`, {
    method: 'PUT',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify(body),
  });
}

export function deleteVenue(id: number) {
  return request<void>(`/api/venues/${id}`, {
    method: 'DELETE',
  });
}