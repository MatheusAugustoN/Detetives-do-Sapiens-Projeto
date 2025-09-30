package app.repository;

import app.model.Misterio;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor

public class MisterioRepository {
    private final JdbcTemplate jdbcTemplate;

    private static final RowMapper<Misterio> MISTERIO_RM = (rs, i) ->{
        Misterio misterio = new Misterio();
        misterio.setId(rs.getLong("id"));
        misterio.setCategoria(rs.getString("categoria"));
        misterio.setSolucao(rs.getString("solucao"));
        misterio.setStatus(rs.getBoolean("status"));

        return misterio;
    };

    public List<Misterio> todosMisterios(){
        String sql  = """
    SELECT id, categoria, solucao, status 
    FROM misterios
    """;
        return jdbcTemplate.query(sql, MISTERIO_RM);
    }
    public List<Misterio> sorteiaMisterio(int limite) {
        String sql = """
        SELECT id, categoria, solucao, status 
        FROM misterios 
        ORDER BY RANDOM() LIMIT ?
        """;
        return jdbcTemplate.query(sql, MISTERIO_RM, limite);
    }

    public Optional<Misterio> buscaMisterio(Long id) {
        String sql = """
                     SELECT id, categoria, solucao, status  +
                     FROM misterios  +
                     WHERE id = ?
                     """;
        try {
            Misterio misterio = jdbcTemplate.queryForObject(sql, MISTERIO_RM, id);
            return Optional.ofNullable(misterio);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    public List<Misterio> buscaCategoriaMisterio(String categoria) {
        String sql = """
        SELECT id, categoria, solucao, status 
        FROM misterios 
        WHERE categoria = ?
        """;
        return jdbcTemplate.query(sql, MISTERIO_RM, categoria);
    }

    public Optional<Misterio> proximoMisterio(Long id) {
        String sql = """
        SELECT id, categoria, solucao, status 
        FROM misterios 
        WHERE id > ? 
        ORDER BY id ASC LIMIT 1
        """;
        try {
            Misterio misterio = jdbcTemplate.queryForObject(sql, MISTERIO_RM, id);
            return Optional.ofNullable(misterio);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    /**
     * funcao para contar o numero total de misterios cadastrados no banco de dados
     * essencial para a validação no SessaoService, para comecar o jogo.
     * return - numero total de misterios como um long
      */

    public long count(){
        String sql = "SELECT COUNT(*) FROM misterios";
        // O queryForObject é usado para consultas que retornam um unico valor
        // O long.class indica que esperamos que o resultado seja um numero
        Long total =  jdbcTemplate.queryForObject(sql, Long.class);
        // retorna o total ou 0, se o resultado for nulo.
        return (total != null) ? total : 0;}
    };



