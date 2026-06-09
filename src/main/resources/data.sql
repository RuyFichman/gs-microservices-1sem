INSERT INTO tb_pescador (nome_pescador, pescador_email, tipo_modalidade, numero_anos_experiencia, data_cadastro) VALUES
('João Silva',     'joao.silva@email.com',     'ARTESANAL', 25, '2024-03-15'),
('Maria Santos',   'maria.santos@email.com',   'ESPORTIVO',  8, '2024-05-20'),
('Pedro Oliveira', 'pedro.oliveira@email.com', 'COMERCIAL', 15, '2024-01-10'),
('Ana Costa',      'ana.costa@email.com',      'ESPORTIVO',  3, '2025-02-01');

INSERT INTO tb_registro_pesca (descricao_especie, descricao_local, peso_kg, data_pesca, tipo_condicoes_mar, id_pescador) VALUES
('Tainha',  'Praia Grande - Ubatuba',     12.5, '2025-08-15', 'CALMO',     1),
('Robalo',  'Saco da Ribeira - Ubatuba',   4.2, '2025-09-02', 'MODERADO',  2),
('Anchova', 'Itaguá - Ubatuba',            8.7, '2025-09-20', 'CALMO',     3),
('Dourado', 'Ilha Anchieta - Ubatuba',    15.3, '2025-10-05', 'AGITADO',   2);