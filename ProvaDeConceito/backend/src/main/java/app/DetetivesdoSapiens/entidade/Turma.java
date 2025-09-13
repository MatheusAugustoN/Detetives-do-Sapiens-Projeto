package app.DetetivesdoSapiens.entidade;

import app.entity.Professor;
import jakarta.persistence.*;


@Entity
public class Turma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private int ano;
    private String turno;

   // @ManyToOne
   // @JoinColumn(name = "professor_id");
    private Professor professor;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getAno() {
        return ano;
    }
    public void setAno(int ano) {
        this.ano = ano;
    }
    public String getTurno() {
        return turno;
    }
    public void setTurno(String turno){
        this.turno = turno;
    }

    public Professor getProfessor() {
        return professor;
    }
    public void setProfessor(Professor professor){
        this.professor = professor;
    }
}
