package app.repository;


import app.model.Progresso;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
@RequiredArgsConstructor // Injeta o JdbcTemplate (como no seu exemplo)
public class ProgressoRepository {

    private final JdbcTemplate jdbcTemplate;

    // Define o RowMapper (como no seu exemplo TURMA_RM)
    private static final RowMapper<Progresso> PROGRESSO_ROW_MAPPER = (rs, rowNum) -> {
        Progresso p = new Progresso();
        p.setId(rs.getLong("id"));
        p.setSessaoID(rs.getLong("sessaoID"));
        p.setMisterioID(rs.getLong("misterioID"));
        p.setPontuacaoObtida(rs.getInt("pontuacaoObtida"));
        p.setTempoResolucaoMs(rs.getLong("tempoResolucaoMs"));
        p.setResolvido(rs.getBoolean("resolvido"));
        return p;
    };

    /**
     * Busca todos os registros de Progresso para uma sessão específica,
     */
    public List<Progresso> buscarSessaoID(Long sessaoID) {
        // SQL "à mão" em bloco de texto (como no seu exemplo)
        final String sql = """
            SELECT * FROM Progresso 
            WHERE sessaoID = ?
        """;

        // Usa jdbcTemplate.query
        return jdbcTemplate.query(sql, PROGRESSO_ROW_MAPPER, sessaoID);
    }
}