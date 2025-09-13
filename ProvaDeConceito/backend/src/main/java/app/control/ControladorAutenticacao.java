package app.control;

import app.repository.ProfessorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

/**
 * Classe ControladorAutenticacao
 * Responsável por realizar a autenticação do professor no sistema
 * Gerencia o ciclo de vida da sessão do usuário (login e logout)
 */
@Service
public class ControladorAutenticacao {

    // TODO: Injetar repository quando a entidade Professor for criada
    @Autowired
    private ProfessorRepository professorRepository;


    /**
     * Recebe e-mail e senha fornecidos pelo usuário
     * Aplica função de hash à senha e compara com o hash armazenado no banco
     * Verifica se as credenciais correspondem a um usuário válido
     *
     * @param email Email do professor
     * @param senha Senha do professor
     * @return true se as credenciais forem válidas, false caso contrário
     */
    public boolean autenticarProfessor(String email, String senha) {
        try {
            // Validar se os parâmetros não são nulos ou vazios
            if (email == null || email.trim().isEmpty() ||
                    senha == null || senha.trim().isEmpty()) {
                return false;
            }

            // Gerar hash da senha fornecida
            String senhaHash = gerarHashSenha(senha);

            // TODO: Buscar professor no banco pelo email
            // Professor professor = professorRepository.findByEmail(email);

            // TODO: Comparar senhaHash com professor.getSenhaHash()
            // Por enquanto, simulação para teste:
            // return professor != null && senhaHash.equals(professor.getSenhaHash());

            // SIMULAÇÃO TEMPORÁRIA - remover quando implementar o banco
            if ("professor@escola.com".equals(email) && verificarSenhaTemporaria(senha)) {
                System.out.println("Autenticação bem-sucedida para: " + email);
                return true;
            }

            System.out.println("Falha na autenticação para: " + email);
            return false;

        } catch (Exception e) {
            System.err.println("Erro durante autenticação: " + e.getMessage());
            return false;
        }
    }

    /**
     * Realiza as operações necessárias para finalizar a sessão do professor
     * Remove tokens de sessão e limpa dados temporários
     */
    public void encerrarSessao() {
        try {
            // TODO: Implementar lógica de logout
            // - Invalidar token de sessão
            // - Limpar cache de usuário
            // - Log da ação de logout

            System.out.println("Sessão encerrada com sucesso");

        } catch (Exception e) {
            System.err.println("Erro ao encerrar sessão: " + e.getMessage());
        }
    }

    /**
     * Método privado para gerar hash SHA-256 da senha
     *
     * @param senha Senha em texto plano
     * @return Hash da senha em Base64
     */
    private String gerarHashSenha(String senha) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(senha.getBytes("UTF-8"));
            return Base64.getEncoder().encodeToString(hash);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao gerar hash da senha", e);
        }
    }

    /**
     * MÉTODO TEMPORÁRIO - apenas para teste
     * Remover quando implementar integração com banco
     */
    private boolean verificarSenhaTemporaria(String senha) {
        // Simulando verificação de senha
        String senhaCorreta = "123456"; // senha de teste
        return senhaCorreta.equals(senha);
    }

    /**
     * Método utilitário para validar formato de email
     *
     * @param email Email a ser validado
     * @return true se o formato estiver correto
     */
    private boolean validarFormatoEmail(String email) {
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email != null && email.matches(regex);
    }
}