-- Seleccionamos la base de datos.
USE stockmanager;

-- Insertamos los productos iniciales del inventario.
INSERT INTO products (name, category, price, stock)
VALUES
    ('Portátil', 'Tecnología', 800.00, 10),
    ('Ratón', 'Tecnología', 20.00, 25),
    ('Teclado', 'Tecnología', 50.00, 3),
    ('Silla', 'Muebles', 120.00, 2),
    ('Mesa', 'Muebles', 200.00, 8);
