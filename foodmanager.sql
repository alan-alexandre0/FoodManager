
CREATE DATABASE IF NOT EXISTS foodmanager;

USE foodmanager;

CREATE TABLE IF NOT EXISTS produtos (
                                        id INT AUTO_INCREMENT PRIMARY KEY,
                                        nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(255),
    preco DECIMAL(10,2) NOT NULL
    );

CREATE TABLE IF NOT EXISTS pedidos (
                                       id INT AUTO_INCREMENT PRIMARY KEY,
                                       nome_cliente VARCHAR(100) NOT NULL,
    produto_id INT NOT NULL,
    quantidade INT NOT NULL,
    status VARCHAR(50) NOT NULL,
    cep VARCHAR(10),
    logradouro VARCHAR(150),
    bairro VARCHAR(100),
    cidade VARCHAR(100),
    uf VARCHAR(2),
    FOREIGN KEY (produto_id) REFERENCES produtos(id)
    );
