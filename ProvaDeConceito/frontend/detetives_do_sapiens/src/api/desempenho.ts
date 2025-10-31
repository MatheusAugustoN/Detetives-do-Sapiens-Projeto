export interface DesempenhoTurma {
  id: number;
  nome: string;
  indice: number;
  estrelas: number;
  tentativas: number;
}

export interface EstatisticasTurma {
  mediaEstrelas: number;
  mediaTentativas: number;
  tempoMedio: string;
  precisaoGeral: number;
  tiposPistas: Record<string, number>;
  medalhas: Record<string, number>;
  mediaPorCategoria: Record<string, number>;
  acertosPorPista: Record<string, number>;
}

// mock do desempenho detalhado
export const MOCK_DESEMPENHO_TURMA: EstatisticasTurma = {
  mediaEstrelas: 4.5,
  mediaTentativas: 1.3,
  tempoMedio: "2m45s",
  precisaoGeral: 85,
  tiposPistas: {
    Som: 20,
    Sombra: 10,
    Emoji: 15,
    Gráfico: 10,
    Palavra: 25,
    Operação: 20,
  },
  medalhas: {
    Ouro: 10,
    Prata: 6,
    Bronze: 4,
  },
  mediaPorCategoria: {
    Animais: 1.2,
    Objetos: 1.6,
    Profissões: 2.0,
  },
  acertosPorPista: {
    Som: 80,
    Emoji: 70,
    Gráfico: 75,
    Palavra: 90,
    Sombra: 60,
    Operação: 85,
  },
};
