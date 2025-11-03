CREATE TABLE IF NOT EXISTS alternativas_prova (
    id_alternativas BIGINT AUTO_INCREMENT PRIMARY KEY,
    opcao1 VARCHAR(100) NOT NULL,
    opcao2 VARCHAR(100) NOT NULL,
    opcao3 VARCHAR(100) NOT NULL,
    opcao4 VARCHAR(100) NOT NULL
    );

CREATE TABLE IF NOT EXISTS pergunta_prova (
    id_perguntas BIGINT AUTO_INCREMENT PRIMARY KEY,
    texto VARCHAR(200) NOT NULL UNIQUE,
    imagemUrl VARCHAR(200) NOT NULL,
    audioUrl VARCHAR(200) NOT NULL,
    alternativas_id BIGINT NOT NULL,
    FOREIGN KEY (alternativas_id) REFERENCES alternativas_prova(id_alternativas)
    );

CREATE TABLE IF NOT EXISTS professores (
   id BIGINT AUTO_INCREMENT PRIMARY KEY,
   nome VARCHAR(255) NOT NULL,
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

CREATE TABLE IF NOT EXISTS misterios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL
    );

CREATE TABLE IF NOT EXISTS pistas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    conteudo TEXT NOT NULL,
    tipo VARCHAR(50) NOT NULL,
    misterio_id BIGINT NOT NULL,
    CONSTRAINT fk_pista_misterio
    FOREIGN KEY (misterio_id) REFERENCES misterios(id)
    ON DELETE CASCADE
    );

CREATE TABLE IF NOT EXISTS respostas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    descricao TEXT NOT NULL,
    ordem INT NOT NULL,
    tipo VARCHAR(50) NOT NULL,
    misterio_id BIGINT NOT NULL,
    status BOOLEAN NOT NULL,
    CONSTRAINT fk_resposta_misterio
    FOREIGN KEY (misterio_id) REFERENCES misterios(id)
    ON DELETE CASCADE
    );

CREATE TABLE IF NOT EXISTS sessoes (
    id_sessao BIGINT AUTO_INCREMENT PRIMARY KEY,
    turma_id BIGINT NOT NULL,
    status_sessao VARCHAR(50) NOT NULL DEFAULT 'ATIVA',
    CONSTRAINT fk_sessao_turma
    FOREIGN KEY (turma_id) REFERENCES turmas(id)
    ON DELETE CASCADE
    );

CREATE TABLE IF NOT EXISTS sessao_misterios (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  sessao_id BIGINT NOT NULL,
  misterio_id BIGINT NOT NULL,
  FOREIGN KEY (sessao_id) REFERENCES sessoes(id_sessao) ON DELETE CASCADE,
  FOREIGN KEY (misterio_id) REFERENCES misterios(id) ON DELETE CASCADE
);


CREATE TABLE IF NOT EXISTS progresso (
     id BIGINT AUTO_INCREMENT PRIMARY KEY,
     sessao_misterio_id BIGINT UNIQUE NOT NULL,
     pontuacaoObtida INT DEFAULT 0,
     tempoResolucaoMs BIGINT DEFAULT 0,
     resolvido BOOLEAN DEFAULT FALSE,
     FOREIGN KEY (sessao_misterio_id) REFERENCES sessao_misterios(id) ON DELETE CASCADE
);



CREATE TABLE IF NOT EXISTS Tentativa (
     id BIGINT AUTO_INCREMENT PRIMARY KEY,
     progressoId BIGINT NOT NULL,
     misterioId BIGINT NOT NULL,
     alternativaEscolhida VARCHAR(255) NOT NULL,
    correta BOOLEAN NOT NULL,
    tempoRespostaMs BIGINT,
    dataHora DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_tentativa_progresso
    FOREIGN KEY (progressoId) REFERENCES Progresso(id)
    ON DELETE CASCADE,
    CONSTRAINT fk_tentativa_misterio
    FOREIGN KEY (misterioId) REFERENCES misterios(id)
    ON DELETE CASCADE
    );


CREATE TABLE IF NOT EXISTS pistauso (
                                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                        progresso_id BIGINT NOT NULL,
                                        sessao_misterio_id BIGINT NOT NULL,
                                        pista_id BIGINT NOT NULL,
                                        ordem INT,
                                        data_hora DATETIME DEFAULT CURRENT_TIMESTAMP,
                                        tipo_pista VARCHAR(50),
    FOREIGN KEY (progresso_id) REFERENCES progresso(id) ON DELETE CASCADE,
    FOREIGN KEY (sessao_misterio_id) REFERENCES sessao_misterios(id) ON DELETE CASCADE
    );


START TRANSACTION;

-- 1) Quem derrubou a xícara? (resposta: gato)
INSERT INTO misterios (titulo) VALUES ('Quem derrubou a xícara?');
SET @m1 := LAST_INSERT_ID();

INSERT INTO pistas (conteudo, tipo, misterio_id) VALUES
                                                     ('GA_ _', 'TEXTO', @m1),
                                                     ('http://localhost:8080/1/pistas/audio_gato.mp3', 'AUDIO', @m1),
                                                     ('http://localhost:8080/1/pistas/silhueta_gato.jpg', 'IMAGEM', @m1),
                                                     ('Novelo', 'TEXTO', @m1);

