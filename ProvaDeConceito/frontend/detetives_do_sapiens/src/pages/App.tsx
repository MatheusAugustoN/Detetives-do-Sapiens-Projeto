import { useEffect, useState } from 'react'
import type { Pergunta } from "../types.tsx"
import Swal from 'sweetalert2'

function App() {

  const [pergunta, setPergunta] = useState<Pergunta | null>(null);

  useEffect(() => {
    fetch(`http://localhost:8080/getPergunta`)
      .then((resposta) => resposta.json())
      .then((data) => setPergunta(data))
      .catch((error) => console.error("Erro ao recuperar a pergunta: ", error));
  }, []);

  function handleAlternativaClicada(alternativaSelecionada: String) {
    // Nesse ponto eu deveria usar a alternativa correta salva no banco mas eu esqueci de colocar :p
    // TODO: colocar a alternativa correta na tabela de alternativas do banco
    if (alternativaSelecionada == "Gato") {
      Swal.fire({
        title: 'Resposta Certa!',
        icon: 'success',
        confirmButtonColor: '#b64432',
        confirmButtonText: 'Ok'
      });
    }
    else {
      Swal.fire({
        title: 'Resposta Errada!',
        icon: 'error',
        text: 'Clique em dica para escutar o barulho do animal!',
        confirmButtonColor: '#b64432',
        confirmButtonText: 'Dica'
      }).then(() => {
        if (pergunta?.audioUrl) {
          const audio = new Audio(pergunta.audioUrl);
          audio.play().catch((err) => {
            console.error("Erro ao tocar áudio:", err);
          });
        }
      });
    }
  }

  return (
    <div>
      {pergunta ? (
        <>
          <h1>{pergunta.texto}</h1>
          <img src={pergunta.imagemUrl} alt="Imagem da pergunta" />
          <ul>
            {pergunta.alternativas.map((alt, index) => (
              <button key={index} onClick={() => handleAlternativaClicada(alt)}>{alt}</button>
            ))}
          </ul>
        </>
      ) : (
        <p>Carregando pergunta...</p>
      )}
    </div>
  );
}

export default App
