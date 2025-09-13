package app.DetetivesdoSapiens.Repository;

import app.DetetivesdoSapiens.entidade.Turma;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TurmaRepository extends JpaRepository<Turma, Long> {

}