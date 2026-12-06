# Sistema de inventario y ventas de una tienda

Proyecto Integrador de Diseño de Bases de Datos, Universidad Autónoma de Yucatán, Facultad de Matemáticas.

**Equipo 2:** David Enrique García Torres, Jorge Eduardo Ku May
**Profesora:** Erika Rossana Llanes Castro

## Descripción

Aplicación de consola en Java que administra la información de una tienda
mediante operaciones CRUD (crear, consultar, actualizar y eliminar) sobre las
tablas relacionadas `categoria` y `producto` de una base de datos MySQL
normalizada hasta 3FN. Incluye una consulta con `INNER JOIN` que muestra cada
producto junto con su categoría.

## Requisitos

- Java 17 o superior (se probó con Java 25)
- MySQL 8.0.16 o superior (los `CHECK` requieren esa versión)
- MySQL Connector/J (se usó la 26.10.0)

## Estructura

```
proyecto-integrador/
├── sql/
│   ├── ddl.sql              # Esquema completo (9 tablas)
│   └── datos_ejemplo.sql    # Datos de prueba de categorías y productos
├── src/
│   ├── ConexionDB.java      # Conexión JDBC
│   ├── CategoriaDAO.java    # CRUD de categoría
│   ├── ProductoDAO.java     # CRUD de producto (con JOIN)
│   └── Main.java            # Menú de consola
└── README.md
```

## Configuración

1. Ejecutar `sql/ddl.sql` en MySQL (con DBeaver, Workbench o la consola).
   Crea la base `tienda_inventario` y sus 9 tablas.
2. Ejecutar `sql/datos_ejemplo.sql` para cargar datos de prueba.
3. Crear una carpeta `lib/` en la raíz y colocar ahí el archivo
   `mysql-connector-j-<versión>.jar`.
4. Definir la contraseña de MySQL como variable de entorno. El usuario es
   `root` y el servidor `localhost:3306`; si es distinto, editar `ConexionDB.java`.

   PowerShell (Windows):
   ```
   $env:DB_PASS="contraseña"
   ```
   Linux o macOS:
   ```
   export DB_PASS="contraseña"
   ```

## Compilar y ejecutar

Desde la raíz del proyecto.

Windows (PowerShell):
```
javac -encoding UTF-8 -cp "lib/*" -d out src/*.java
java -cp "out;lib/*" Main
```

Linux o macOS:
```
javac -encoding UTF-8 -cp "lib/*" -d out src/*.java
java -cp "out:lib/*" Main
```

## Uso

El programa muestra un menú numerado con las operaciones sobre categorías (1 a 4)
y productos (5 a 8). La opción 6 lista los productos con su categoría mediante
un `JOIN`. Intentar eliminar una categoría que tiene productos es rechazado por
la llave foránea (`ON DELETE RESTRICT`).

## Notas

- La contraseña no se guarda en el código ni en el repositorio.
- El esquema fue diseñado y normalizado en los Avances 1 a 3 del proyecto.