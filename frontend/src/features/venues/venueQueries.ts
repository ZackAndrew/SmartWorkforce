import { useQuery, useMutation, useQueryClient } from "@tanstack/react-query";

import { getVenues, createVenue, updateVenue, deleteVenue } from "./venueApi";

import type { VenueRequest } from "./venueApi";

export function useVenues() {
  return useQuery({
    queryKey: ["venues"],
    queryFn: getVenues,
  });
}

export function useCreateVenue() {
  const queryClient = useQueryClient();

  return useMutation({
    mutationFn: createVenue,
    onSuccess: () => {
      return queryClient.invalidateQueries({
        queryKey: ["venues"],
      });
    },
  });
}

export function useDeleteVenue() {
  const queryClient = useQueryClient();

  return useMutation({
    mutationFn: deleteVenue,
    onSuccess: () => {
      return queryClient.invalidateQueries({
        queryKey: ["venues"],
      });
    },
  });
}

export function useUpdateVenue() {
  const queryClient = useQueryClient();

  return useMutation({
    mutationFn: ({ id, body }: { id: number; body: VenueRequest }) => {
      return updateVenue(id, body);
    },
    onSuccess: () => {
      return queryClient.invalidateQueries({
        queryKey: ["venues"],
      });
    },
  });
}