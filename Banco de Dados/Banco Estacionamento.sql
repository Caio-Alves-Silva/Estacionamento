-- Cria o Banco de Dados
CREATE DATABASE IF NOT EXISTS estacionamento_db;
USE estacionamento_db;

-- 1. Tabela CLIENTE
CREATE TABLE cliente (
    CPF VARCHAR(11) NOT NULL PRIMARY KEY,
    nome VARCHAR(60) NOT NULL,
    endereco VARCHAR(200) NOT NULL
);

-- 2. Tabela VEICULO
CREATE TABLE veiculo (
	fk_cliente VARCHAR(11) NOT NULL,
    placa VARCHAR(7) NOT NULL PRIMARY KEY,
    modelo VARCHAR(30) NOT NULL,
    cor VARCHAR(20) NOT NULL,
    tamanho VARCHAR(20) NOT NULL,
    FOREIGN KEY (fk_cliente) REFERENCES cliente(CPF)
);

-- 3. Tabela PATIO
CREATE TABLE patio (
    idPatio INT NOT NULL PRIMARY KEY AUTO_INCREMENT,
    numeroVagas INT NOT NULL
);

-- 4. Tabela VAGA 
CREATE TABLE vaga (
    idVaga INT NOT NULL PRIMARY KEY AUTO_INCREMENT,
    fk_patio_id INT,
    statusVaga VARCHAR(20) NOT NULL, -- Ex: 'LIVRE', 'OCUPADA', 'MANUTENCAO'
    FOREIGN KEY (fk_patio_id) REFERENCES patio(idPatio)
);

-- 5. Tabela RESERVA
CREATE TABLE reserva (
    idReserva INT NOT NULL PRIMARY KEY AUTO_INCREMENT,
    fk_cliente_cpf VARCHAR(11) NOT NULL,
    fk_veiculo_placa VARCHAR(7) NOT NULL,
    fk_vaga_id INT NOT NULL,
    horarioEntrada DATETIME NOT NULL,
    horarioSaida DATETIME NOT NULL,
    statusReserva VARCHAR(20) NOT NULL,
    FOREIGN KEY (fk_cliente_cpf) REFERENCES cliente(CPF),
    FOREIGN KEY (fk_veiculo_placa) REFERENCES veiculo(placa),
    FOREIGN KEY (fk_vaga_id) REFERENCES vaga(idVaga)
);

-- 6. Tabela MULTASAPLICADAS 
CREATE TABLE multasAplicadas (
    idMulta INT NOT NULL PRIMARY KEY AUTO_INCREMENT,
	fk_cliente_cpf VARCHAR(11) NOT NULL,
    fk_veiculo_placa VARCHAR(7) NOT NULL,
    valorMulta DECIMAL(10, 2) NOT NULL,
    dataAplicacao DATETIME NOT NULL,
    motivo VARCHAR(100),
    FOREIGN KEY (fk_cliente_cpf) REFERENCES cliente(CPF),
    FOREIGN KEY (fk_veiculo_placa) REFERENCES veiculo(placa)
);

-- 7. Tabela REGISTROESTADIA
CREATE TABLE registroEstadia (
    idEstadia INT NOT NULL PRIMARY KEY AUTO_INCREMENT,
    fk_cliente_cpf VARCHAR(11) NOT NULL,
    fk_veiculo_placa VARCHAR(7) NOT NULL,
    dataHoraEntrada DATETIME NOT NULL,
    dataHoraSaida DATETIME, 
    valorTotal DECIMAL(10, 2), 
    horasPagas INT,
    horasEfetivas INT,
    fk_multa_id INT,
    FOREIGN KEY (fk_cliente_cpf) REFERENCES cliente(CPF),
    FOREIGN KEY (fk_veiculo_placa) REFERENCES veiculo(placa),
    FOREIGN KEY (fk_multa_id) REFERENCES multasAplicadas(idMulta)
);


-- 8. Tabela PROBLEMA (Reclamação)
CREATE TABLE problema (
    idProblema INT NOT NULL PRIMARY KEY AUTO_INCREMENT,
    fk_estadia_id INT, 
    descrProblema VARCHAR(300),
    dataHoraProblema DATETIME NOT NULL,
    statusProblema VARCHAR(20) NOT NULL, 
    FOREIGN KEY (fk_estadia_id) REFERENCES registroEstadia(idEstadia)
);

-- INICIO DAS MINHAS PROCEDURES -- 

DELIMITER //
CREATE PROCEDURE consultarEstadias(IN dataInicio DATETIME, IN dataFim DATETIME)
BEGIN
SELECT E.*, C.*, V.*, M.*
FROM registroEstadia E 
INNER JOIN cliente C ON E.fk_cliente_cpf = C.CPF
INNER JOIN veiculo V ON E.fk_veiculo_placa = V.placa 
LEFT JOIN multasAplicadas M ON E.fk_multa_id = M.idMulta
WHERE DATE(E.dataHoraEntrada) BETWEEN dataInicio AND dataFim
ORDER BY E.dataHoraEntrada DESC;

