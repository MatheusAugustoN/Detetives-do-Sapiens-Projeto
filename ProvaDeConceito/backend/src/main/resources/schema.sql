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