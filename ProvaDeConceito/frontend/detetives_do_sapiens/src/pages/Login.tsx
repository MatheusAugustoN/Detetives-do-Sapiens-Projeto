import { FormEvent, useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import { useAuth } from "@/contexts/AuthContext";
import { PillButton } from "@/components/PillButton.tsx";

export default function Login() {
    const { login, isAuthenticated, user, logout } = useAuth();
    const navigate = useNavigate();
    const [email, setEmail] = useState(user?.email || "");
    const [password, setPassword] = useState("");
    const [submitting, setSubmitting] = useState(false);
    const [err, setErr] = useState<string | null>(null);

    async function onSubmit(e: FormEvent) {
        e.preventDefault();
        setErr(null);
        setSubmitting(true);
        try {
            await login(email || "professora@example.com", password || "123");
            // não redireciona automaticamente — a página permanece visível
        } catch (error: any) {
            setErr(error?.message || "Falha ao autenticar");
        } finally {
            setSubmitting(false);
        }
    }

    return (
        <div className="min-h-screen bg-background flex items-center justify-center p-6">
            <div className="w-full max-w-md rounded-3xl border-2 border-content-border bg-content-bg p-8">
                <div className="mb-6 text-center">
                    <div className="bg-pill-yellow text-pill-text border-2 border-pill-border rounded-full px-6 py-3 font-extrabold shadow-[2px_4px_0px_rgba(0,0,0,0.35)] inline-block">
                        LOGIN DA PROFESSORA
                    </div>
                </div>

                {isAuthenticated && (
                    <div className="mb-4 text-sm font-semibold text-green-700">
                        ✅ Você está logada {user?.email ? `como ${user.email}` : ""}.
                    </div>
                )}

                <form onSubmit={onSubmit} className="space-y-4">
                    <div>
                        <label className="block text-pill-text font-bold mb-2">E-MAIL</label>
                        <input
                            type="email"
                            placeholder="ex: prof@escola.com"
                            value={email}
                            onChange={(e) => setEmail(e.target.value)}
                            className="w-full bg-pill-yellow text-pill-text border-2 border-pill-border rounded-full px-4 py-3 font-semibold focus:outline-none focus:ring-2 focus:ring-pill-border focus:ring-offset-2"
                        />
                    </div>

                    <div>
                        <label className="block text-pill-text font-bold mb-2">SENHA</label>
                        <input
                            type="password"
                            placeholder="qualquer senha"
                            value={password}
                            onChange={(e) => setPassword(e.target.value)}
                            className="w-full bg-pill-yellow text-pill-text border-2 border-pill-border rounded-full px-4 py-3 font-semibold focus:outline-none focus:ring-2 focus:ring-pill-border focus:ring-offset-2"
                        />
                    </div>

                    {err && <p className="text-red-600 font-semibold text-sm">{err}</p>}

                    <div className="flex gap-3 pt-2">
                        <PillButton type="submit" disabled={submitting}>
                            {submitting ? "ENTRANDO..." : "ENTRAR"}
                        </PillButton>
                        {isAuthenticated ? (
                            <PillButton type="button" variant="secondary" onClick={logout}>
                                SAIR
                            </PillButton>
                        ) : (
                            <Link to="/" className="ml-auto">
                                <PillButton type="button" variant="secondary">VOLTAR</PillButton>
                            </Link>
                        )}
                    </div>
                </form>

                {isAuthenticated && (
                    <div className="mt-6 grid grid-cols-1 sm:grid-cols-2 gap-3">
                        <PillButton onClick={() => navigate("/professora")}>IR AO PAINEL</PillButton>
                        <PillButton onClick={() => navigate("/professora/turmas")}>
                            GERENCIAR TURMAS
                        </PillButton>
                    </div>
                )}
            </div>
        </div>
    );
}
