package app.repository;

import app.model.Pista;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class PistaRepository {

    private final JdbcTemplate jdbcTemplate;

    private static final RowMapper<Pista> PISTA_RM = (rs, rowNum) ->{
        Pista pista = new Pista();
        pista.setId(rs.getLong("id"));
        pista.setConteudo(rs.getString("conteudo"));
        pista.setTipo(rs.getString("tipo"));
        pista.setMisterioID(rs.getLong("misterioID"));
        return pista;
    };

    public List<Pista> retornaPistasVinculadasMisterio(Long misterioID){
        final String sql = """
                SELECT id,conteudo,tipo,misterioID
                FROM pista
                WHERE misterioID = ?
            """;
            return jdbcTemplate.query(sql, PISTA_RM,  misterioID);
    }
}
