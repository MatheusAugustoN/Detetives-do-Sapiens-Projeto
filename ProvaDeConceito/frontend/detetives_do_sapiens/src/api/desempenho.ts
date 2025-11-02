import axios from "axios";

export interface DesempenhoTurma {
  turmaId: number;
  nomeTurma: string;
  mediaPontuacao: number;
  mediaTempo: number;
  totalResolvidos: number;
  totalMisterios: number;
  indiceDesempenho?: number; // calculado no front
}

export const getDesempenhoTurmas = async (
  professorId: number
): Promise<DesempenhoTurma[]> => {
  const res = await axios.get(
    `http://localhost:8080/metricas/professora/${professorId}/turmas`
  );
  return res.data;
};
