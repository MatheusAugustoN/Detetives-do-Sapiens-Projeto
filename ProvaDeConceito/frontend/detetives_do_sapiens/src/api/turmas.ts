import {  getHeaders } from "./client";

// src/api/turmas.ts
const API_BASE =
    (import.meta.env.VITE_API_URL as string)?.replace(/\/+$/, "") ||
    "http://localhost:8080";

// 👇 ajuda a confirmar qual URL o browser está usando
console.log("[API] VITE_API_URL =", import.meta.env.VITE_API_URL);
console.log("[API] API_BASE =", API_BASE);

export interface Turma {
  id: number;  // agora obrigatório
  nome: string;
  ano: number;
  turno: "MANHA" | "TARDE" | "NOITE" | string;
  professorId?: number;
}


export interface CreateTurmaPayload {
  nome: string;
  ano: number;
  turno: "MANHA" | "TARDE" | "NOITE";
}

export interface UpdateTurmaPayload {
  nome: string;
  ano: number;
  turno: "MANHA" | "TARDE" | "NOITE";
}

// GET /turma  -> retorna: [{ id, nome, ano, turno }]
export async function listAllTurmas(): Promise<Turma[]> {
  const url = `${API_BASE}/turma`; // <<-- mudou aqui

  const res = await fetch(url, {
    method: "GET",
    headers: { "Content-Type": "application/json" },
  });

  if (!res.ok) {
    const text = await res.text().catch(() => "");
    throw new Error(`HTTP ${res.status} ao buscar todas as turmas. ${text}`);
  }

  return res.json();
}


// GET /turma/professor/{id}/turmas
export async function listTurmas(professorId: number): Promise<Turma[]> {
  const url = `${API_BASE}/turma/professor/${professorId}/turmas`;
  console.log("[API] GET", url);
  const res = await fetch(url, { headers: { "Content-Type": "application/json" } });

  if (!res.ok) {
    const text = await res.text().catch(() => "");
    throw new Error(`HTTP ${res.status} ao buscar turmas. ${text}`);
  }
  return res.json();
}

// POST /turma
export async function createTurma(payload: CreateTurmaPayload): Promise<Turma> {
  const res = await fetch(`${API_BASE}/turma`, {
    method: "POST",
    headers: getHeaders(),       // inclui Content-Type + Authorization (se houver token)
    credentials: "include",      // <-- mantenha se o backend autentica por cookie de sessão
    body: JSON.stringify(payload),
  });

  // Unauthorized / Forbidden
  if (res.status === 401 || res.status === 403) {
    const msg = (await res.text().catch(() => "")) || "Não autorizado.";
    const err: any = new Error(msg);
    err.type = "unauthorized";
    throw err;
  }

  if (!res.ok) {
    let bodyText = "";
    try { bodyText = await res.text(); } catch {}

    // tenta interpretar JSON com erros de validação do Spring
    try {
      const json = bodyText ? JSON.parse(bodyText) : {};
      if (json && (json.fieldErrors || json.errors)) {
        const fieldErrors: Record<string, string> = {};
        const list = (json.fieldErrors || json.errors) as Array<any>;
        for (const fe of list) {
          const field = fe.field || fe.name || fe.propertyPath || "geral";
          const msg = fe.defaultMessage || fe.message || bodyText || "Erro de validação";
          fieldErrors[field] = msg;
        }
        const err: any = new Error("Erro de validação");
        err.type = "validation";
        err.errors = fieldErrors;
        throw err;
      }
      if (json && json.message) {
        const err: any = new Error(json.message);
        err.type = "server";
        throw err;
      }
    } catch {
      // não era JSON; segue com texto puro
    }

    const err: any = new Error(bodyText || `HTTP ${res.status}`);
    err.type = res.status === 409 ? "conflict" : "server";
    throw err;
  }

  // sucesso
  return res.json(); // espera DTO com id
}

//DELETE TURMA
export async function deleteTurma(id: number): Promise<void> {
  const res = await fetch(`${API_BASE}/turma/${id}`, { method: "DELETE" });

  if (res.status === 204) return;

  const text = await res.text().catch(() => "");
  if (res.status === 404) {
    const e: any = new Error(text || "Turma não encontrada");
    e.type = "not_found";
    throw e;
  }
  if (res.status === 409) {
    const e: any = new Error(text || "Turma possui vínculos e não pode ser excluída.");
    e.type = "conflict";
    throw e;
  }
  const e: any = new Error(text || `HTTP ${res.status}`);
  e.type = "server";
  throw e;
}

export async function updateTurma(id: number, payload: CreateTurmaPayload) {
  const url = `${API_BASE}/turma/${id}`;
  console.log("[API] PUT", url, payload);
  const res = await fetch(url, {
    method: "PUT",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(payload),
  });
  if (!res.ok) throw new Error(await res.text().catch(() => `HTTP ${res.status}`));
  try { return await res.json(); } catch { return null as any; }
}