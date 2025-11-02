import axios from "axios";

export interface TentativaPayload {
  sessaoId: number;
  misterioId: number;
  respostaId: number;
  correta: boolean;
  tempoSegundos?: number;
}

export const registrarTentativa = async (data: TentativaPayload, token?: string) => {
  const res = await axios.post("http://localhost:8080/tentativas", data, {
    headers: { Authorization: token ? `Bearer ${token}` : undefined },
  });
  return res.data;
};
