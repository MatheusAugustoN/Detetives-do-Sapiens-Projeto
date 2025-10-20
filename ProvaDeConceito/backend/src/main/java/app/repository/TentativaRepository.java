package app.repository;

import app.model.Tentativa;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Collections;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class TentativaRepository {

    // Usamos NamedParameterJdbcTemplate para lidar facilmente com a lista na cláusula IN
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    private static final RowMapper<Tentativa> TENTATIVA_ROW_MAPPER = (rs, rowNum) -> {
        Tentativa t = new Tentativa();
        t.setId(rs.getLong("id"));
        t.setProgressoId(rs.getLong("progressoId"));
        t.setMisteriold(rs.getLong("misteriold"));
        t.setAlternativaEscolhida(rs.getString("alternativaEscolhida"));
        t.setCorreta(rs.getBoolean("correta"));
        t.setTempoRespostaMs(rs.getLong("tempoRespostaMs"));
        t.setDataHora(rs.getTimestamp("dataHora").toLocalDateTime());
        return t;
    };

    /**
     * Busca todas as tentativas associadas a uma lista de IDs de Progresso.
     */
    public List<Tentativa> buscarListaProgressoID(List<Long> progressoIDs) {
        if (progressoIDs == null || progressoIDs.isEmpty()) {
            return Collections.emptyList();
        }

        final String sql = """
            SELECT * FROM Tentativa 
            WHERE progressoId IN (:ids)
        """;

        // Mapeia a lista de IDs para o parâmetro :ids
        MapSqlParameterSource parameters = new MapSqlParameterSource();
        parameters.addValue("ids", progressoIDs);

        return namedParameterJdbcTemplate.query(sql, parameters, TENTATIVA_ROW_MAPPER);
    }
}