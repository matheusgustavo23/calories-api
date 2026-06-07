CREATE TABLE usuarios (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          nome VARCHAR(100) NOT NULL,
                          email VARCHAR(100) NOT NULL UNIQUE,
                          peso DOUBLE NOT NULL,
                          altura DOUBLE NOT NULL,
                          idade INT NOT NULL,
                          sexo VARCHAR(1) NOT NULL,
                          nivel_atividade VARCHAR(20) NOT NULL,
                          meta_calorica DOUBLE
);

CREATE TABLE alimentos (
                           id BIGINT AUTO_INCREMENT PRIMARY KEY,
                           nome VARCHAR(100) NOT NULL,
                           calorias_por100g DOUBLE NOT NULL,
                           proteinas DOUBLE,
                           carboidratos DOUBLE,
                           gorduras DOUBLE,
                           fibras DOUBLE
);

CREATE TABLE registros_refeicao (
                                    id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                    usuario_id BIGINT NOT NULL,
                                    alimento_id BIGINT NOT NULL,
                                    quantidade_gramas DOUBLE NOT NULL,
                                    data DATE NOT NULL,
                                    tipo_refeicao VARCHAR(20) NOT NULL,
                                    calorias_consumidas DOUBLE,
                                    CONSTRAINT fk_usuario FOREIGN KEY (usuario_id) REFERENCES usuarios(id),
                                    CONSTRAINT fk_alimento FOREIGN KEY (alimento_id) REFERENCES alimentos(id)
);