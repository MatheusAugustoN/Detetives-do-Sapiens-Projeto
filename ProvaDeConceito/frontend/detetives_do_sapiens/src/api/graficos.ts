import axios from "axios";

export interface DistribuicaoEstrelas {
  tipo_pista: string;
  estrelas: number;
  total: number;
}

export interface TempoPorPista {
  tipo_pista: string;
  tempoMedioSegundos: number;
}

export interface GraficosTurma {
  distribuicaoEstrelas: DistribuicaoEstrelas[];
  tempoPorPista: TempoPorPista[];
}

export const getGraficosTurma = async (turmaId: number): Promise<GraficosTurma> => {
  const res = await axios.get(`http://localhost:8080/metricas/turma/${turmaId}/graficos`);
  return res.data;
};
