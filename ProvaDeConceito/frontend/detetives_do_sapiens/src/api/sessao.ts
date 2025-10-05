import axios from "axios";
import { Turma } from "@/api/turmas.ts";
import { Misterio } from "@/api/misterios.ts";
import { getHeaders } from "@/api/client.ts";

const API_BASE =
    (import.meta.env.VITE_API_URL as string)?.replace(/\/+$/, "") ||
    "http://localhost:8080";

export const api = axios.create({
    baseURL: API_BASE,
    headers: {
        "Content-Type": "application/json",
    },
    withCredentials: false,
});

// Interfaces alinhadas ao backend

export interface Sessao {
    idSessao: number;
    turma: Turma;
    misterios: Misterio[];
    statusSessao: string;
}

// POST /sessao -> retorna Sessao completa
export async function createSession(
    idTurma: number,
    n_misterios: number
): Promise<Sessao> {
    try {
        const res = await fetch(`${API_BASE}/sessao/${idTurma}`, {
            method: "POST",
            headers: getHeaders(),
            body: JSON.stringify({ n_misterios }),
        });

        if (!res.ok) {
            throw new Error(`Erro ao criar sessão: ${res.status}`);
        }

        const sessao: Sessao = await res.json();
        return sessao;
    } catch (err) {
        console.error("Erro ao criar sessão, retornando mock:", err);

        // 🔹 MOCK fallback
        const mockSessao: {
            idSessao: number;
            statusSessao: string;
            turma: {
                id: number;
                nome: string;
                ano: number;
                turno: string;
                professor: { id: number; email: string; hashSenha: string }
            };
            misterios: {
                id: number;
                titulo: string;
                pistas: ({ id: number; conteudo: string; tipo: string } | {
                    id: number;
                    conteudo: string;
                    tipo: string
                } | { id: number; conteudo: string; tipo: string })[];
                respostas: ({ id: number; descricao: string; ordem: number; tipo: string; status: boolean } | {
                    id: number;
                    descricao: string;
                    ordem: number;
                    tipo: string;
                    status: boolean
                })[]
            }[]
        } = {
            idSessao: -1,
            statusSessao: "ATIVA",
            turma: {
                id: 1,
                nome: "Turma Mock",
                ano: 5,
                turno: "MANHA",
                professor: { id: 1, email: "mock@teste.com", hashSenha: "123" },
            },
            misterios: [
                {
                    id: 1,
                    titulo: "Quem sou eu?",
                    pistas: [
                        { id: 1, conteudo: "L E _ _", tipo: "TEXTO" },
                        { id: 2, conteudo: "...", tipo: "IMAGEM" },
                        { id: 3, conteudo: "...", tipo: "AUDIO" },
                    ],
                    respostas: [
                        { id: 1, descricao: "Leão", ordem: 1, tipo: "TEXTO", status: true },
                        { id: 2, descricao: "Elefante", ordem: 2, tipo: "TEXTO", status: false },
                    ],
                },
            ],
        };

        return mockSessao;
    }
}
