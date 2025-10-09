import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { PillButton } from "@/components/PillButton";

export default function Login() {
    const navigate = useNavigate();
    const [email, setEmail] = useState("");
    const [senha, setSenha] = useState("");
    const [showCadastro, setShowCadastro] = useState(false);

    return (
        <div
            className="min-h-screen bg-cover bg-center bg-no-repeat flex flex-col items-center justify-center relative"
            style={{ backgroundImage: "url('/assets/background.png')" }}
        >
            {/* Formulário principal */}
            <div className="flex flex-col items-center text-center">
                {/* Campos de login */}
                <div className="flex flex-col gap-4 text-4xl font-black text-black">
                    <label>
                        EMAIL:
                        <input
                            type="email"
                            placeholder="exemplo@exemplo.com"
                            value={email}
                            onChange={(e) => setEmail(e.target.value)}
                            className="block bg-pill-yellow border-2 border-black rounded-full text-center text-3xl px-6 py-2 mt-2 shadow-[2px_3px_0px_rgba(0,0,0,0.5)]"
                        />
                    </label>

                    <label>
                        SENHA:
                        <input
                            type="password"
                            placeholder="********"
                            value={senha}
                            onChange={(e) => setSenha(e.target.value)}
                            className="block bg-pill-yellow border-2 border-black rounded-full text-center text-3xl px-6 py-2 mt-2 shadow-[2px_3px_0px_rgba(0,0,0,0.5)]"
                        />
                    </label>
                </div>

                {/* Botões */}
                <div className="mt-6 flex flex-col items-center gap-3">
                    <button
                        onClick={() => setShowCadastro(true)}
                        className="text-2xl font-black underline text-pill-text"
                    >
                        CADASTRAR
                    </button>

                    <PillButton
                        size="large"
                        onClick={() => navigate("/professora")}
                    >
                        ENTRAR
                    </PillButton>
                </div>
            </div>

            {/* Botão VOLTAR no canto inferior esquerdo */}
            <div className="absolute bottom-6 left-6">
                <PillButton
                    size="large"
                    variant="primary"
                    onClick={() => navigate(-1)}
                >
                    VOLTAR
                </PillButton>
            </div>

            {/* Popup de cadastro */}
            {showCadastro && (
                <div className="fixed inset-0 bg-black/60 flex items-center justify-center z-50">
                    <div className="bg-gray-200 border-4 border-black rounded-3xl p-8 w-[400px] shadow-[8px_8px_0px_rgba(0,0,0,0.6)]">
                        <h2 className="bg-pill-yellow border-2 border-black rounded-full text-2xl font-extrabold text-center py-2 mb-4">
                            CADASTRO PROFESSOR(A)
                        </h2>

                        <div className="flex flex-col gap-4 text-xl font-black text-black">
                            <label>
                                EMAIL:
                                <input
                                    type="email"
                                    placeholder="exemplo@exemplo.com"
                                    className="block bg-pill-yellow border-2 border-black rounded-full text-center text-lg px-4 py-2 mt-1 shadow-[2px_3px_0px_rgba(0,0,0,0.5)] w-full"
                                />
                            </label>

                            <label>
                                SENHA:
                                <input
                                    type="password"
                                    placeholder="********"
                                    className="block bg-pill-yellow border-2 border-black rounded-full text-center text-lg px-4 py-2 mt-1 shadow-[2px_3px_0px_rgba(0,0,0,0.5)] w-full"
                                />
                            </label>

                            <label>
                                CONFIRMAR SENHA:
                                <input
                                    type="password"
                                    placeholder="********"
                                    className="block bg-pill-yellow border-2 border-black rounded-full text-center text-lg px-4 py-2 mt-1 shadow-[2px_3px_0px_rgba(0,0,0,0.5)] w-full"
                                />
                            </label>
                        </div>

                        {/* Botões no popup */}
                        <div className="flex justify-around mt-6">
                            <PillButton
                                variant="primary"
                                onClick={() => setShowCadastro(false)}
                            >
                                CONFIRMAR
                            </PillButton>

                            <PillButton
                                variant="secondary"
                                onClick={() => setShowCadastro(false)}
                            >
                                CANCELAR
                            </PillButton>
                        </div>
                    </div>
                </div>
            )}
        </div>
    );
}
