package app.repository;

import app.model.PistaUso;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class PistaUsoRepository {

    // já existia
    private final NamedParameterJdbcTemplate jdbcTemplate;

    // 🔹 novo para insert
    private final JdbcTemplate plainJdbc;

    private static final RowMapper<PistaUso> PISTA_USO_ROW_MAPPER = (rs, rowNum) -> {
        PistaUso pu = new PistaUso();
        pu.setId(rs.getLong("id"));
        pu.setProgessoId(rs.getLong("progressoId"));
        pu.setMisterioId(rs.getLong("misterioId"));
        pu.setPistaId(rs.getString("pistaID"));
        pu.setOrdem(rs.getInt("ordem"));
        pu.setDataHora(rs.getTimestamp("dataHora").toLocalDateTime());
        pu.setTipoPista(rs.getString("tipoPista"));
        return pu;
    };

    /**
     * ✅ novo
     * Insere um registro de uso de pista.
     */
    public Long inserirPistaUso(Long progressoId,
                                Long misterioId,
                                Long pistaId,
                                Integer ordem,
                                String tipoPista) {

        final String sql = """
                INSERT INTO PistaUso
                    (progressoId, misterioId, pistaID, ordem, dataHora, tipoPista)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        KeyHolder kh = new GeneratedKeyHolder();

        plainJdbc.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, progressoId);
            ps.setLong(2, misterioId);
            ps.setString(3, pistaId != null ? pistaId.toString() : null);
            if (ordem != null) {
                ps.setInt(4, ordem);
            } else {
                ps.setNull(4, java.sql.Types.INTEGER);
            }
            ps.setTimestamp(5, Timestamp.valueOf(LocalDateTime.now()));
            ps.setString(6, tipoPista);
            return ps;
        }, kh);

        return kh.getKey() != null ? kh.getKey().longValue() : null;
    }

    /**
     * já existia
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
