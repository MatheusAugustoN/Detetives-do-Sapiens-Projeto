import axios, { AxiosError } from 'axios';
import {Turma} from "@/api/turmas.ts";
import {getHeaders} from "@/api/client.ts";

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080';

export const api = axios.create({
    baseURL: API_BASE_URL,
    headers: {
        'Content-Type': 'application/json',
    },
    // Para casos onde o backend usa sessão/cookie
    withCredentials: false,
});

export interface Pista{
    id: number;
    conteudo: string;
    tipo: string;
}

export interface Resposta {
    id: number;
    descricao: string;
    ordem: number;
    tipo: string;
    status: boolean;
}

export interface Misterio {
    id: number;
    titulo: string;
    pistas: Pista[];
    respostas: Resposta[];
     sessaoMisterioId: number;
}


