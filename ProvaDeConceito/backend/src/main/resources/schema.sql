CREATE TABLE IF NOT EXISTS alternativas_prova (
    id_alternativas INT AUTO_INCREMENT PRIMARY KEY,
    opcao1 VARCHAR(100) NOT NULL,
    opcao2 VARCHAR(100) NOT NULL,
    opcao3 VARCHAR(100) NOT NULL,
    opcao4 VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS pergunta_prova (
    id_perguntas INT AUTO_INCREMENT PRIMARY KEY,
    texto VARCHAR(200) NOT NULL UNIQUE,
    imagemUrl VARCHAR(200) NOT NULL,
    audioUrl VARCHAR(200) NOT NULL,
    alternativas INT NOT NULL,
    FOREIGN KEY (alternativas) REFERENCES alternativas_prova(id_alternativas)
);

CREATE TABLE IF NOT EXISTS professores (
     id BIGINT AUTO_INCREMENT PRIMARY KEY,
     email VARCHAR(255) NOT NULL UNIQUE,
     hash_senha VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS turmas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    ano INT NOT NULL,
    turno VARCHAR(50) NOT NULL,
    professor_id BIGINT NOT NULL,
    CONSTRAINT fk_turmas_professor
        FOREIGN KEY (professor_id) REFERENCES professores(id)
            ON DELETE CASCADE
            ON UPDATE CASCADE
);

CREATE TABLE IF NOT EXISTS sessao(
    id_sessao BIGINT AUTO_INCREMENT PRIMARY KEY,
    turma_id BIGINT NOT NULL,
    CONSTRAINT fk_sessao_turmas
        FOREIGN KEY (turma_id) REFERENCES turmas(id)
            ON DELETE CASCADE
            ON UPDATE CASCADE
    );
