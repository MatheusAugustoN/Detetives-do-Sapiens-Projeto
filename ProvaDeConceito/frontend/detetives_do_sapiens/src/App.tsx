import { Toaster } from "@/components/ui/toaster";
import { Toaster as Sonner } from "@/components/ui/sonner";
import { TooltipProvider } from "@/components/ui/tooltip";
import { QueryClient, QueryClientProvider } from "@tanstack/react-query";
import { BrowserRouter, Routes, Route } from "react-router-dom";
import Index from "./pages/Index";
import NotFound from "./pages/NotFound";
import SelecionarTurma from "./pages/SelecionarTurma";
import ProfessoraDashboard from "./pages/professora/Index";
import TurmasList from "./pages/professora/turmas/Index";
import CadastrarTurma from "./pages/professora/turmas/Cadastrar";

const queryClient = new QueryClient();

const App = () => (
    <QueryClientProvider client={queryClient}>
        <TooltipProvider>
            <Toaster />
            <Sonner />
            <BrowserRouter>
                <Routes>
                    <Route path="/" element={<Index />} />
                    <Route path="/selecionar-turma" element={<SelecionarTurma />} />
                    <Route path="/professora" element={<ProfessoraDashboard />} />
                    <Route path="/professora/turmas" element={<TurmasList />} />
                    <Route path="/professora/turmas/cadastrar" element={<CadastrarTurma />} />
                    {/* ADD ALL CUSTOM ROUTES ABOVE THE CATCH-ALL "*" ROUTE */}
                    <Route path="*" element={<NotFound />} />
                </Routes>
            </BrowserRouter>
        </TooltipProvider>
    </QueryClientProvider>
);

export default App;