INSERT INTO respostas (descricao, ordem, tipo, misterio_id, status) VALUES
                                                                        ('http://localhost:8080/1/respostas/gato.png', 1, 'IMAGEM', @m1, TRUE),
                                                                        ('http://localhost:8080/1/respostas/galinha.png', 2, 'IMAGEM', @m1, FALSE),
                                                                        ('http://localhost:8080/1/respostas/vaca.png', 3, 'IMAGEM', @m1, FALSE),
                                                                        ('http://localhost:8080/1/respostas/cachorro.png', 4, 'IMAGEM', @m1, FALSE);

-- 2) Quem bagunçou o jardim? (resposta: cachorro)
INSERT INTO misterios (titulo) VALUES ('Quem bagunçou o jardim?');
SET @m2 := LAST_INSERT_ID();

INSERT INTO pistas (conteudo, tipo, misterio_id) VALUES
                                                     ('CA_ _ORRO', 'TEXTO', @m2),
                                                     ('http://localhost:8080/2/pistas/audio_cachorro.mp3', 'AUDIO', @m2),
                                                     ('http://localhost:8080/2/pistas/silhueta.png', 'IMAGEM', @m2),
                                                     ('Jardim', 'TEXTO', @m2);

INSERT INTO respostas (descricao, ordem, tipo, misterio_id, status) VALUES
                                                                        ('http://localhost:8080/1/respostas/cachorro.png', 1, 'IMAGEM', @m2, TRUE),
                                                                        ('http://localhost:8080/2/respostas/gato.png', 2, 'IMAGEM', @m2, FALSE),
                                                                        ('http://localhost:8080/2/respostas/vaca.png', 3, 'IMAGEM', @m2, FALSE),
                                                                        ('http://localhost:8080/2/respostas/galinha.png', 4, 'IMAGEM', @m2, FALSE);

-- 3) Quem comeu o mato? (resposta: vaca)
INSERT INTO misterios (titulo) VALUES ('Quem comeu o mato?');
SET @m3 := LAST_INSERT_ID();

INSERT INTO pistas (conteudo, tipo, misterio_id) VALUES
                                                     ('VA _ A', 'TEXTO', @m3),
                                                     ('http://localhost:8080/3/pistas/audio_vaca.mp3', 'AUDIO', @m3),
                                                     ('http://localhost:8080/3/pistas/copo.png', 'IMAGEM', @m3),
                                                     ('Mato', 'TEXTO', @m3);

INSERT INTO respostas (descricao, ordem, tipo, misterio_id, status) VALUES
                                                                        ('http://localhost:8080/3/respostas/vaca.png', 1, 'IMAGEM', @m3, TRUE),
                                                                        ('http://localhost:8080/3/respostas/gato.png', 2, 'IMAGEM', @m3, FALSE),
                                                                        ('http://localhost:8080/3/respostas/galinha.png', 3, 'IMAGEM', @m3, FALSE),
                                                                        ('http://localhost:8080/3/respostas/cachorro.png', 4, 'IMAGEM', @m3, FALSE);

-- 4) Do que vamos viajar? (resposta: trem)
INSERT INTO misterios (titulo) VALUES ('Do que vamos viajar?');
SET @m4 := LAST_INSERT_ID();

INSERT INTO pistas (conteudo, tipo, misterio_id) VALUES
                                                     ('TR _ M', 'TEXTO', @m4),
                                                     ('http://localhost:8080/4/pistas/audio_trem.mp3', 'AUDIO', @m4),
                                                     ('http://localhost:8080/4/pistas/trilho.png', 'IMAGEM', @m4),
                                                     ('Viagem', 'TEXTO', @m4);

INSERT INTO respostas (descricao, ordem, tipo, misterio_id, status) VALUES
                                                                        ('http://localhost:8080/4/respostas/trem.png', 1, 'IMAGEM', @m4, TRUE),
                                                                        ('http://localhost:8080/4/respostas/avião.png', 2, 'IMAGEM', @m4, FALSE),
                                                                        ('http://localhost:8080/4/respostas/barco.png', 3, 'IMAGEM', @m4, FALSE),
                                                                        ('http://localhost:8080/4/respostas/carro.png', 4, 'IMAGEM', @m4, FALSE);

-- 5) Qual o animal? (resposta: cachorro)
INSERT INTO misterios (titulo) VALUES ('Qual o animal?');
SET @m5 := LAST_INSERT_ID();

INSERT INTO pistas (conteudo, tipo, misterio_id) VALUES
                                                     ('AU AU', 'TEXTO', @m5),
                                                     ('http://localhost:8080/5/pistas/cachorro.png', 'IMAGEM', @m5),
                                                     ('http://localhost:8080/5/pistas/osso.png', 'IMAGEM', @m5),
                                                     ('Animal doméstico', 'TEXTO', @m5);

INSERT INTO respostas (descricao, ordem, tipo, misterio_id, status) VALUES
                                                                        ('http://localhost:8080/1/respostas/cachorro.png', 1, 'IMAGEM', @m5, TRUE),
                                                                        ('http://localhost:8080/1/respostas/gato.png', 2, 'IMAGEM', @m5, FALSE),
                                                                        ('http://localhost:8080/3/respostas/vaca.png', 3, 'IMAGEM', @m5, FALSE),
                                                                        ('http://localhost:8080/2/respostas/galinha.png', 4, 'IMAGEM', @m5, FALSE);

COMMIT;

