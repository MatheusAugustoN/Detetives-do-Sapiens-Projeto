import { useNavigate } from "react-router-dom";
import { PillButton } from "@/components/PillButton";

const Index = () => {
    const navigate = useNavigate();

    return (
        <div className="min-h-screen bg-background flex flex-col items-center justify-center p-8">
            {/* Botão PROFESSORA no topo direito */}
            <div className="absolute top-8 right-8">
                <PillButton onClick={() => navigate("/professor(a)")}>
                    PROFESSOR
                </PillButton>
            </div>

            {/* Botão INICIAR centralizado */}
            <div className="flex items-center justify-center">
                <PillButton
                    size="large"
                    onClick={() => navigate("/selecionar-turma")}
                >
                    INICIAR
                </PillButton>
            </div>
        </div>
    );
};

export default Index;
