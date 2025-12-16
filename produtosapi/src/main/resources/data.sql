CREATE TABLE produto (
    id VARCHAR(255) not null primary key,
    nome VARCHAR(50) not null,
    descricao VARCHAR(300),
    preco numeric(18,2)
);