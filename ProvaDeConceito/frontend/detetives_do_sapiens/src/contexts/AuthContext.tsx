import { createContext, useContext, useMemo, useState, ReactNode } from "react";

type User = { email: string } | null;

type AuthContextType = {
    user: User;
    token: string | null;
    isAuthenticated: boolean;
    // agora login é assíncrono e chama o backend
    login: (email: string, password: string) => Promise<void>;
    logout: () => void;
};

const AuthContext = createContext<AuthContextType | undefined>(undefined);

// mesmo padrão do seu projeto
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
        // Qualquer credencial deve “funcionar”: se o backend responder 200/201, consideramos ok.
        // Implementação simples com JSON; ajuste para form-url-encoded se seu backend exigir.
        const res = await fetch(`${API_BASE}/login`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            // quaisquer credenciais
            body: JSON.stringify({ email, password }),
            // se seu backend usa cookies/sessão, descomente:
            // credentials: "include",
        });

        // aceita 200 ou 201
        if (!res.ok || (res.status !== 200 && res.status !== 201)) {
            const txt = await res.text().catch(() => "");
            throw new Error(txt || `Falha no login (HTTP ${res.status})`);
        }

        // se o backend devolver um token JSON, pegue; se não, use um token “dummy”
        let tokenFromApi = "session-ok";
        try {
            const data = await res.json();
            tokenFromApi = data?.token || tokenFromApi;
        } catch {
            // resposta não era JSON — tudo bem, seguimos com token dummy
        }

        setToken(tokenFromApi);
        setUser({ email });
        localStorage.setItem("token", tokenFromApi);
        localStorage.setItem("user", JSON.stringify({ email }));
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
