package app.boundary;
import app.control.ControladorAutenticacao;

// Classe Boundary - EndPointLogin
public class EndPointLogin {
    private ControladorAutenticacao controladorAutenticacao;

    public EndPointLogin() {
        this.controladorAutenticacao = new ControladorAutenticacao();
    }

    // Método autenticar conforme especificação
    // POST /login
    public String autenticar(String email, String senha) {
        try {
            // Validação de campos obrigatórios
            if (email == null || email.trim().isEmpty() || senha == null || senha.trim().isEmpty()) {
                return exibirMensagemErro("Campos email e senha são obrigatórios.");
            }

            // Chama o controlador para autenticar
            boolean autenticado = controladorAutenticacao.autenticarProfessor(email, senha);

            if (autenticado) {
                // Gera token de sessão (simulado)
                String token = gerarToken(email);

                // Monta resposta de sucesso conforme especificação do documento
                String resposta = "{\n" +
                        "  \"mensagem\": \"Login realizado com sucesso.\",\n" +
                        "  \"email\": \"" + email + "\",\n" +
                        "  \"token\": \"" + token + "\"\n" +
                        "}";

                return resposta;
            } else {
                return exibirMensagemErro("Email ou senha inválidos.");
            }

        } catch (Exception e) {
            return exibirMensagemErro("Falha inesperada no servidor.");
        }
    }

    /**
     * Método para exibir mensagem de sucesso conforme especificação
     *
     * @param mensagem Mensagem de sucesso
     * @return JSON formatado
     */
    public String exibirMensagemSucesso(String mensagem) {
        return "{\"mensagem\": \"" + mensagem + "\"}";
    }

    /**
     * Método para exibir mensagem de erro conforme especificação
     *
     * @param mensagem Mensagem de erro
     * @return JSON formatado
     */
    public String exibirMensagemErro(String mensagem) {
        return "{\"erro\": \"" + mensagem + "\"}";
    }

    /**
     * Método auxiliar para gerar token de sessão
     *
     * @param email Email do professor
     * @return Token de sessão
     */
    private String gerarToken(String email) {
        // Implementação simples de geração de token
        // Em produção, usaria JWT ou similar
        return "token_" + email.hashCode() + "_" + System.currentTimeMillis();
    }

    /**
     * Classe interna para receber dados do JSON de login
     */
    public static class LoginRequest {
        private String email;
        private String senha;

        // Getters e setters
        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getSenha() {
            return senha;
        }

        public void setSenha(String senha) {
            this.senha = senha;
        }
    }
}