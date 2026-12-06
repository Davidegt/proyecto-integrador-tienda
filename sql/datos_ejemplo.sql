INSERT INTO categoria (nombre, descripcion) VALUES
('Bebidas', 'Refrescos y jugos'),
('Lacteos', 'Leche, queso y yogur'),
('Abarrotes', 'Productos de despensa');

INSERT INTO producto (nombre, precio, existencias, stock_minimo, id_categoria) VALUES
('Refresco cola 600ml', 18.50, 50, 20, 1),
('Jugo de naranja 1L', 32.00, 8, 15, 1),
('Leche entera 1L', 27.00, 40, 20, 2),
('Queso panela 400g', 65.00, 15, 10, 2),
('Arroz 1kg', 24.00, 60, 25, 3),
('Frijol negro 1kg', 29.50, 35, 15, 3);