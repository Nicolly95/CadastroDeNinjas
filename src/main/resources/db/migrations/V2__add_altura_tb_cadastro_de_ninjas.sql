-- V2: Migrations para adicionar a coluna de ALTURA na tabela de Ninjas

ALTER TABLE tb_cadastro_de_ninjas
ADD COLUMN altura DOUBLE;