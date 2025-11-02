import { useMutation } from "@tanstack/react-query";

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || "http://localhost:8080";

interface PistaUsoPayload {
  sessaoId: number;
  misterioId: number;
  pistaId: number;
}

export function usePistaUso() {
  return useMutation({
    mutationFn: async (data: PistaUsoPayload) => {
      const res = await fetch(`${API_BASE_URL}/pistauso`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(data),
      });

      if (!res.ok) throw new Error("Falha ao registrar uso de pista");
      return res.json();
    },
  });
}
