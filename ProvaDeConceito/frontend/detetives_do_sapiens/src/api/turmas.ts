// src/api/turmas.ts
import { getHeaders } from "@/api/client";

export interface Turma {
  id: number;
  nome: string;
  ano: number;
  turno: string;
}

export interface CreateTurmaPayload {
  nome: string;
  ano: number;
  turno: "MANHA" | "TARDE" | "NOITE";
}

export interface UpdateTurmaPayload extends CreateTurmaPayload {}

const API_BASE =
  (import.meta.env.VITE_API_URL as string)?.replace(/\/+$/, "") ||
  "http://localhost:8080";

// Função auxiliar que inclui o Authorization header
function authHeaders(token?: string) {
  return {
    ...getHeaders(),
    ...(token ? { Authorization: `Bearer ${token}` } : {}),
  };
}

// src/api/turmas.ts
export async function listTurmas(token?: string): Promise<Turma[]> {
  const res = await fetch(`${API_BASE}/turma/professor/turmas`, {
    method: "GET",
    headers: authHeaders(token),
  });

  if (!res.ok) {
    const msg = await res.text();
    throw new Error(msg || "Falha ao carregar turmas");
  }

  return res.json();
}



// GET /turma
export async function listAllTurmas(token?: string): Promise<Turma[]> {
  const res = await fetch(`${API_BASE}/turma`, {
    method: "GET",
    headers: authHeaders(token),
  });
  if (!res.ok) throw new Error("Falha ao carregar turmas");
  return res.json();
}

// POST /turma
export async function createTurma(payload: CreateTurmaPayload, token?: string): Promise<Turma> {
  const res = await fetch(`${API_BASE}/turma`, {
    method: "POST",
    headers: authHeaders(token),
    body: JSON.stringify(payload),
  });
  if (!res.ok) {
    const msg = await res.text();
    throw new Error(`Erro ao criar turma: ${msg}`);
  }
  return res.json();
}

// DELETE /turma/{id}
export async function deleteTurma(id: number, token?: string): Promise<void> {
  const res = await fetch(`${API_BASE}/turma/${id}`, {
    method: "DELETE",
    headers: authHeaders(token),
  });
  if (!res.ok) {
    const msg = await res.text();
    throw new Error(`Erro ao excluir turma: ${msg}`);
  }
}

// PUT /turma/{id}
export async function updateTurma(
  id: number,
  payload: UpdateTurmaPayload,
  token?: string
): Promise<Turma> {
  const res = await fetch(`${API_BASE}/turma/${id}`, {
    method: "PUT",
    headers: authHeaders(token),
    body: JSON.stringify(payload),
  });
  if (!res.ok) {
    const msg = await res.text();
    throw new Error(`Erro ao atualizar turma: ${msg}`);
  }
  return res.json();
}
