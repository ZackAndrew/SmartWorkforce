const API_URL = import.meta.env.VITE_API_URL;

export async function request<T>(path: string, options?: RequestInit): Promise<T> {
    const response = await fetch(`${API_URL}${path}`, options);

    if (!response.ok) {
      const data = await response.json().catch(() => null);
      throw new ApiError(data?.detail ?? "Request failed", response.status, data?.errors);
    }

    if(response.status === 204){
      return undefined as T;
    }

    return await response.json();
}

export class ApiError extends Error {
  status: number;
  errors?: Record<string, string>;

  constructor(message: string, status: number, errors?: Record<string, string>) {
    super(message);

    this.status = status;
    this.errors = errors;
  }
} 