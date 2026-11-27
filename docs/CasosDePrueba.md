# Casos de prueba

|N|CODIGO|NOMBRE|CALIFICACIONES(0-20)|
|---|---|---|---|
|1-|E001|Ana Torres|15;18;12|
|2-|E002|Luis Perez|8;10;12|
|3-|E003|Marta Ruiz|20;18;19|
|4-|E004|Pedro Salazar|12;12;12|
|5-|E005|Gabriel Marcelo Davila|10;5;20|

## Reporte obtenido con 5 estudiantes
Total 5, aprobados 3, reprobados 2, promedio general 13,53, porcentaje de aprobados 60.00 %, mejor promedio Marta Ruiz (19.00), peor promedio Luis Perez (10.00), bajo el promedio general: Luis Perez, Pedro Salazar y Gabriel Marcelo Davila.

## Matriz de casos obligatorios (variante B, límite 12)

|Caso|Situación|Entrada|Resultado esperado|Resultado obtenido|Estado|
|---|---|---|---|---|---|
|CP01|Registro correcto|Opción 1: E005, Gabriel Marcelo Davila, 10, 5, 20|Se registra; promedio 11.67 REPROBADO|Estudiante registrado correctamente. Promedio: 11.67 - REPROBADO|Aprobado|
|CP02|Código duplicado|Opción 1: código E001|Mensaje de error, no se registra|Error: el codigo 'E001' ya esta registrado.|Aprobado|
|CP03|Calificación fuera de rango|Notas 25, -3, abc y luego 14|Se vuelve a pedir hasta ser válida|Mostró mensajes de error y aceptó 14|Aprobado|
|CP04|Promedio igual al límite|E004 con 12;12;12|Promedio 12.00 y estado APROBADO|Promedio 12.00 - APROBADO|Aprobado|
|CP05|Búsqueda existente|Opción 3: E001|Muestra código, nombre, notas, promedio, máx., mín. y estado|Ficha completa (15, 18, 12; prom. 15.00; máx. 18; mín. 12; APROBADO)|Aprobado|
|CP06|Búsqueda inexistente|Opción 3: E999|Mensaje informativo|No existe un estudiante con el codigo 'E999'.|Aprobado|
|CP07|Reporte sin estudiantes|Sin datos, opción 4|Mensaje, sin división entre cero|No hay estudiantes registrados. No se puede generar el reporte.|Aprobado|
|CP08|Guardado y recuperación|Registrar E005, opción 5, salir y volver a ejecutar|Al reiniciar aparecen los 5 estudiantes|Estudiantes cargados: 5 y listado completo|Aprobado|