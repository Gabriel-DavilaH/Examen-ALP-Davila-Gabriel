import java.util.ArrayList;


public class GestionAcademica {

    private ArrayList<Estudiante> estudiantes;

    public GestionAcademica() {
        estudiantes = new ArrayList<Estudiante>();
    }

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public void setEstudiantes(ArrayList<Estudiante> lista) {
        this.estudiantes = lista;
    }

    public boolean existeCodigo(String codigo) {
        return buscarPorCodigo(codigo) != null;
    }

    
    public boolean registrar(Estudiante e) {
        if (existeCodigo(e.getCodigo())) {
            return false;
        }
        estudiantes.add(e);
        return true;
    }

    public Estudiante buscarPorCodigo(String codigo) {
        for (int i = 0; i < estudiantes.size(); i++) {
            if (estudiantes.get(i).getCodigo().equalsIgnoreCase(codigo)) {
                return estudiantes.get(i);
            }
        }
        return null;
    }

    public void listar() {
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }
        System.out.println("\nLISTA DE ESTUDIANTES");
        for (int i = 0; i < estudiantes.size(); i++) {
            System.out.println(estudiantes.get(i));
        }
    }

    public void mostrarDetalle(Estudiante e) {
        int[] n = e.getNotas();
        System.out.println("\n--- DATOS DEL ESTUDIANTE ---");
        System.out.println("Codigo:          " + e.getCodigo());
        System.out.println("Nombre:          " + e.getNombre());
        System.out.println("Calificaciones:  " + n[0] + ", " + n[1] + ", " + n[2]);
        System.out.printf("Promedio:        %.2f%n", e.calcularPromedio());
        System.out.println("Nota maxima:     " + e.obtenerNotaMaxima());
        System.out.println("Nota minima:     " + e.obtenerNotaMinima());
        System.out.println("Estado:          " + e.obtenerEstado());
    }

    public double calcularPromedioGeneral() {
        if (estudiantes.isEmpty()) {
            return 0;
        }
        double suma = 0;
        for (int i = 0; i < estudiantes.size(); i++) {
            suma += estudiantes.get(i).calcularPromedio();
        }
        return suma / estudiantes.size();
    }

    public ArrayList<Estudiante> ordenarPorPromedio() {
        ArrayList<Estudiante> copia = new ArrayList<Estudiante>(estudiantes);
        for (int i = 0; i < copia.size() - 1; i++) {
            for (int j = 0; j < copia.size() - 1 - i; j++) {
                if (copia.get(j).calcularPromedio() < copia.get(j + 1).calcularPromedio()) {
                    Estudiante aux = copia.get(j);
                    copia.set(j, copia.get(j + 1));
                    copia.set(j + 1, aux);
                }
            }
        }
        return copia;
    }

    public void generarReporte() {
        System.out.println("\n===== REPORTE ACADEMICO =====");
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados. No se puede generar el reporte.");
            return;
        }

        int total = estudiantes.size();
        int aprobados = 0;
        int reprobados = 0;
        Estudiante mejor = estudiantes.get(0);
        Estudiante peor = estudiantes.get(0);

        for (int i = 0; i < total; i++) {
            Estudiante e = estudiantes.get(i);
            if (e.obtenerEstado().equals("APROBADO")) {
                aprobados++;
            } else {
                reprobados++;
            }
            if (e.calcularPromedio() > mejor.calcularPromedio()) {
                mejor = e;
            }
            if (e.calcularPromedio() < peor.calcularPromedio()) {
                peor = e;
            }
        }

        double promGeneral = calcularPromedioGeneral();
        double porcentaje = (aprobados * 100.0) / total;

        System.out.println("Total de estudiantes: " + total);
        System.out.println("Aprobados:            " + aprobados);
        System.out.println("Reprobados:           " + reprobados);
        System.out.printf("Promedio general:     %.2f%n", promGeneral);
        System.out.printf("Porcentaje aprobados: %.2f %%%n", porcentaje);
        System.out.printf("Promedio mas alto:    %s (%.2f)%n", mejor.getNombre(), mejor.calcularPromedio());
        System.out.printf("Promedio mas bajo:    %s (%.2f)%n", peor.getNombre(), peor.calcularPromedio());

        System.out.println("\nEstudiantes con promedio inferior al general:");
        int contador = 0;
        for (int i = 0; i < total; i++) {
            Estudiante e = estudiantes.get(i);
            if (e.calcularPromedio() < promGeneral) {
                System.out.printf("  - %s (%.2f)%n", e.getNombre(), e.calcularPromedio());
                contador++;
            }
        }
        if (contador == 0) {
            System.out.println("  Ninguno.");
        }

        System.out.println("\nListado ordenado de mayor a menor promedio:");
        ArrayList<Estudiante> ordenados = ordenarPorPromedio();
        for (int i = 0; i < ordenados.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + ordenados.get(i));
        }
    }
}
