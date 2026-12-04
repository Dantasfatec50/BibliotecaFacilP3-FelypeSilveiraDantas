CREATE DATABASE IF NOT EXISTS biblioteca_facil
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE biblioteca_facil;

CREATE TABLE IF NOT EXISTS livros (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    autor VARCHAR(120) NOT NULL,
    isbn VARCHAR(20) NULL UNIQUE,
    ano_publicacao INT NOT NULL,
    quantidade INT NOT NULL,
    disponiveis INT NOT NULL,
    CONSTRAINT chk_livros_quantidade CHECK (quantidade > 0),
    CONSTRAINT chk_livros_disponiveis CHECK (disponiveis >= 0 AND disponiveis <= quantidade)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    telefone VARCHAR(30) NULL
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS emprestimos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    livro_id INT NOT NULL,
    usuario_id INT NOT NULL,
    data_emprestimo DATE NOT NULL,
    data_devolucao DATE NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'ATIVO',
    CONSTRAINT fk_emprestimos_livros FOREIGN KEY (livro_id)
        REFERENCES livros(id) ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_emprestimos_usuarios FOREIGN KEY (usuario_id)
        REFERENCES usuarios(id) ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT chk_emprestimos_status CHECK (status IN ('ATIVO','DEVOLVIDO'))
) ENGINE=InnoDB;

CREATE INDEX idx_emprestimos_status ON emprestimos(status);
CREATE INDEX idx_emprestimos_usuario ON emprestimos(usuario_id);
