import { useNavigate, useParams, useSearchParams } from "react-router-dom";
import { useState } from "react";
import { PillButton } from "@/components/PillButton";
import {
    useListTurmas,
    useDeleteTurma,
    useCreateTurma,
    useUpdateTurma,
} from "@/hooks/useTurmas";

type Draft = { nome: string; ano: string; turno: "MANHA" | "TARDE" | "NOITE" | "" };

const Field = ({
                   label,
                   children,
               }: { label: string; children: React.ReactNode }) => (
    <div>
        <label className="block text-pill-text font-bold mb-2">{label}</label>
        {children}
    </div>
);

const CreateModal = ({
                         open,
                         onClose,
                         onSubmit,
                         draft,
                         setDraft,
                         pending,
                     }: {
    open: boolean;
    onClose: () => void;
    onSubmit: (e: React.FormEvent<HTMLFormElement>) => void;
    draft: Draft;
    setDraft: React.Dispatch<React.SetStateAction<Draft>>;
    pending: boolean;
}) =>
    !open ? null : (
        <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/40 p-4">
            <div className="w-full max-w-md rounded-3xl border-2 border-content-border bg-content-bg p-6">
                <div className="mb-6 text-center">
                    <div className="bg-pill-yellow text-pill-text border-2 border-pill-border rounded-full px-6 py-3 font-extrabold shadow-[2px_4px_0px_rgba(0,0,0,0.35)] inline-block">
                        CADASTRANDO TURMA
                    </div>
                </div>

                <form onSubmit={onSubmit} className="space-y-5">
                    <Field label="TURMA:">
                        <input
                            type="text"
                            value={draft.nome}
                            onChange={(e) => setDraft((d) => ({ ...d, nome: e.target.value }))}
                            className="w-full bg-pill-yellow text-pill-text border-2 border-pill-border rounded-full px-4 py-3 font-semibold focus:outline-none focus:ring-2 focus:ring-pill-border focus:ring-offset-2"
                        />
                    </Field>

                    <Field label="ANO:">
                        <input
                            type="number"
                            min={1}
                            max={9}
                            value={draft.ano}
                            onChange={(e) => setDraft((d) => ({ ...d, ano: e.target.value }))}
                            className="w-full bg-pill-yellow text-pill-text border-2 border-pill-border rounded-full px-4 py-3 font-semibold focus:outline-none focus:ring-2 focus:ring-pill-border focus:ring-offset-2"
                        />
                    </Field>

                    <Field label="TURNO:">
                        <select
                            value={draft.turno}
                            onChange={(e) =>
                                setDraft((d) => ({ ...d, turno: e.target.value as Draft["turno"] }))
                            }
                            className="w-full bg-pill-yellow text-pill-text border-2 border-pill-border rounded-full px-4 py-3 font-semibold focus:outline-none focus:ring-2 focus:ring-pill-border focus:ring-offset-2"
                        >
                            <option value="">Selecione</option>
                            <option value="MANHA">MANHÃ</option>
                            <option value="TARDE">TARDE</option>
                            <option value="NOITE">NOITE</option>
                        </select>
                    </Field>

                    <div className="flex gap-3 pt-2">
                        <PillButton type="submit" disabled={pending}>
                            {pending ? "SALVANDO..." : "CONFIRMAR"}
                        </PillButton>
                        <PillButton type="button" variant="secondary" onClick={onClose} disabled={pending}>
                            CANCELAR
                        </PillButton>
                    </div>
                </form>
            </div>
        </div>
    );

const EditModal = ({
                       open,
                       onClose,
                       onSubmit,
                       draft,
                       setDraft,
                       pending,
                   }: {
    open: boolean;
    onClose: () => void;
    onSubmit: (e: React.FormEvent<HTMLFormElement>) => void;
    draft: Draft;
    setDraft: React.Dispatch<React.SetStateAction<Draft>>;
    pending: boolean;
}) =>
    !open ? null : (
        <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/40 p-4">
            <div className="w-full max-w-md rounded-3xl border-2 border-content-border bg-content-bg p-6">
                <div className="mb-6 text-center">
                    <div className="bg-pill-yellow text-pill-text border-2 border-pill-border rounded-full px-6 py-3 font-extrabold shadow-[2px_4px_0px_rgba(0,0,0,0.35)] inline-block">
                        EDITAR TURMA
                    </div>
                </div>

                <form onSubmit={onSubmit} className="space-y-5">
                    <Field label="TURMA:">
                        <input
                            type="text"
                            value={draft.nome}
                            onChange={(e) => setDraft((d) => ({ ...d, nome: e.target.value }))}
                            className="w-full bg-pill-yellow text-pill-text border-2 border-pill-border rounded-full px-4 py-3 font-semibold focus:outline-none focus:ring-2 focus:ring-pill-border focus:ring-offset-2"
                        />
                    </Field>

                    <Field label="ANO:">
                        <input
                            type="number"
                            min={1}
                            max={9}
                            value={draft.ano}
                            onChange={(e) => setDraft((d) => ({ ...d, ano: e.target.value }))}
                            className="w-full bg-pill-yellow text-pill-text border-2 border-pill-border rounded-full px-4 py-3 font-semibold focus:outline-none focus:ring-2 focus:ring-pill-border focus:ring-offset-2"
                        />
                    </Field>

                    <Field label="TURNO:">
                        <select
                            value={draft.turno}
                            onChange={(e) =>
                                setDraft((d) => ({ ...d, turno: e.target.value as Draft["turno"] }))
                            }
                            className="w-full bg-pill-yellow text-pill-text border-2 border-pill-border rounded-full px-4 py-3 font-semibold focus:outline-none focus:ring-2 focus:ring-pill-border focus:ring-offset-2"
                        >
                            <option value="">Selecione</option>
                            <option value="MANHA">MANHÃ</option>
                            <option value="TARDE">TARDE</option>
                            <option value="NOITE">NOITE</option>
                        </select>
                    </Field>

                    <div className="flex gap-3 pt-2">
                        <PillButton type="submit" disabled={pending}>
                            {pending ? "SALVANDO..." : "SALVAR"}
                        </PillButton>
                        <PillButton type="button" variant="secondary" onClick={onClose} disabled={pending}>
                            CANCELAR
                        </PillButton>
                    </div>
                </form>
            </div>
        </div>
    );

