-- Run against a dedicated local MySQL database selected by the caller.
CREATE TABLE IF NOT EXISTS producto (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    descripcion VARCHAR(255) NOT NULL,
    precio DOUBLE NOT NULL,
    cantidad INT NOT NULL,
    CHECK (precio >= 0),
    CHECK (cantidad >= 0)
);
