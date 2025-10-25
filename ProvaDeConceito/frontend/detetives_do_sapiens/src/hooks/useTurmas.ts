// src/hooks/useTurmas.ts
import { useQuery, useMutation, useQueryClient } from "@tanstack/react-query";
import { listTurmas, createTurma, listAllTurmas, deleteTurma, updateTurma,type UpdateTurmaPayload, type CreateTurmaPayload, type Turma } from "@/api/turmas";
import { useToast } from "@/hooks/use-toast";

export type { Turma }; // reusa o tipo da API

export function useListTurmas(professorId: number) {
  return useQuery({
    queryKey: ["turmas", professorId],
    queryFn: () => listTurmas(professorId),
    enabled: Number.isFinite(professorId) && professorId > 0,
    retry: 0,
    refetchOnWindowFocus: false,
  });
}
export function   useListAllTurmas() {
  return useQuery({
    queryKey: ['all-turmas'],
    queryFn: listAllTurmas,     // agora vai em /turma
    retry: 0,
    refetchOnWindowFocus: false,
    staleTime: 60_000,          // opcional: cache por 1 min
  });
}

export function useCreateTurma(professorIdForRefetch?: number) {
  const qc = useQueryClient();
  const { toast } = useToast();

  return useMutation({
    mutationFn: (p: CreateTurmaPayload) => createTurma(p),
    onSuccess: () => {
      if (professorIdForRefetch != null) {
        qc.invalidateQueries({ queryKey: ["turmas", professorIdForRefetch] });
      } else {
        qc.invalidateQueries({ queryKey: ["turmas"] });
      }
      toast({ title: "Sucesso", description: "Turma cadastrada!" });
    },
    onError: (error: any) => {
      if (error?.type === "server" || error?.type === "conflict") {
        toast({
          title: "Erro ao cadastrar",
          description: error.message || "Tente novamente.",
          variant: "destructive",
        });
      }
    },
  });
}

export function useDeleteTurma(professorIdForRefetch?: number) {
  const qc = useQueryClient();
  const { toast } = useToast();

  return useMutation({
    mutationFn: (id: number) => deleteTurma(id),
    onSuccess: () => {
      if (professorIdForRefetch != null) {
        qc.invalidateQueries({ queryKey: ["turmas", professorIdForRefetch] });
      } else {
        qc.invalidateQueries({ queryKey: ["turmas"] });
      }
      toast({ title: "Turma excluída com sucesso!" });
    },
    onError: (err: any) => {
      const msg =
          err?.message ||
          (err?.type === "conflict"
              ? "Não é possível excluir: há registros vinculados."
              : "Falha ao excluir turma.");
      toast({ title: "Erro", description: msg, variant: "destructive" });
    },
  });
}

//PUT TURMA
export function useUpdateTurma(professorIdForRefetch: number) {
  const qc = useQueryClient();
  const { toast } = useToast();
  return useMutation({
    mutationFn: ({ id, data }: { id: number; data: CreateTurmaPayload }) =>
        updateTurma(id, data),
    onMutate: (p) => console.log("[HOOK] updateTurma -> onMutate", p),
    onSuccess: () => {
      console.log("[HOOK] updateTurma -> onSuccess");
      qc.invalidateQueries({ queryKey: ["turmas", professorIdForRefetch] });
      toast({ title: "Sucesso", description: "Turma atualizada!" });
    },
    onError: (error: any) => {
      console.error("[HOOK] updateTurma -> onError", error);
      toast({
        title: "Falha ao atualizar",
        description: error?.message || "Não foi possível atualizar a turma.",
        variant: "destructive",
      });
    },
  });
}