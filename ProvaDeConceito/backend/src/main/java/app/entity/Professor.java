package app.entity;

import jakarta.persistence.*;

/**
 * Classe Professor - Entity
 * Responsável por guardar as informações referentes ao Professor
 * Entidade JPA para persistência no banco de dados
 */
@Entity
@Table(name = "professores")
public class Professor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String hashSenha;

    // Construtor padrão (obrigatório para JPA)
    public Professor() {
    }

    // Construtor com parâmetros
    public Professor(String email, String hashSenha) {
        this.email = email;
        this.hashSenha = hashSenha;
    }

    // Método específico conforme documentação
    public String getEmail() {
        return this.email;
    }

    // Getters e Setters completos
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getHashSenha() {
        return this.hashSenha;
    }

    public void setHashSenha(String hashSenha) {
        this.hashSenha = hashSenha;
    }

    // Métodos toString, equals e hashCode (boas práticas JPA)
    @Override
    public String toString() {
        return "Professor{" +
                "id=" + id +
                ", email='" + email + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Professor)) return false;
        Professor professor = (Professor) o;
        return id != null && id.equals(professor.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}