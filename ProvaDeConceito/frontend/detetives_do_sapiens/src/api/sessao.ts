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
    }
}
