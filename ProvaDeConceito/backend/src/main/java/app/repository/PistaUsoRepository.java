package app.repository;

import app.model.PistaUso;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Collections;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class PistaUsoRepository {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    private static final RowMapper<PistaUso> PISTA_USO_ROW_MAPPER = (rs, rowNum) -> {
        PistaUso pu = new PistaUso();
        pu.setId(rs.getLong("id"));
        pu.setProgessoId(rs.getLong("progressoId"));
        pu.setMisterioId(rs.getLong("misteriold"));
        pu.setPistaId(rs.getString("pistaID"));
        pu.setOrdem(rs.getInt("ordem"));
        pu.setDataHora(rs.getTimestamp("dataHora").toLocalDateTime());
        pu.setTipoPista(rs.getString("tipoPista"));
        return pu;
    };

    /**
     * Busca todos os usos de pista associados a uma lista de IDs de Progresso.
     */
    public List<PistaUso> buscarListaProgressoID(List<Long> progressoIDs) {
        if (progressoIDs == null || progressoIDs.isEmpty()) {
            return Collections.emptyList();
        }

        final String sql = """
            SELECT * FROM PistaUso 
            WHERE progressoId IN (:ids)
        """;

        MapSqlParameterSource parameters = new MapSqlParameterSource();
        parameters.addValue("ids", progressoIDs);

        return jdbcTemplate.query(sql, parameters, PISTA_USO_ROW_MAPPER);
    }
}