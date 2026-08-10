CREATE TABLE shipment (
    id UUID PRIMARY KEY,
    created_at TIMESTAMP NOT NULL
);

CREATE TABLE income (
    id UUID PRIMARY KEY,
    shipment_id UUID NOT NULL,
    amount DECIMAL(19,2) NOT NULL,
    description VARCHAR(255),
    created_at TIMESTAMP NOT NULL,

    CONSTRAINT fk_income_shipment
        FOREIGN KEY (shipment_id)
            REFERENCES shipment(id)
);

CREATE INDEX idx_income_shipment
    ON income(shipment_id);

CREATE TABLE cost (
    id UUID PRIMARY KEY,
    shipment_id UUID NOT NULL,
    amount DECIMAL(19,2) NOT NULL,
    description VARCHAR(255),
    created_at TIMESTAMP NOT NULL,

    CONSTRAINT fk_cost_shipment
        FOREIGN KEY (shipment_id)
            REFERENCES shipment(id)
);

CREATE INDEX idx_cost_shipment
    ON cost(shipment_id);

CREATE TABLE profit_calculation (
    id UUID PRIMARY KEY,
    total_income DECIMAL(19,2) NOT NULL,
    total_cost DECIMAL(19,2) NOT NULL,
    profit DECIMAL(19,2) NOT NULL,
    status VARCHAR(20) NOT NULL,
    calculated_at TIMESTAMP NOT NULL
);

CREATE INDEX idx_profit_shipment
    ON profit_calculation(id);

CREATE TABLE logs (
    id UUID PRIMARY KEY,
    level VARCHAR(10) NOT NULL,
    operation VARCHAR(100) NOT NULL,
    message VARCHAR(500),
    created_at TIMESTAMP NOT NULL
);

CREATE INDEX idx_logs_created_at
    ON logs(created_at);

CREATE INDEX idx_logs_level
    ON logs(level);
