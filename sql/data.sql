-- Seleccionamos la base de datos.
USE stockmanager;

-- Insertamos los productos iniciales del inventario.
INSERT INTO products (name, category, price, stock)
VALUES
    ('Laptop', 'Technology', 800.00, 10),
    ('Mouse', 'Technology', 20.00, 25),
    ('Keyboard', 'Technology', 50.00, 3),
    ('Chair', 'Furniture', 120.00, 2),
    ('Table', 'Furniture', 200.00, 8);