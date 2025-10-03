import { useState } from "react";
import { useLocation, useNavigate } from "react-router-dom";
import { PillButton } from "@/components/PillButton";

export interface Pista {
    id: number;
    conteudo: string;
    tipo: "TEXTO" | "IMAGEM" | "AUDIO";
}

export interface Resposta {
    id: number;
    conteudo: string;
    tipo: "TEXTO" | "IMAGEM" | "AUDIO";
    status: boolean; // true = correta
}

export interface Misterio {
    id: number;
    categoria: string;
    status: boolean;
    pistas: Pista[];
    respostas: Resposta[];
}

export interface Sessao {
    id: number;
    turma: { id: number; nome: string; ano: number; turno: string };
    misterios: Misterio[];
}

const Mystery = () => {
    const navigate = useNavigate();
    const location = useLocation();
    const sessao = (location.state as { sessao: Sessao })?.sessao;
    const [currentAudio, setCurrentAudio] = useState<HTMLAudioElement | null>(null);

    const [misterioIndex, setMisterioIndex] = useState(0);
    const [currentClueIndex, setCurrentClueIndex] = useState(0);
    const [removedAnswers, setRemovedAnswers] = useState<number[]>([]);
    const [showSuccessPopup, setShowSuccessPopup] = useState(false);

    const handlePlayAudio = (url: string) => {
        if (currentAudio) {
            currentAudio.pause();
            setCurrentAudio(null);
        }
        const audio = new Audio(url);
        audio.play().catch(() => console.log("Erro ao reproduzir áudio"));
        setCurrentAudio(audio);
    };

    if (!sessao) {
        return (
            <div className="min-h-screen flex flex-col items-center justify-center gap-4">
                <p className="text-red-600 font-bold">Nenhuma sessão recebida.</p>
                <PillButton onClick={() => navigate("/selecionar-turma")}>Voltar</PillButton>
            </div>
        );
    }

    const misterio = sessao.misterios[misterioIndex];
    const pistas = misterio.pistas;
    const respostas = misterio.respostas.filter(r => !removedAnswers.includes(r.id));

    const handleAnswerClick = (resposta: Resposta) => {
        if (resposta.status) {
            setShowSuccessPopup(true);
        } else {
            setRemovedAnswers(prev => [...prev, resposta.id]);
            if (currentClueIndex < pistas.length - 1) {
                setCurrentClueIndex(prev => prev + 1);
            }
        }
    };

    const handleNextMystery = () => {
        setShowSuccessPopup(false);
        setRemovedAnswers([]);
        setCurrentClueIndex(0);

        if (misterioIndex < sessao.misterios.length - 1) {
            setMisterioIndex(misterioIndex + 1);
        } else {
            navigate("/"); // fim da sessão → volta ao início
        }
    };

    const renderPista = (pista: Pista) => {
        switch (pista.tipo) {
            case "AUDIO":
                return (
                    <div className="flex justify-center items-center w-full h-full">
                        <button
                            onClick={() => handlePlayAudio(pista.conteudo)}
                            className="flex items-center justify-center w-20 h-20 bg-pill-yellow border-2 border-black rounded-lg shadow-md hover:bg-yellow-400 transition"
                        >
                            <img
                                src="/assets/audio_playing.gif"
                                alt="Reproduzindo áudio"
                                className="h-10 w-10"
                            />
                        </button>
                    </div>
                );
            case "IMAGEM":
                return (
                    <div className="flex justify-center items-center w-full h-full">
                        <img src={pista.conteudo} alt="Pista visual" className="max-h-40 rounded-lg" />
                    </div>
                );
            default: // TEXTO
                return (
                    <div className="flex justify-center items-center w-full h-full">
                        <p className="text-pill-text font-bold text-center text-2xl md:text-4xl lg:text-6xl">
                            {pista.conteudo}
                        </p>
                    </div>
                );

        }
    };

    const renderResposta = (r: Resposta) => {
        switch (r.tipo) {
            case "AUDIO":
                return (
                    <div className="flex justify-center items-center w-full h-full">
                        <img
                            src="/assets/audio_playing.gif"
                            alt="Reproduzir áudio"
                            className="h-8 w-8"
                        />
                    </div>
                );
            case "IMAGEM":
                return <img src={r.conteudo} alt="Resposta" className="w-full h-full flex justify-center items-center p-[15px]" />;
            default: // TEXTO
                return <span className="block text-center w-full">{r.conteudo}</span>;
        }
    };

    return (
        <div
            className="flex flex-col h-screen bg-cover bg-center bg-no-repeat p-10" // padding = 40px
            style={{ backgroundImage: "url('/assets/background_image.png')" }}
        >
            {/* Título */}
            <h1 className="text-3xl font-extrabold text-center bg-white/70 rounded-lg p-2 mb-6">
                Mistério {misterioIndex + 1}: {misterio.categoria}
            </h1>

            {/* Pistas - sempre lado a lado */}
            <div className="flex flex-grow-[2] bg-white/80 border-2 border-black rounded-2xl p-6 gap-6 w-full">
                {pistas.slice(0, currentClueIndex + 1).map(p => (
                    <div
                        key={p.id}
                        className="flex-1 border-2 border-gray-300 rounded-lg flex justify-center items-center"
                    >
                        {renderPista(p)}
                    </div>
                ))}
            </div>

            {/* Respostas */}
            <div className="flex-grow grid grid-cols-2 md:grid-cols-4 gap-6 w-full mt-6 text-lg md:text-xl lg:text-5xl">
                {respostas.map(r => (
                    <button
                        key={r.id}
                        onClick={() => handleAnswerClick(r)}
                        className="flex justify-center items-center border-2 rounded-xl font-bold
                     bg-pill-yellow text-pill-text hover:bg-pill-yellow/90 w-full h-full"
                    >
                        {renderResposta(r)}
                    </button>
                ))}
            </div>

            {/* Popup de progresso */}
            {showSuccessPopup && (
                <div className="fixed inset-0 bg-black/50 flex items-center justify-center z-50">
                    <div className="bg-white border-4 border-black rounded-3xl p-8 text-center w-[90%] max-w-4xl">
                        <h2 className="text-3xl font-extrabold mb-6 bg-pill-yellow px-6 py-2 rounded-full inline-block">
                            PROGRESSO
                        </h2>

                        {/* Grade de progresso */}
                        <div className="grid grid-cols-2 md:grid-cols-5 gap-6 mb-8">
                            {sessao.misterios.map((m, index) => {
                                let bgColor = "bg-gray-300"; // padrão cinza
                                if (index < misterioIndex) bgColor = "bg-green-400"; // já concluído
                                if (index === misterioIndex) bgColor = "bg-yellow-300"; // atual

                                return (
                                    <div
                                        key={m.id}
                                        className={`${bgColor} border-2 border-black rounded-2xl p-4 flex flex-col items-center justify-center`}
                                    >
                                        <span className="font-extrabold mb-2">MISTÉRIO {index + 1}</span>
                                        <span className="text-sm">Tempo: 00:00</span>
                                    </div>
                                );
                            })}
                        </div>

                        {/* Botão de continuar */}
                        <PillButton onClick={handleNextMystery}>
                            {misterioIndex < sessao.misterios.length - 1
                                ? "CONTINUAR"
                                : "FINALIZAR"}
                        </PillButton>
                    </div>
                </div>
            )}

        </div>
    );

};

export default Mystery;
