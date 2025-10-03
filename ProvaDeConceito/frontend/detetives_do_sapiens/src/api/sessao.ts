import axios, { AxiosError } from 'axios';
import {Turma} from "@/api/turmas.ts";
import {Misterio} from "@/api/misterios.ts";
import {getHeaders} from "@/api/client.ts";

const API_BASE =
    (import.meta.env.VITE_API_URL as string)?.replace(/\/+$/, "") ||
    "http://localhost:8080";

export const api = axios.create({
    baseURL: API_BASE,
    headers: {
        'Content-Type': 'application/json',
    },
    // Para casos onde o backend usa sessão/cookie
    withCredentials: false,
});

export interface Sessao{
    id: number;
    turma: Turma;
    misterios: Misterio[];
}

//Post /sessao -> retora:[{id}]
export async function createSession(turma: Turma): Promise<Sessao> {
    try {
        const res = await fetch(`${API_BASE}/sessao`, {
            method: "POST",
            headers: getHeaders(),
            body: JSON.stringify({ turmaId: turma.id }),
        });

        if (!res.ok) {
            throw new Error(`Erro ao criar sessão: ${res.status}`);
        }

        const sessao: Sessao = await res.json();
        return sessao;
    } catch (err) {
        console.error("Erro ao criar sessão, retornando mock:", err);

        // 🔹 MOCK fallback
        const mockSessao: Sessao = {
            id: -1, // id negativo para indicar mock
            turma,
            misterios: [
                {
                    id: 1,
                    categoria: "Quem sou eu?",
                    status: true,
                    pistas: [
                        { id: 1, conteudo: "L E _ _", tipo: "TEXTO" },
                        { id: 2, conteudo: "https://upload.wikimedia.org/wikipedia/commons/7/73/Lion_waiting_in_Namibia.jpg", tipo: "IMAGEM" },
                        { id: 3, conteudo: "https://gfxsounds.com/wp-content/uploads/2021/06/African-male-lion-roaring.mp3", tipo: "AUDIO" },
                        { id: 4, conteudo: "É o Leão", tipo: "TEXTO" }
                    ],
                    respostas: [
                        { id: 1, conteudo: "https://upload.wikimedia.org/wikipedia/commons/7/73/Lion_waiting_in_Namibia.jpg", tipo: "IMAGEM", status: true },
                        { id: 2, conteudo: "Elefante", tipo: "TEXTO", status: false },
                        { id: 3, conteudo: "Girafa", tipo: "TEXTO", status: false },
                        { id: 4, conteudo: "Hiena", tipo: "TEXTO", status: false },
                    ],
                },
                {
                    id: 2,
                    categoria: "Descubra o objeto",
                    status: true,
                    pistas: [
                        { id: 1, conteudo: "Sou usado para escrever", tipo: "TEXTO" },
                        { id: 2, conteudo: "https://png.pngtree.com/png-clipart/20201224/ourlarge/pngtree-blue-fountain-pen-cartoon-illustration-png-image_2607236.jpg", tipo: "IMAGEM" },
                        { id: 3, conteudo: "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-2.mp3", tipo: "AUDIO" },
                        { id: 4, conteudo: "PQP é a caneta", tipo: "TEXTO" }
                    ],
                    respostas: [
                        { id: 1, conteudo: "Caneta", tipo: "TEXTO", status: true },
                        { id: 2, conteudo: "Mesa", tipo: "TEXTO", status: false },
                        { id: 3, conteudo: "Borracha", tipo: "TEXTO", status: false },
                        { id: 4, conteudo: "Caderno", tipo: "TEXTO", status: false },
                    ],
                },
            ],
        };



        return mockSessao;
    }
}