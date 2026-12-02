CREATE TABLE vendas (
    id BIGSERIAL PRIMARY KEY,
    numero_pedido VARCHAR(50) NOT NULL UNIQUE,
    data_venda DATE NOT NULL,
    cliente VARCHAR(120) NOT NULL,
    vendedor VARCHAR(100) NOT NULL,
    categoria VARCHAR(80) NOT NULL,
    valor NUMERIC(12,2) NOT NULL CHECK (valor > 0),
    status VARCHAR(20) NOT NULL
);
CREATE INDEX idx_vendas_periodo ON vendas(data_venda, status, categoria);
