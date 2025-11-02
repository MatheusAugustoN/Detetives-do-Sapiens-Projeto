import { useMutation } from "@tanstack/react-query";

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || "http://localhost:8080";

interface ProgressoPayload {
  sessaoId: number;
  misterioId: number;
  percentualConcluido: number;
}

export function useProgresso() {
  return useMutation({
    mutationFn: async (data: ProgressoPayload) => {
      const res = await fetch(`${API_BASE_URL}/progresso`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(data),
      });

      if (!res.ok) throw new Error("Falha ao registrar progresso");
      return res.json();
    },
  });
}
