-- Inserción de Cuentas
INSERT INTO cuenta (numero_cuenta, tipo_cuenta, saldo_inicial, estado, cliente_id) VALUES
('478758', 'Ahorro', 2000, TRUE, 1), -- Jose Lema
('225487', 'Corriente', 100, TRUE, 2), -- Marianela Montalvo
('495878', 'Ahorros', 0, TRUE, 3), -- Juan Osorio, saldo no especificado, pongo 0
('496825', 'Ahorros', 540, TRUE, 2); -- Marianela Montalvo

-- Movimientos para la cuenta 478758 (Ahorro, saldo inicial 2000)
INSERT INTO movimiento (fecha, tipo_movimiento, valor, saldo, cuenta_id)
VALUES ('2025-10-20 10:00:00', 'RETIRO', 575, 1425, 1);

-- Movimientos para la cuenta 225487 (Corriente, saldo inicial 100)
INSERT INTO movimiento (fecha, tipo_movimiento, valor, saldo, cuenta_id)
VALUES ('2025-10-20 10:10:00', 'DEPOSITO', 600, 700, 2);

-- Movimientos para la cuenta 495878 (Ahorros)
INSERT INTO movimiento (fecha, tipo_movimiento, valor, saldo, cuenta_id)
VALUES ('2025-10-20 10:20:00', 'DEPOSITO', 150, 150, 3);

-- Movimientos para la cuenta 496825 (Ahorros, saldo inicial 540)
INSERT INTO movimiento (fecha, tipo_movimiento, valor, saldo, cuenta_id)
VALUES ('2025-10-20 10:30:00', 'RETIRO', 540, 0, 4);


-- Datos de Personas
INSERT INTO cliente_snapshot (id, identificacion, nombre, direccion, telefono, fecha_creacion) VALUES
(1, '1710001001', 'Jose Lema', 'Otavalo sn y principal', '098254785', '2025-10-20 10:00:00'),
(2, '1710001002', 'Marianela Montalvo', 'Amazonas y NNUU', '097548965', '2025-10-20 10:00:00'),
(3, '1710001003', 'Juan Osorio', '13 junio y Equinoccial', '098874587', '2025-10-20 10:00:00');

