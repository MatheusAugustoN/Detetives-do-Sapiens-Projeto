import { useNavigate, useLocation } from "react-router-dom";
import { useRef, useEffect } from 'react';
import { PillButton } from "@/components/PillButton";
import backgroundVideo from "@/assets/video_index.mp4"

const Index = () => {
  const navigate = useNavigate();

  const videoRef = useRef<HTMLVideoElement>(null);
  const location = useLocation();

  useEffect(() => {
    const videoElement = videoRef.current;
    if (!videoElement) return;

    const handleVideoEnd = () => {
      videoElement.currentTime = 0;
      videoElement.play().catch(() => { });
    };

    videoElement.addEventListener("ended", handleVideoEnd);

    // Força reload e play sempre que o componente monta ou a rota muda
    videoElement.load();
    videoElement.play().catch(error => {
      console.warn("Autoplay bloqueado:", error);
    });

    return () => {
      videoElement.removeEventListener("ended", handleVideoEnd);
      videoElement.pause();
      videoElement.src = '';
      videoElement.load();
    };
  }, [location.pathname]);

  return (
    <div className="relative min-h-screen flex flex-col items-center justify-center p-8 overflow-hidden">
      {/* Vídeo de fundo */}
      <video
        key={location.pathname}
        ref={videoRef}
        autoPlay
        muted
        playsInline
        className="absolute inset-0 w-full h-full object-cover -z-10"
      >
        <source src={backgroundVideo} type="video/mp4" />
        Seu navegador não suporta vídeos em HTML5.
      </video>

      {/* Botão PROFESSORA no topo direito */}
      <div className="absolute top-8 right-8">
        <PillButton onClick={() => navigate("/professora/login")}>
          PROFESSORA
        </PillButton>
      </div>

      {/* Botão INICIAR centralizado */}
      <div className="flex items-center justify-center mt-40">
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