END //
DELIMITER ; 

DELIMITER //
CREATE PROCEDURE inserirEstadias(IN v1 VARCHAR(11), IN v2 VARCHAR(7), IN v3 DATETIME, IN v4 DATETIME, IN v5 DECIMAL(10, 2), IN v6 INT, in V7 INT)
BEGIN
INSERT INTO registroEstadia (fk_cliente_cpf, fk_veiculo_placa, dataHoraEntrada, dataHoraSaida, valorTotal, horasPagas, horasEfetivas, fk_multa_id)
VALUES (v1, v2, v3, v4, v5, v6, v7, null);
END //
DELIMITER ;

DELIMITER //
CREATE PROCEDURE inserirMultas(in v1 INT, IN v2 VARCHAR(11), IN v3 VARCHAR(7), 
IN v4 DECIMAL(10,2), IN v5 DATETIME, IN v6 VARCHAR(100))
BEGIN
DECLARE idMulta INT;

INSERT INTO multasAplicadas(fk_cliente_cpf, 
fk_veiculo_placa, valorMulta, dataAplicacao , motivo)
VALUES (v2, v3, v4, v5, v6);

SET idMulta = last_insert_id();

UPDATE registroEstadia SET fk_multa_id = idMulta WHERE idEstadia = v1;

END //
DELIMITER ;

DELIMITER //
CREATE PROCEDURE consultarEstadiasCliente(IN cli VARCHAR(11))
BEGIN
SELECT E.*, C.*, V.*, M.*
FROM registroEstadia E 
LEFT JOIN cliente C ON E.fk_cliente_cpf = C.CPF
LEFT JOIN veiculo V ON E.fk_veiculo_placa = V.placa 
LEFT JOIN multasAplicadas M ON E.fk_multa_id = M.idMulta
WHERE E.fk_cliente_cpf = cli;
END //
DELIMITER ; 

DELIMITER //
CREATE PROCEDURE inserirProblema(IN v1 VARCHAR(11), IN v2 VARCHAR(100), IN v3 DATETIME, IN v4 VARCHAR(20))
BEGIN
INSERT problema (fk_estadia_id, descrProblema,
dataHoraProblema, statusProblema) VALUES (v1, v2, v3, v4);
END //
DELIMITER ; 

DELIMITER //
CREATE PROCEDURE verificarDisponibilidadeVagas(IN v1 DATETIME, IN v2 DATETIME)
BEGIN
DECLARE vagas_livres INT;

SELECT COUNT(*) INTO vagas_livres FROM vaga
WHERE idVaga NOT IN ( SELECT fk_vaga_id FROM reserva WHERE statusReserva = 'ATIVA'
AND (horarioEntrada < v1 AND horarioSaida > v2) AND fk_vaga_id IS NOT NULL);

SELECT IF(vagas_livres > 0, 1, 0) AS 'Disponivel';
END //
DELIMITER ;

DELIMITER //
CREATE PROCEDURE inserirReserva(
    IN v1 VARCHAR(11),
    IN v2 VARCHAR(7),
    IN v3 DATETIME,
    IN v4 DATETIME
)
BEGIN
DECLARE idVagaEscolhida INT;
SELECT idVaga INTO idVagaEscolhida FROM vaga WHERE statusVaga = "livre" LIMIT 1;
UPDATE vaga SET statusVaga = 'OCUPADA' WHERE idVaga = idVagaEscolhida;
INSERT INTO reserva (fk_cliente_cpf, fk_veiculo_placa,
horarioEntrada, horarioSaida, statusReserva, fk_vaga_id)
VALUES (v1, v2, v3, v4, 'ATIVA', idVagaEscolhida);

END //
DELIMITER ;


/*





*/

-- INSERTS PARA TESTE --

INSERT INTO patio (numeroVagas) VALUES (60);

-- Cliente para testes
INSERT INTO cliente (CPF, nome, endereco) 
VALUES ('12598736234', 'Fabio Henrique', 'Vila Rio, 285 - GRU');
INSERT INTO veiculo (placa, modelo, cor, tamanho, fk_cliente)
VALUES ('CMU3492', 'Renault Sandero 2004', 'Vermelho', 'Medio', '12598736234');



