import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { DesempenhoHeader } from "@/components/DesempenhoHeader";
import { TurmaCard } from "@/components/TurmaCard";
import { PillButton } from "@/components/PillButton";
import { TurmaDetalheModal } from "@/components/TurmaDetalheModal";
import { DesempenhoTurma, MOCK_DESEMPENHO_TURMA } from "@/api/desempenho";

const MOCK_TURMAS: DesempenhoTurma[] = [
  { id: 1, nome: "Turma 201", indice: 100, estrelas: 4.5, tentativas: 1.2 },
  { id: 2, nome: "Turma 202", indice: 99, estrelas: 4.4, tentativas: 1.3 },
  { id: 3, nome: "Turma 203", indice: 95, estrelas: 4.3, tentativas: 1.4 },
  { id: 4, nome: "Turma 204", indice: 87, estrelas: 4.0, tentativas: 2.2 },
  { id: 5, nome: "Turma 205", indice: 83, estrelas: 4.0, tentativas: 2.3 },
  { id: 6, nome: "Turma 206", indice: 81, estrelas: 3.9, tentativas: 2.2 },
  { id: 7, nome: "Turma 207", indice: 81, estrelas: 3.9, tentativas: 2.2 },
  { id: 8, nome: "Turma 208", indice: 80, estrelas: 3.8, tentativas: 2.2 },
];

const AcompanharDesempenho = () => {
  const [ordem, setOrdem] = useState<"melhor" | "pior">("melhor");
  const [turmaSelecionada, setTurmaSelecionada] = useState<DesempenhoTurma | null>(null);
  const navigate = useNavigate();

  const turmasOrdenadas = [...MOCK_TURMAS].sort((a, b) =>
    ordem === "melhor" ? b.indice - a.indice : a.indice - b.indice
  );

  return (
    <div
      className="min-h-screen flex flex-col items-center justify-between bg-cover bg-center bg-no-repeat p-6"
      style={{ backgroundImage: "url('/assets/background_image.png')" }}
    >
      <div className="w-full max-w-5xl bg-white/70 rounded-3xl border-4 border-black p-6 shadow-lg">
        <DesempenhoHeader />

        <div className="grid grid-cols-5 gap-4 justify-items-center">
          {turmasOrdenadas.map((turma, idx) => (
            <div key={turma.id} onClick={() => setTurmaSelecionada(turma)} className="cursor-pointer">
              <TurmaCard turma={turma} posicao={idx + 1} />
            </div>
          ))}
        </div>

        <div className="flex justify-center items-center gap-4 mt-6">
          <PillButton
            variant={ordem === "pior" ? "primary" : "secondary"}
            onClick={() => setOrdem("pior")}
          >
            PIOR
          </PillButton>

          <span className="font-bold text-black text-lg">↔ ORDENAR ↔</span>

          <PillButton
            variant={ordem === "melhor" ? "primary" : "secondary"}
            onClick={() => setOrdem("melhor")}
          >
            MELHOR
          </PillButton>
        </div>
      </div>

      <div className="mt-8">
        <PillButton variant="secondary" onClick={() => navigate(-1)}>
          VOLTAR
        </PillButton>
      </div>

      {turmaSelecionada && (
        <TurmaDetalheModal
          open={!!turmaSelecionada}
          turmaNome={turmaSelecionada.nome}
          dados={MOCK_DESEMPENHO_TURMA}
          onClose={() => setTurmaSelecionada(null)}
        />
      )}
    </div>
  );
};

export default AcompanharDesempenho;
