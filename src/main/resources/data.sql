INSERT INTO funcionarios_autenticados (nome, nif, ativo)
SELECT 'Ana Souza', '1001', true
WHERE NOT EXISTS (
    SELECT 1
    FROM funcionarios_autenticados
    WHERE nif = '1001'
);

INSERT INTO funcionarios_autenticados (nome, nif, ativo)
SELECT 'Bruno Lima', '1002', true
WHERE NOT EXISTS (
    SELECT 1
    FROM funcionarios_autenticados
    WHERE nif = '1002'
);

INSERT INTO funcionarios_autenticados (nome, nif, ativo)
SELECT 'Carla Santos', '1003', true
WHERE NOT EXISTS (
    SELECT 1
    FROM funcionarios_autenticados
    WHERE nif = '1003'
);

INSERT INTO funcionarios (nome, nif, senha, ativo)
SELECT 'Bruno Lima', '1002', 'senai123', true
WHERE NOT EXISTS (
    SELECT 1
    FROM funcionarios
    WHERE nif = '1002'
);