INSERT INTO cliente VALUES
('11111111111', 'Ana Silva', 'Rua A, 100'),
('22222222222', 'Bruno Souza', 'Av. Central, 234'),
('33333333333', 'Carla Mendes', 'Rua das Flores, 55'),
('44444444444', 'Diego Rocha', 'Rua B, 78'),
('55555555555', 'Eduardo Lima', 'Av. Brasil, 900'),
('66666666666', 'Fernanda Alves', 'Rua C, 12'),
('77777777777', 'Gabriel Costa', 'Rua D, 44'),
('88888888888', 'Helena Borges', 'Av. Norte, 300'),
('99999999999', 'Igor Ferreira', 'Rua E, 19'),
('10101010101', 'Julia Ramos', 'Rua F, 200');

INSERT INTO veiculo VALUES
('11111111111', 'AAA1234', 'Fiat Uno', 'Medio', 'Branco'),
('22222222222', 'BBB2345', 'Gol', 'Medio','Preto'),
('33333333333', 'CCC3456', 'Onix', 'Medio','Prata'),
('44444444444', 'DDD4567', 'HB20', 'Medio','Azul'),
('55555555555', 'EEE5678', 'Corolla', 'Medio','Cinza'),
('66666666666', 'FFF6789', 'Civic', 'Medio','Branco'),
('77777777777', 'GGG7890', 'Palio', 'Medio','Vermelho'),
('88888888888', 'HHH8901', 'Ka', 'Medio','Preto'),
('99999999999', 'III9012', 'Argo', 'Medio','Prata'),
('10101010101', 'JJJ0123', 'Cruze', 'Medio','Azul');


INSERT INTO registroEstadia
(fk_cliente_cpf, fk_veiculo_placa, dataHoraEntrada, dataHoraSaida,
 valorTotal, horasPagas, horasEfetivas, fk_multa_id)
VALUES
('11111111111', 'AAA1234', '2025-12-10 08:05:00', '2025-12-10 11:05:00', 30.00, 3, 3, NULL),
('22222222222', 'BBB2345', '2025-12-11 09:40:00', '2025-12-11 12:00:00', 25.00, 2, 2, NULL),
('33333333333', 'CCC3456', '2025-12-11 10:10:00', NULL, NULL, NULL, NULL, NULL),
('44444444444', 'DDD4567', '2025-12-12 14:05:00', '2025-12-12 17:30:00', 35.00, 3, 3, NULL),
('55555555555', 'EEE5678', '2025-12-12 16:10:00', '2025-12-12 20:10:00', 40.00, 4, 4, NULL),
('66666666666', 'FFF6789', '2025-12-13 11:10:00', '2025-12-13 13:10:00', 20.00, 2, 2, NULL),
('77777777777', 'GGG7890', '2025-12-13 13:10:00', '2025-12-13 18:00:00', 45.00, 5, 5, NULL),
('88888888888', 'HHH8901', '2025-12-14 09:10:00', NULL, NULL, NULL, NULL, NULL),
('99999999999', 'III9012', '2025-12-14 15:10:00', '2025-12-14 18:40:00', 28.00, 3, 3, NULL),
('10101010101', 'JJJ0123', '2025-12-15 08:40:00', '2025-12-15 12:00:00', 32.00, 3, 3, NULL);

INSERT INTO vaga (fk_patio_id, statusVaga) VALUES 
(1, 'LIVRE'),
(1, 'LIVRE'),
(1, 'LIVRE'),
(1, 'LIVRE'),
(1, 'LIVRE'),
(1, 'LIVRE'),
(1, 'LIVRE'),
(1, 'LIVRE'),
(1, 'LIVRE'),
(1, 'LIVRE'),
(1, 'LIVRE'),
(1, 'LIVRE'),
(1, 'LIVRE'),
(1, 'LIVRE'),
(1, 'LIVRE'),
(1, 'LIVRE'),
(1, 'LIVRE'),
(1, 'LIVRE'),
(1, 'LIVRE'),
(1, 'LIVRE');

INSERT INTO registroestadia(fk_cliente_cpf, fk_veiculo_placa, dataHoraEntrada, dataHoraSaida,
 valorTotal, horasPagas, horasEfetivas, fk_multa_id) 
 values 
 ('12598736234', 'CMU3492', '2025-12-15 08:40:00', '2025-12-15 12:00:00', 32.00, 3, 3, NULL);
 
 INSERT INTO registroestadia(fk_cliente_cpf, fk_veiculo_placa, dataHoraEntrada, dataHoraSaida,
 valorTotal, horasPagas, horasEfetivas, fk_multa_id) 
 values 
 ('12598736234', 'CMU3492', '2025-12-16 08:40:00', '2025-12-16 12:00:00', 32.00, 3, 4, NULL);
 
 

-- SELECT * FROM reserva;
-- SELECT * FROM multasAplicadas;
 SELECT * FROM registroestadia;
-- SELECT * FROM problema;
-- SELECT * FROM patio;
-- SELECT * FROM vaga;


-- drop database estacionamento_db;