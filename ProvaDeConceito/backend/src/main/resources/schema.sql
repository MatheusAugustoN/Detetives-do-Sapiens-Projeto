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


CREATE TABLE IF NOT EXISTS Progresso (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    sessaoID BIGINT NOT NULL,
    misterioID BIGINT NOT NULL,
    pontuacaoObtida INT NOT NULL,
    tempoResolucaoMs BIGINT NOT NULL,
    resolvido BOOLEAN NOT NULL,
    CONSTRAINT fk_progresso_sessao FOREIGN KEY (sessaoID)
    REFERENCES sessoes(id_sessao) ON DELETE CASCADE,
    CONSTRAINT fk_progresso_misterio FOREIGN KEY (misterioID)
    REFERENCES misterios(id) ON DELETE CASCADE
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


CREATE TABLE IF NOT EXISTS PistaUso (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    progressoId BIGINT NOT NULL,
    misterioId BIGINT NOT NULL,
    pistaID VARCHAR(100) NOT NULL,
    ordem INT NOT NULL,
    dataHora DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    tipoPista VARCHAR(50) NOT NULL,
    CONSTRAINT fk_pistauso_progresso
    FOREIGN KEY (progressoId) REFERENCES Progresso(id)
    ON DELETE CASCADE,
    CONSTRAINT fk_pistauso_misterio
    FOREIGN KEY (misterioId) REFERENCES misterios(id)
    ON DELETE CASCADE
    );

START TRANSACTION;

-- 1) Quem derrubou a xícara? (resposta: gato)
INSERT IGNORE INTO misterios (titulo) VALUES ('Quem derrubou a xícara?');
SET @m1 := (SELECT id FROM misterios WHERE titulo = 'Quem derrubou a xícara?');

INSERT IGNORE INTO pistas (conteudo, tipo, misterio_id) VALUES
  ('GA_ _', 'TEXTO', @m1),
  ('http://localhost:8080/1/pistas/audio_gato.mp3', 'AUDIO', @m1),
  ('http://localhost:8080/1/pistas/silhueta_gato.jpg', 'IMAGEM', @m1),
  ('Novelo', 'TEXTO', @m1);

INSERT IGNORE INTO respostas (descricao, ordem, tipo, misterio_id, status) VALUES
  ('http://localhost:8080/1/respostas/gato.png', 1, 'IMAGEM', @m1, TRUE),
  ('http://localhost:8080/1/respostas/galinha.png', 2, 'IMAGEM', @m1, FALSE),
  ('http://localhost:8080/1/respostas/vaca.png', 3, 'IMAGEM', @m1, FALSE),
  ('http://localhost:8080/1/respostas/cachorro.png', 4, 'IMAGEM', @m1, FALSE);


-- 2) Quem bagunçou o jardim?
INSERT IGNORE INTO misterios (titulo) VALUES ('Quem bagunçou o jardim?');
SET @m2 := (SELECT id FROM misterios WHERE titulo = 'Quem bagunçou o jardim?');

INSERT IGNORE INTO pistas (conteudo, tipo, misterio_id) VALUES
  ('CA_ _ORRO', 'TEXTO', @m2),
  ('http://localhost:8080/2/pistas/audio_cachorro.mp3', 'AUDIO', @m2),
  ('http://localhost:8080/2/pistas/silhueta.png', 'IMAGEM', @m2),
  ('Jardim', 'TEXTO', @m2);

INSERT IGNORE INTO respostas (descricao, ordem, tipo, misterio_id, status) VALUES
  ('http://localhost:8080/1/respostas/cachorro.png', 1, 'IMAGEM', @m2, TRUE),
  ('http://localhost:8080/2/respostas/gato.png', 2, 'IMAGEM', @m2, FALSE),
  ('http://localhost:8080/2/respostas/vaca.png', 3, 'IMAGEM', @m2, FALSE),
  ('http://localhost:8080/2/respostas/galinha.png', 4, 'IMAGEM', @m2, FALSE);


-- 3) Quem comeu o mato?
INSERT IGNORE INTO misterios (titulo) VALUES ('Quem comeu o mato?');
SET @m3 := (SELECT id FROM misterios WHERE titulo = 'Quem comeu o mato?');

INSERT IGNORE INTO pistas (conteudo, tipo, misterio_id) VALUES
  ('VA _ A', 'TEXTO', @m3),
  ('http://localhost:8080/3/pistas/audio_vaca.mp3', 'AUDIO', @m3),
  ('http://localhost:8080/3/pistas/copo.png', 'IMAGEM', @m3),
  ('Mato', 'TEXTO', @m3);

INSERT IGNORE INTO respostas (descricao, ordem, tipo, misterio_id, status) VALUES
  ('http://localhost:8080/3/respostas/vaca.png', 1, 'IMAGEM', @m3, TRUE),
  ('http://localhost:8080/3/respostas/gato.png', 2, 'IMAGEM', @m3, FALSE),
  ('http://localhost:8080/3/respostas/galinha.png', 3, 'IMAGEM', @m3, FALSE),
  ('http://localhost:8080/3/respostas/cachorro.png', 4, 'IMAGEM', @m3, FALSE);


-- 4) Do que vamos viajar?
INSERT IGNORE INTO misterios (titulo) VALUES ('Do que vamos viajar?');
SET @m4 := (SELECT id FROM misterios WHERE titulo = 'Do que vamos viajar?');

INSERT IGNORE INTO pistas (conteudo, tipo, misterio_id) VALUES
  ('TR _ M', 'TEXTO', @m4),
  ('http://localhost:8080/4/pistas/audio_trem.mp3', 'AUDIO', @m4),
  ('http://localhost:8080/4/pistas/trilho.png', 'IMAGEM', @m4),
  ('Viagem', 'TEXTO', @m4);

INSERT IGNORE INTO respostas (descricao, ordem, tipo, misterio_id, status) VALUES
  ('http://localhost:8080/4/respostas/trem.png', 1, 'IMAGEM', @m4, TRUE),
  ('http://localhost:8080/4/respostas/avião.png', 2, 'IMAGEM', @m4, FALSE),
  ('http://localhost:8080/4/respostas/barco.png', 3, 'IMAGEM', @m4, FALSE),
  ('http://localhost:8080/4/respostas/carro.png', 4, 'IMAGEM', @m4, FALSE);


-- 5) Qual o animal?
INSERT IGNORE INTO misterios (titulo) VALUES ('Qual o animal?');
SET @m5 := (SELECT id FROM misterios WHERE titulo = 'Qual o animal?');

INSERT IGNORE INTO pistas (conteudo, tipo, misterio_id) VALUES
  ('AU AU', 'TEXTO', @m5),
  ('http://localhost:8080/5/pistas/cachorro.png', 'IMAGEM', @m5),
  ('http://localhost:8080/5/pistas/osso.png', 'IMAGEM', @m5),
  ('Animal doméstico', 'TEXTO', @m5);

INSERT IGNORE INTO respostas (descricao, ordem, tipo, misterio_id, status) VALUES
  ('http://localhost:8080/1/respostas/cachorro.png', 1, 'IMAGEM', @m5, TRUE),
  ('http://localhost:8080/1/respostas/gato.png', 2, 'IMAGEM', @m5, FALSE),
  ('http://localhost:8080/3/respostas/vaca.png', 3, 'IMAGEM', @m5, FALSE),
  ('http://localhost:8080/2/respostas/galinha.png', 4, 'IMAGEM', @m5, FALSE);

COMMIT;

