import { EstatisticasTurma } from "@/api/desempenho";
import { PillButton } from "@/components/PillButton";

interface TurmaDetalheModalProps {
  open: boolean;
  onClose: () => void;
  turmaNome: string;
  dados: EstatisticasTurma;
}

export const TurmaDetalheModal = ({ open, onClose, turmaNome, dados }: TurmaDetalheModalProps) => {
  if (!open) return null;

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/40 p-6">
      <div className="bg-yellow-100 border-4 border-black rounded-3xl p-8 w-full max-w-5xl overflow-y-auto max-h-[90vh] shadow-[6px_6px_0px_rgba(0,0,0,0.6)]">
        <div className="text-center mb-4">
          <div className="bg-yellow-300 border-2 border-black rounded-full px-6 py-2 inline-block">
            <h2 className="text-2xl font-extrabold uppercase text-black">
              Análise da {turmaNome}
            </h2>
          </div>
        </div>

        <div className="grid grid-cols-3 gap-6 text-center text-black font-bold">
          <div className="bg-yellow-200 border-2 border-black rounded-xl p-4">
            <p>Média de Estrelas</p>
            <p className="text-3xl">{dados.mediaEstrelas} ★</p>
          </div>
          <div className="bg-yellow-200 border-2 border-black rounded-xl p-4">
            <p>Média de Tentativas</p>
            <p className="text-3xl">{dados.mediaTentativas} 🎯</p>
          </div>
          <div className="bg-yellow-200 border-2 border-black rounded-xl p-4">
            <p>Tempo Médio</p>
            <p className="text-3xl">{dados.tempoMedio} ⏱️</p>
          </div>
        </div>

        <div className="mt-6 grid grid-cols-2 gap-6">
          <div className="bg-yellow-50 border-2 border-black rounded-xl p-4">
            <h3 className="font-extrabold mb-2 text-center">Precisão Geral</h3>
            <div className="flex flex-col items-center">
              <div className="w-40 h-40 rounded-full border-4 border-black flex items-center justify-center text-2xl font-extrabold bg-yellow-200">
                {dados.precisaoGeral}%
              </div>
            </div>
          </div>

          <div className="bg-yellow-50 border-2 border-black rounded-xl p-4">
            <h3 className="font-extrabold mb-2 text-center">Total de Medalhas</h3>
            {Object.entries(dados.medalhas).map(([tipo, qtd]) => (
              <p key={tipo}>
                🏅 <strong>{tipo}</strong>: {qtd}
              </p>
            ))}
          </div>
        </div>

        <div className="mt-6 bg-yellow-50 border-2 border-black rounded-xl p-4">
          <h3 className="font-extrabold mb-2 text-center">Média de Tentativas por Categoria</h3>
          {Object.entries(dados.mediaPorCategoria).map(([categoria, valor]) => (
            <div key={categoria} className="flex justify-between font-semibold">
              <span>{categoria}</span>
              <span>{valor}</span>
            </div>
          ))}
        </div>

        <div className="mt-6 bg-yellow-50 border-2 border-black rounded-xl p-4">
          <h3 className="font-extrabold mb-2 text-center">Percentual de Acerto por Tipo de Pista</h3>
          {Object.entries(dados.acertosPorPista).map(([tipo, pct]) => (
            <div key={tipo} className="flex justify-between font-semibold">
              <span>{tipo}</span>
              <span>{pct}%</span>
            </div>
          ))}
        </div>

        <div className="flex justify-center mt-6">
          <PillButton variant="secondary" onClick={onClose}>
            VOLTAR
          </PillButton>
        </div>
      </div>
    </div>
  );
};
