# AulaLogic

## Identificación
- **Estudiante:** Apellido Nombre  *(completar)*
- **Asignatura:** Algoritmos y Lógica de Programación
- **Universidad:** Universidad Técnica de Ambato - FISEI - Ingeniería de Software
- **Variante asignada:** B *(completar; cambiar también `LIMITE_APROBACION` en `Estudiante.java`)*
- **Promedio mínimo de aprobación:** 12

## Descripción del problema
La Universidad Técnica de Ambato necesita un sistema de consola que permita registrar, consultar, procesar y almacenar las calificaciones de los estudiantes de una asignatura, conservando los datos entre ejecuciones y generando indicadores del rendimiento del curso.

## Compilación y ejecución
Para la Ejecución del programa Abrimos la carpeta src/ y ejecutamos el programa original Main.java

## Estructura
```
src/Main.java              Menú y flujo principal
src/Estudiante.java        Datos del estudiante y cálculos (promedio, máx., mín., estado)
src/GestionAcademica.java  Lista de estudiantes, búsqueda, ordenamiento y reporte
src/GestorArchivos.java    Lectura y escritura de datos/estudiantes.txt
datos/estudiantes.txt      Persistencia (formato codigo;nombre;n1;n2;n3)
docs/                      Análisis y casos de prueba
evidencias/                Capturas de ejecución
```

## Funcionalidades implementadas
- Registro con validación: código único, código y nombre no vacíos y sin `;`, notas enteras entre 0 y 20 (se vuelven a pedir si son incorrectas).
- Cálculo de promedio (sin división entera), nota máxima, nota mínima y estado APROBADO/REPROBADO.
- Listado y búsqueda por código (mensaje informativo si no existe).
- Reporte académico: total, aprobados, reprobados, promedio general, porcentaje de aprobados, mejor y peor promedio, estudiantes bajo el promedio general y listado ordenado de mayor a menor.
- Persistencia con `BufferedWriter`/`BufferedReader`, carga automática al iniciar y guardado al salir; manejo de archivo inexistente y de líneas dañadas con `try-catch`.
- Menú que se repite hasta elegir la opción 6 y controla opciones incorrectas.

## Limitaciones
- Las notas deben ser enteras (según el enunciado).
- En caso de empate en mejor o peor promedio se muestra el primer estudiante registrado.
- No se pueden editar ni eliminar estudiantes (no está en los requerimientos).