const TurmasList = () => {
    const navigate = useNavigate();

    const { id: idFromPath } = useParams<{ id: string }>();
    const [search] = useSearchParams();
    const professorId = Number(idFromPath ?? search.get("professorId")) || 1;

    const { data: turmas, isLoading, error } = useListTurmas(professorId);

    // delete
    const [confirmId, setConfirmId] = useState<number | null>(null);
    const deleteMutation = useDeleteTurma(professorId);

    // create
    const [showCreate, setShowCreate] = useState(false);
    const [createDraft, setCreateDraft] = useState<Draft>({ nome: "", ano: "", turno: "" });
    const createMutation = useCreateTurma(professorId);

    // edit
    const [showEdit, setShowEdit] = useState(false);
    const [editingId, setEditingId] = useState<number | null>(null);
    const [editDraft, setEditDraft] = useState<Draft>({ nome: "", ano: "", turno: "" });
    const updateMutation = useUpdateTurma(professorId);

    const getTurnoDisplay = (t: string) =>
        t === "MANHA" ? "MANHÃ" : t === "TARDE" ? "TARDE" : t === "NOITE" ? "NOITE" : t;

    // OPENs
    const openCreate = () => {
        setCreateDraft({ nome: "", ano: "", turno: "" });
        setShowCreate(true);
    };
    const openEdit = (t: { id?: number; nome: string; ano: number; turno: any }) => {
        if (!t.id) return;
        setEditingId(t.id);
        setEditDraft({ nome: t.nome, ano: String(t.ano), turno: t.turno });
        setShowEdit(true);
    };

    // SUBMITs
    const onCreateSubmit = async (e: React.FormEvent<HTMLFormElement>) => {
        e.preventDefault();
        const payload = {
            nome: createDraft.nome.trim(),
            ano: parseInt(createDraft.ano, 10),
            turno: createDraft.turno as "MANHA" | "TARDE" | "NOITE",
        };
        if (!payload.nome || Number.isNaN(payload.ano) || !payload.turno) return;
        await createMutation.mutateAsync(payload).catch(() => {});
        setShowCreate(false);
    };

    const onEditSubmit = async (e: React.FormEvent<HTMLFormElement>) => {
        e.preventDefault();
        if (!editingId) {
            console.warn("[UI] edit submit -> sem editingId");
            return;
        }

        const payload = {
            nome: editDraft.nome.trim(),
            ano: parseInt(editDraft.ano, 10),
            turno: editDraft.turno as "MANHA" | "TARDE" | "NOITE",
        };
        if (!payload.nome || Number.isNaN(payload.ano) || !payload.turno) return;
        await updateMutation.mutateAsync({ id: editingId, data: payload }).catch(() => {});
        setShowEdit(false);
    };

    return (
        <div className="min-h-screen bg-cover bg-center bg-no-repeat flex flex-col items-center p-8"
             style={{ backgroundImage: "url('/assets/background_image.png')" }}
        >
            <div className="mb-8">
                <div className="bg-pill-yellow text-pill-text border-2 border-pill-border rounded-full px-8 py-3 font-extrabold shadow-[2px_4px_0px_rgba(0,0,0,0.35)]">
                    TURMAS CADASTRADAS
                </div>
            </div>

            <div className="flex-1 w-full max-w-2xl bg-content-bg border-2 border-content-border rounded-3xl p-8 mb-8">
                {isLoading && (
                    <div className="flex items-center justify-center h-64">
                        <div className="text-center">
                            <div className="w-8 h-8 border-4 border-pill-yellow border-t-transparent rounded-full animate-spin mx-auto mb-4" />
                            <p className="text-pill-text font-bold">Carregando turmas...</p>
                        </div>
                    </div>
                )}

                {!isLoading && error && (
                    <div className="text-center">
                        <p className="text-red-600 font-bold mb-3">Erro ao carregar turmas</p>
                        <p className="text-sm text-red-700 mb-4">
                            {(error as Error).message ?? "Verifique o console (F12)."}
                        </p>
                        <PillButton onClick={() => window.location.reload()}>TENTAR NOVAMENTE</PillButton>
                    </div>
                )}

                {!isLoading && !error && (!turmas || turmas.length === 0) && (
                    <div className="flex items-center justify-center h-64 text-center">
                        <div>
                            <p className="text-pill-text font-bold mb-6 text-lg">Nenhuma turma cadastrada</p>
                            <PillButton onClick={openCreate}>CADASTRAR PRIMEIRA TURMA</PillButton>
                        </div>
                    </div>
                )}

                {!isLoading && !error && turmas && turmas.length > 0 && (
                    <div className="space-y-4 max-h-96 overflow-y-auto pr-2">
                        {turmas.map((turma) => (
                            <div
                                key={turma.id}
                                className="bg-white border border-content-border rounded-2xl p-4 shadow-sm relative cursor-pointer"
                                onClick={() => openEdit(turma)}
                            >
                                <div className="flex items-start justify-between gap-3">
                                    <h3 className="font-extrabold text-pill-text text-lg">{turma.nome}</h3>

                                    <button
                                        type="button"
                                        aria-label="Excluir turma"
                                        onClick={(e) => {
                                            e.stopPropagation();
                                            setConfirmId(turma.id!);
                                        }}
                                        className="shrink-0 inline-flex items-center justify-center rounded-full border-2 border-pill-border bg-pill-yellow px-3 py-1 font-bold text-pill-text shadow-[2px_3px_0px_rgba(0,0,0,0.35)] hover:translate-y-[1px] hover:shadow-[1px_2px_0px_rgba(0,0,0,0.35)] active:translate-y-[2px] active:shadow-none transition"
                                        title="Excluir turma"
                                    >
                                        <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="currentColor" className="w-4 h-4">
                                            <path d="M9 3a1 1 0 0 0-1 1v1H5.5a.5.5 0 0 0 0 1H6v12a2 2 0 0 0 2 2h8a2 2 0 0 0 2-2V6h.5a.5.5 0 0 0 0-1H16V4a1 1 0 0 0-1-1H9Zm1 2V4h5v1h-5Zm-1 3.5a.5.5 0 0 1 1 0v8a.5.5 0 0 1-1 0v-8Zm5 .5a.5.5 0 0 0-1 0v8a.5.5 0 0 0 1 0v-8Z" />
                                        </svg>
                                    </button>
                                </div>

                                <p className="text-pill-text mt-1">
                                    <span className="font-semibold">Ano:</span> {turma.ano}º
                                </p>
                                <p className="text-pill-text">
                                    <span className="font-semibold">Turno:</span> {getTurnoDisplay(turma.turno)}
                                </p>
                            </div>
                        ))}
                    </div>
                )}
            </div>

            <div className="flex gap-4">
                <PillButton onClick={openCreate}>CADASTRAR TURMA</PillButton>
                <PillButton variant="secondary" onClick={() => navigate("/professora")}>
                    VOLTAR
                </PillButton>
            </div>

            {/* Confirmação de exclusão */}
            {confirmId !== null && (
                <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/40 p-4">
                    <div className="w-full max-w-md rounded-3xl border-2 border-content-border bg-content-bg p-6">
                        <h2 className="mb-2 text-xl font-extrabold text-pill-text">Confirmar exclusão</h2>
                        <p className="mb-6 text-pill-text">Tem certeza que deseja excluir esta turma?</p>
                        <div className="flex items-center gap-3">
                            <PillButton
                                onClick={() => deleteMutation.mutateAsync(confirmId!).then(() => setConfirmId(null))}
                            >
                                {deleteMutation.isPending ? "EXCLUINDO..." : "EXCLUIR"}
                            </PillButton>
                            <PillButton
                                variant="secondary"
                                onClick={() => setConfirmId(null)}
                                disabled={deleteMutation.isPending}
                            >
                                CANCELAR
                            </PillButton>
                        </div>
                    </div>
                </div>
            )}

            {/* MODAIS INDEPENDENTES */}
            <CreateModal
                open={showCreate}
                onClose={() => setShowCreate(false)}
                onSubmit={onCreateSubmit}
                draft={createDraft}
                setDraft={setCreateDraft}
                pending={createMutation.isPending}
            />

            <EditModal
                open={showEdit}
                onClose={() => setShowEdit(false)}
                onSubmit={onEditSubmit}
                draft={editDraft}
                setDraft={setEditDraft}
                pending={updateMutation.isPending}
            />
        </div>
    );
};

export default TurmasList;
