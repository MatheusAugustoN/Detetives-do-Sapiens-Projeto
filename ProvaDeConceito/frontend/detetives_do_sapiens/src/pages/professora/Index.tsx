import { useNavigate } from "react-router-dom";
import { PillButton } from "@/components/PillButton";

const ProfessoraDashboard = () => {
    const navigate = useNavigate();

    return (
        <div className="min-h-screen bg-cover bg-center bg-no-repeat flex flex-col items-center justify-center p-8"
             style={{ backgroundImage: "url('/assets/background_image.png')" }}
        >
            {/* Botões principais centralizados */}
            <div className="flex flex-col gap-6 items-center">
                <PillButton
                    size="large"
                    onClick={() => navigate("/professora/turmas")}
                >
                    GERENCIAR TURMAS
                </PillButton>

                <PillButton
                    size="large"
                    onClick={() => {
                        // Placeholder para acompanhar desempenho
                        console.log("Acompanhar desempenho - não implementado");
                    }}
                >
                    ACOMPANHAR DESEMPENHO
                </PillButton>
            </div>

            {/* Botão SAIR no canto inferior direito */}
            <div className="absolute bottom-8 right-8">
                <PillButton
                    variant="secondary"
                    onClick={() => navigate("/")}
                >
                    SAIR
                </PillButton>
            </div>
        </div>
    );
};

export default ProfessoraDashboard;