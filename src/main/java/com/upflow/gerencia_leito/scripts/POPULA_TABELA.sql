
INSERT INTO paciente (id, nome, cpf) VALUES
    (1, 'Ana Souza', '52998224725'), -- com leito
    (2, 'Vinicius Vicente', '11144477735'), -- com leito
    (3, 'Carla Dias', '39053344705'), -- sem leito
    (4, 'Diego Alves', '12345678909'); -- sem leito

INSERT INTO leito (id, codigo, paciente_id) VALUES
    (1, '101-A', 1), -- OCUPADO
    (2, '101-B', 2),  -- OCUPADO
    (3, '102-A', NULL), -- LIVRE
    (4, '102-B', NULL), -- LIVRE
    (5, '103-A', NULL); -- LIVRE

-- sincroniza as sequences
SELECT setval('paciente_id_seq', (SELECT MAX(id) FROM paciente));
SELECT setval('leito_id_seq', (SELECT MAX(id) FROM leito));