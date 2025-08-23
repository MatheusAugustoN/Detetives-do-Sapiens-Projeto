package app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootApplication
public class DetetivesDoSapiens {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public static void main(String[] args) {
        SpringApplication.run(DetetivesDoSapiens.class, args);
    }

    // @Override
    // public void run(String... args) throws Exception {
    //     // Criar tabela simples
    //     String sql = "CREATE TABLE IF NOT EXISTS usuario (" +
    //                  "id INT AUTO_INCREMENT PRIMARY KEY, " +
    //                  "nome VARCHAR(50) NOT NULL, " +
    //                  "email VARCHAR(50) NOT NULL UNIQUE)";
        
    //     jdbcTemplate.execute(sql);
    //     System.out.println("✅ Tabela 'usuario' criada com sucesso!");
    // }
}
