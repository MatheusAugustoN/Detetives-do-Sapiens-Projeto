import { useEffect, useState } from 'react'
import type { Pergunta } from "../types.tsx"

function App() {

  const [pergunta, setPergunta] = useState<Pergunta>();

  useEffect(() => {
    fetch(`http://localhost:8080/getPergunta`)
      .then((resposta) => resposta.json())
      .then((data) => setPergunta(data))
      .catch((error) => console.error("Erro ao recuperar a pergunta: ", error));
  }, []);

  return (
    <div>
      <h1>{pergunta.texto}</h1>
      <img src={pergunta.imagemUrl}></img>
      <ul>
        {pergunta.alternativas.map((alt, index) => (
          <button key={index}>{alt}</button>
        ))}
      </ul>
    </div>
  );
}

export default App
