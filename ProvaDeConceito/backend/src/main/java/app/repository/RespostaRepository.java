package app.repository;

import app.model.Resposta;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class RespostaRepository {

    private final JdbcTemplate jdbcTemplate;

    private static final RowMapper<Resposta> RESPOSTA_RM = (rs, rowNum) -> {
        Resposta resposta = new Resposta();
        resposta.setId(rs.getLong("id"));
        resposta.setDescricao(rs.getString("descricao"));
        resposta.setOrdem(rs.getInt("ordem"));
        resposta.setCategoria(rs.getString("categoria"));
        resposta.setMisterioID(rs.getLong("misterio_id"));
        return resposta;
    };

    public List<Resposta> alternativasMisterioID(Long misterioID) {
        String sql = """
        SELECT id, descricao, ordem, categoria , misterio_id 
        FROM respostas 
        WHERE misterio_id = ?
        """;
        return jdbcTemplate.query(sql, RESPOSTA_RM, misterioID);
    }

    public List<Resposta> buscaIncorretaCategoria(String categoria, int limite) {
        String sql = """
                SELECT r.id, r.descricao, r.ordem, r.categoria, r.misterio_id
                FROM respostas r
                JOIN misterios m ON r.misterio_id = m.id
                WHERE r.categoria = ? AND r.descricao <> m.solucao
                ORDER BY RANDOM()
                LIMIT ?
                """;
        return jdbcTemplate.query(sql, RESPOSTA_RM, categoria, limite);
    }

    public Resposta buscaCorretaMisterio(Long misterioID) {
        String sql = """
                SELECT r.id, r.descricao, r.ordem, r.categoria, r.misterio_id
                FROM respostas r
                JOIN misterios m ON r.misterio_id = m.id
                WHERE r.misterio_id = ? AND r.descricao = m.solucao
                """;
        return jdbcTemplate.queryForObject(sql, RESPOSTA_RM, misterioID);
    }
}
