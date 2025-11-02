import axios from "axios";

export interface PistaUsoPayload {
  sessaoMisterioId: number; // 🔹 agora usamos o ID da relação
  pistaId: number;
  tipoPista: string;
  ordem: number;
}

export const registrarPistaUso = async (data: PistaUsoPayload, token?: string) => {
  const res = await axios.post("http://localhost:8080/pistauso", data, {
    headers: { Authorization: token ? `Bearer ${token}` : undefined },
  });
  return res.data;
};
