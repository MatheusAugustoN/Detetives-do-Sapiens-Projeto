import { createContext, useContext, useMemo, useState, ReactNode } from "react";

type User = { id: number; nome: string; email: string } | null;

type AuthContextType = {
  user: User;
  token: string | null;
  isAuthenticated: boolean;
  login: (email: string, password: string) => Promise<void>;
  logout: () => void;
};

const AuthContext = createContext<AuthContextType | undefined>(undefined);


const API_BASE =
  (import.meta.env.VITE_API_URL as string)?.replace(/\/+$/, "") ||
  "http://localhost:8080";

export function AuthProvider({ children }: { children: ReactNode }) {
  const [token, setToken] = useState<string | null>(() => localStorage.getItem("token"));
  const [user, setUser] = useState<User>(() => {
    const raw = localStorage.getItem("user");
    return raw ? JSON.parse(raw) : null;
  });

  async function login(email: string, password: string) {
    try {
      const res = await fetch(`${API_BASE}/login`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email, senha: password }), // backend espera "senha"
      });

      if (!res.ok) {
        const msg = await res.text();
        throw new Error(msg || "Falha ao autenticar");
      }

      const data = await res.json().catch(() => ({}));

      // 🔐 Garante que todos os campos estão presentes
      if (!data || !data.token || !data.email) {
        throw new Error("Resposta inválida do servidor");
      }

      const userData = {
        id: data.id ?? 0,
        nome: data.nome ?? "Usuário",
        email: data.email,
      };

      // 🔄 Atualiza estados e localStorage
      setToken(data.token);
      setUser(userData);

      localStorage.setItem("token", data.token);
      localStorage.setItem("user", JSON.stringify(userData));
    } catch (err: any) {
      console.error("Erro no login:", err);
      throw new Error(err?.message || "Erro inesperado ao autenticar.");
    }
  }

  function logout() {
    setToken(null);
    setUser(null);
    localStorage.removeItem("token");
    localStorage.removeItem("user");
  }

  const value = useMemo(
    () => ({
      user,
      token,
      isAuthenticated: !!token,
      login,
      logout,
    }),
    [token, user]
  );

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}

export function useAuth() {
  const ctx = useContext(AuthContext);
  if (!ctx) throw new Error("useAuth deve ser usado dentro de <AuthProvider>");
  return ctx;
}
