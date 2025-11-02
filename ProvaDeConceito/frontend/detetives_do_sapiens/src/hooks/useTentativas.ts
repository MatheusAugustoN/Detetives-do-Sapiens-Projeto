import { useMutation } from "@tanstack/react-query";

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || "http://localhost:8080";

interface TentativaPayload {
  sessaoId: number;
  misterioId: number;
  respostaId: number;
  correta: boolean;
  tempoSegundos: number;
}

export function useTentativas() {
  return useMutation({
    mutationFn: async (data: TentativaPayload) => {
      const res = await fetch(`${API_BASE_URL}/tentativas`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(data),
      });

      if (!res.ok) throw new Error("Falha ao registrar tentativa");
      return res.json();
    },
  });
}
