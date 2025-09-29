package app.repository;

import app.model.Sessao;
import app.model.Turma;
import app.service.SessaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class SessaoRepository {

    private final JdbcTemplate jdbcTemplate;

    //Rowmapper para converter em um objeto Sessao
    private static final RowMapper<Sessao> SESSAO_RM = (rs, i) ->{
        Sessao sessao = new Sessao();
        sessao.setIdSessao(rs.getLong("sessaoId"));

        //Mapeia a chave estrangeira para um objeto Turma
        Turma turma = new Turma();
        turma.setId(rs.getLong("turmaId"));
        sessao.setTurma(turma);
        return sessao;
    };

    //Salvar sessao
    public Sessao criarSessao(Turma turma) {
        String sql = """
            INSERT INTO sessao (turma_id)
            VALUES (?)
        """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, turma.getId());
            return ps;
        }, keyHolder);

        Sessao sessao = new Sessao();
        Optional.ofNullable(keyHolder.getKey())
                .ifPresent(key -> sessao.setIdSessao(key.longValue()));

        sessao.setTurma(turma);
        return sessao;
    }

    //Buscar uma sessao pelo seu Id
    public Optional<Sessao> acharPeloId(Long id){
        String sql = """
                SELECT id, turma_id
                FROM sessao
                WHERE id = ?
        """;

        try{
            Sessao sessao = jdbcTemplate.queryForObject(sql, SESSAO_RM, id);
            return Optional.ofNullable(sessao);
        }  catch (EmptyResultDataAccessException e){
            //Se queryForObject nao encontrar resultados, lança essa exceçao
            return Optional.empty();
        }
    }
}
