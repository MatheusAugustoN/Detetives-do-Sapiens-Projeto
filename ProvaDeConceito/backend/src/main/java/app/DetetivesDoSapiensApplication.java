package app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class DetetivesDoSapiensApplication extends SpringBootServletInitializer {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
        return builder.sources(DetetivesDoSapiensApplication.class);
    }

    public static void main(String[] args) {
        SpringApplication.run(DetetivesDoSapiensApplication.class, args);
    }

    @Bean 
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                    .allowedOrigins("http://tomcat.nupessc.caf.ufv.br")
                    .allowedMethods("GET", "POST", "DELETE", "PUT");
            }
        };
    }
}
