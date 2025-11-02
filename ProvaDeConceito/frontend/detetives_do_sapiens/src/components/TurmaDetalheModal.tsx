import { DesempenhoTurma } from "@/api/desempenho";
import { PillButton } from "@/components/PillButton";

interface TurmaDetalheModalProps {
  open: boolean;
  onClose: () => void;
  turmaNome: string;
  dados: DesempenhoTurma;
}

export const TurmaDetalheModal = ({
  open,
  onClose,
  turmaNome,
  dados,
}: TurmaDetalheModalProps) => {
  if (!open) return null;

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/40 p-6">
      <div className="bg-yellow-100 border-4 border-black rounded-3xl p-8 w-full max-w-4xl overflow-y-auto max-h-[90vh] shadow-[6px_6px_0px_rgba(0,0,0,0.6)]">
        <div className="text-center mb-4">
          <div className="bg-yellow-300 border-2 border-black rounded-full px-6 py-2 inline-block">
            <h2 className="text-2xl font-extrabold uppercase text-black">
              Desempenho da {turmaNome}
            </h2>
          </div>
        </div>

        <div className="grid grid-cols-2 md:grid-cols-3 gap-6 text-center text-black font-bold">
          <div className="bg-yellow-200 border-2 border-black rounded-xl p-4">
            <p>Média de Pontuação</p>
            <p className="text-3xl">{dados.mediaPontuacao.toFixed(2)} ⭐</p>
          </div>
          <div className="bg-yellow-200 border-2 border-black rounded-xl p-4">
            <p>Tempo Médio</p>
            <p className="text-3xl">{Math.round(dados.mediaTempo / 1000)}s ⏱️</p>
          </div>
          <div className="bg-yellow-200 border-2 border-black rounded-xl p-4">
            <p>Taxa de Resolução</p>
            <p className="text-3xl">
              {Math.round((dados.totalResolvidos / Math.max(dados.totalMisterios, 1)) * 100)}%
            </p>
          </div>
        </div>

        <div className="mt-8 flex justify-center">
          <PillButton variant="secondary" onClick={onClose}>
            FECHAR
          </PillButton>
        </div>
      </div>
    </div>
  );
};
