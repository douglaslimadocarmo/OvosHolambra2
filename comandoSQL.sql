CREATE TABLE cliente (
	id INTEGER PRIMARY KEY,
	nome VARCHAR(45) NOT NULL,
	razaoSocial VARCHAR(45) NOT NULL,
    cnpj_cpf INTEGER NOT NULL,
    endereco VARCHAR(45) NOT NULL,
	telefone INTEGER NOT NULL
);

CREATE TABLE produto (
	id INTEGER PRIMARY KEY,
	codigo INTEGER NOT NULL,
	nome VARCHAR(45) NOT NULL,
	preco DOUBLE NOT NULL
);

CREATE TABLE cliente_produto (
	cliente_id INTEGER NOT NULL,
	produto_id INTEGER NOT NULL,
    PRIMARY KEY(cliente_id, produto_id),
  
	CONSTRAINT fk_cliente_produto_cliente
    FOREIGN KEY (cliente_id)
    REFERENCES cliente (id),
    
	CONSTRAINT fk_cliente_produto_produto
    FOREIGN KEY (produto_id)
    REFERENCES produto (id)
);

CREATE TABLE venda (
	id INTEGER PRIMARY KEY,
    quantidade INTEGER NOT NULL,
    valor DOUBLE NOT NULL,
    data DATE NOT NULL
);

CREATE TABLE cliente_produto_venda (
	cliente_produto_cliente_id INTEGER NOT NULL,
    cliente_produto_produto_id INTEGER NOT NULL,
    venda_id INTEGER NOT NULL,
    PRIMARY KEY(cliente_produto_cliente_id, cliente_produto_produto_id, venda_id),
    
    CONSTRAINT fk_cliente_produto_venda_cliente_produto
    FOREIGN KEY (cliente_produto_cliente_id, cliente_produto_produto_id)
    REFERENCES cliente_produto (cliente_id, produto_id),
    
	CONSTRAINT fk_cliente_produto_venda_venda
    FOREIGN KEY (venda_id)
    REFERENCES venda (id)
);

CREATE TABLE dia_semana (
	id INTEGER PRIMARY KEY,
	nome VARCHAR(45) NOT NULL
);

CREATE TABLE usuario (
	id INTEGER PRIMARY KEY,
	login VARCHAR(45) NOT NULL,
	senha VARCHAR(45) NOT NULL,
	tipoAcesso VARCHAR(45) NOT NULL
);

CREATE TABLE rota (
	id INTEGER PRIMARY KEY,
	nome VARCHAR(45) NOT NULL,
	usuario_id INTEGER NOT NULL,
  
	CONSTRAINT fk_rota_usuario
    FOREIGN KEY (usuario_id)
    REFERENCES usuario (id)
);

CREATE TABLE dia_semana_rota (
	dia_semana_id INTEGER NOT NULL,
	rota_id INTEGER NOT NULL,
    PRIMARY KEY(dia_semana_id,rota_id),
  
	CONSTRAINT fk_dia_semana_rota_dia_semana
    FOREIGN KEY (dia_semana_id)
    REFERENCES dia_semana (id),
    
	CONSTRAINT fk_dia_semana_rota_rota
    FOREIGN KEY (rota_id)
    REFERENCES rota (id)
);

CREATE TABLE gasto (
	id INTEGER PRIMARY KEY,
	motivo VARCHAR(45) NOT NULL
);

CREATE TABLE gasto_usuario (
	gasto_id INTEGER NOT NULL,
	usuario_id INTEGER NOT NULL,
	valor VARCHAR(45) NOT NULL,
	data DATE NOT NULL,
    PRIMARY KEY(gasto_id,usuario_id),
  
	CONSTRAINT fk_gasto_usuario_gasto
    FOREIGN KEY (gasto_id)
    REFERENCES gasto (id),
    
    CONSTRAINT fk_gasto_usuario_usuario
    FOREIGN KEY (usuario_id)
    REFERENCES usuario (id)
);

CREATE TABLE rota_cliente (
	rota_id INTEGER NOT NULL,
	cliente_id INTEGER NOT NULL,
    PRIMARY KEY(rota_id,cliente_id),
  
	CONSTRAINT fk_rota_cliente_cliente
    FOREIGN KEY (cliente_id)
    REFERENCES cliente (id),
    
	CONSTRAINT fk_rota_cliente_rota
    FOREIGN KEY (rota_id)
    REFERENCES rota (id)
);

CREATE TABLE usuario_produto (
	usuario_id INTEGER NOT NULL,
	produto_id INTEGER NOT NULL,
	quantidade INTEGER NOT NULL,
	data DATE NOT NULL,
    PRIMARY KEY(usuario_id,produto_id),
  
	CONSTRAINT fk_usuario_produto_produto
    FOREIGN KEY (produto_id)
    REFERENCES produto (id),
    
	CONSTRAINT fk_usuario_produto_usuario
    FOREIGN KEY (usuario_id)
    REFERENCES usuario (id)
);