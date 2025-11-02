import axios from "axios";

export interface ProgressoPayload {
  sessaoMisterioId: number;
  pontuacaoObtida: number;
  tempoResolucaoMs: number;
  resolvido: boolean;
}

export const atualizarProgresso = async (data: ProgressoPayload, token?: string) => {
  const res = await axios.post("http://localhost:8080/progresso", data, {
    headers: { Authorization: token ? `Bearer ${token}` : undefined },
  });
  return res.data;
};
