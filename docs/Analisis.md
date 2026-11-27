# Análisis 

## Entrada
| Dato | Tipo | Validación |
|---|---|---|
| Código | String | No vacío, sin `;`, no repetido |
| Nombre completo | String | No vacío, sin `;` |
| Calificación 1, 2, 3 | int | Entre 0 y 20 |
| Opción de menú | int | Entre 1 y 6 |
| Código a buscar | String | - |

## Proceso
1. Cargar `datos/estudiantes.txt` al iniciar (si no existe, lista vacía).
2. Mostrar el menú en un ciclo `do-while` hasta elegir 6.
3. **Registrar:** validar datos, crear `Estudiante`, agregarlo al `ArrayList`.
4. **Promedio** = (n1 + n2 + n3) / 3.0 (con `double`, sin división entera).
5. **Máximo / mínimo:** recorrido del arreglo `notas` comparando.
6. **Estado:** si promedio >= límite (12, variante B) → APROBADO; si no → REPROBADO.
7. **Reporte:** contadores (aprobados/reprobados), acumulador (suma de promedios), búsqueda del mayor y menor promedio, ordenamiento burbuja descendente. Si la lista está vacía no se calcula nada (evita dividir entre cero).
8. **Guardar:** escribir toda la lista, una línea por estudiante, reemplazando el archivo.

## Salida
- Menú, mensajes de validación y confirmación.
- Listado, ficha del estudiante y reporte académico.
- Archivo `datos/estudiantes.txt` con formato `codigo;nombre;n1;n2;n3`.

## Diseño de clases
- **Estudiante:** atributos privados `codigo`, `nombre`, `notas[]`; métodos `calcularPromedio()`, `obtenerNotaMaxima()`, `obtenerNotaMinima()`, `obtenerEstado()`.
- **GestionAcademica:** `ArrayList<Estudiante>`; `registrar`, `buscarPorCodigo`, `listar`, `ordenarPorPromedio`, `generarReporte`.
- **GestorArchivos:** `guardar(lista)` y `cargar()`.
- **Main:** menú y coordinación.

## Prueba de escritorio (promedio y estado, límite 12)
| Estudiante | Notas | Suma | Promedio | Estado |
|---|---|---|---|---|
| Ana Torres | 15, 18, 12 | 45 | 15.00 | APROBADO |
| Luis Perez | 8, 10, 12 | 30 | 10.00 | REPROBADO |
| Marta Ruiz | 20, 18, 19 | 57 | 19.00 | APROBADO |
| Pedro Salazar | 12, 12, 12 | 36 | 12.00 | APROBADO (igual al límite) |
