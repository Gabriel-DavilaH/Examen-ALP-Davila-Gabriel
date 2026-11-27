import java.util.Scanner;


public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        GestionAcademica gestion = new GestionAcademica();
        GestorArchivos archivos = new GestorArchivos("datos/estudiantes.txt");

        
        gestion.setEstudiantes(archivos.cargar());
        System.out.println("Estudiantes cargados: " + gestion.getEstudiantes().size());

        int opcion;
        do {
            mostrarMenu();
            opcion = leerOpcion();
            switch (opcion) {
                case 1:
                    registrarEstudiante(gestion);
                    break;
                case 2:
                    gestion.listar();
                    break;
                case 3:
                    buscarEstudiante(gestion);
                    break;
                case 4:
                    gestion.generarReporte();
                    break;
                case 5:
                    if (archivos.guardar(gestion.getEstudiantes())) {
                        System.out.println("Registros guardados correctamente.");
                    }
                    break;
                case 6:
                    archivos.guardar(gestion.getEstudiantes());
                    System.out.println("Registros guardados. Hasta pronto.");
                    break;
                default:
                    System.out.println("Opcion incorrecta. Elija un numero del 1 al 6.");
            }
        } while (opcion != 6);
    }

    private static void mostrarMenu() {
        System.out.println("\n=====================================");
        System.out.println("        SISTEMA AULALOGIC");
        System.out.println("=====================================");
        System.out.println("1. Registrar estudiante");
        System.out.println("2. Listar estudiantes");
        System.out.println("3. Buscar estudiante");
        System.out.println("4. Generar reporte academico");
        System.out.println("5. Guardar registros");
        System.out.println("6. Salir");
        System.out.println("=====================================");
        System.out.print("Seleccione una opcion: ");
    }

    private static int leerOpcion() {
        if (!sc.hasNextLine()) {
            return 6; 
        }
        String texto = sc.nextLine().trim();
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void registrarEstudiante(GestionAcademica gestion) {
        System.out.println("\n--- REGISTRAR ESTUDIANTE ---");

        String codigo = leerTexto("Codigo: ");
        if (gestion.existeCodigo(codigo)) {
            System.out.println("Error: el codigo '" + codigo + "' ya esta registrado.");
            return;
        }
        String nombre = leerTexto("Nombre completo: ");

        int[] notas = new int[Estudiante.CANTIDAD_NOTAS];
        for (int i = 0; i < notas.length; i++) {
            notas[i] = leerNota(i + 1);
        }

        Estudiante e = new Estudiante(codigo, nombre, notas);
        if (gestion.registrar(e)) {
            System.out.println("Estudiante registrado correctamente.");
            System.out.printf("Promedio: %.2f - Estado: %s%n", e.calcularPromedio(), e.obtenerEstado());
        }
    }

    
    private static String leerTexto(String mensaje) {
        String texto;
        while (true) {
            System.out.print(mensaje);
            texto = sc.nextLine().trim();
            if (texto.isEmpty()) {
                System.out.println("El campo no puede estar vacio.");
            } else if (texto.contains(";")) {
                System.out.println("El campo no puede contener punto y coma (;).");
            } else {
                return texto;
            }
        }
    }

   private static int leerNota(int numero) {
        while (true) {
            System.out.print("Calificacion " + numero + " (0-20): ");
            String texto = sc.nextLine().trim();
            try {
                int nota = Integer.parseInt(texto);
                if (nota >= 0 && nota <= 20) {
                    return nota;
                }
                System.out.println("La calificacion debe estar entre 0 y 20.");
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero entero valido.");
            }
        }
    }

    private static void buscarEstudiante(GestionAcademica gestion) {
        System.out.print("\nIngrese el codigo a buscar: ");
        String codigo = sc.nextLine().trim();
        Estudiante e = gestion.buscarPorCodigo(codigo);
        if (e == null) {
            System.out.println("No existe un estudiante con el codigo '" + codigo + "'.");
        } else {
            gestion.mostrarDetalle(e);
        }
    }
}
