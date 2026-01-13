package herenciaPersona;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class MainPersona {
    public static void main(String[] args){
        List<Persona> listado = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int opc = 0;
        do {
            try {
                menu();
                opc = obtenerEnteroConReintento(sc, "Selecciona una opción (1-7): ", 1, 7);

                switch (opc){
                    case 1:
                        ingresarAlumnoMagister(sc, listado);
                        break;
                    case 2:
                        ingresarAlumnoPregrado(sc, listado);
                        break;
                    case 3:
                        ingresarProfesorHoras(sc, listado);
                        break;
                    case 4:
                        mostrarAlumnosMagister(listado);
                        break;
                    case 5:
                        mostrarAlumnosPregrado(listado);
                        break;
                    case 6:
                        mostrarProfesoresHoras(listado);
                        break;
                    case 7:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opción no válida");
                }
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
            }
        } while(opc != 7);
        sc.close();
    }

    static void menu(){
        System.out.println("\n===== SISTEMA DE REGISTRO UNIVERSITARIO =====");
        System.out.println("1. Ingresar un Alumno Magister");
        System.out.println("2. Ingresar Alumno Pregrado");
        System.out.println("3. Ingresar Profesor por horas");
        System.out.println("4. Mostrar lista de Alumnos Magister");
        System.out.println("5. Mostrar lista de Alumnos Pregrado");
        System.out.println("6. Mostrar lista de Profesores por hora");
        System.out.println("7. Salir");
    }

    // Método para verificar si una cédula ya existe en el listado
    private static boolean cedulaExiste(List<Persona> listado, String cedula) {
        for (Persona persona : listado) {
            if (persona.getCedula().equals(cedula)) {
                return true;
            }
        }
        return false;
    }

    // ==============================================
    // MÉTODOS DE VALIDACIÓN CON REINTENTO
    // ==============================================

    // Método para obtener texto no vacío con reintento
    private static String obtenerTextoNoVacioConReintento(Scanner sc, String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String texto = sc.nextLine().trim();

                if (texto.isEmpty()) {
                    throw new Exception("Este campo no puede estar vacío.");
                }

                return texto;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                System.out.println("Por favor, ingrese el dato nuevamente.");
            }
        }
    }

    // Método para obtener cédula válida con reintento
    private static String obtenerCedulaValidaConReintento(Scanner sc, String mensaje, List<Persona> listado) {
        while (true) {
            try {
                System.out.print(mensaje);
                String cedula = sc.nextLine().trim();

                // Validar que no esté vacía
                if (cedula.isEmpty()) {
                    throw new Exception("La cédula no puede estar vacía.");
                }

                // Validar que solo contenga dígitos
                if (!cedula.matches("\\d+")) {
                    throw new Exception("La cédula solo debe contener dígitos numéricos (0-9).");
                }

                // Validar que tenga exactamente 10 dígitos
                if (cedula.length() != 10) {
                    throw new Exception("La cédula debe tener exactamente 10 dígitos. Ingresó: " + cedula.length() + " dígitos.");
                }

                // Validar que la cédula no esté duplicada
                if (cedulaExiste(listado, cedula)) {
                    throw new Exception("La cédula " + cedula + " ya está registrada en el sistema. No se permiten cédulas duplicadas.");
                }

                return cedula;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                System.out.println("Por favor, ingrese la cédula nuevamente.");
            }
        }
    }

    // Método para obtener entero con reintento
    private static int obtenerEnteroConReintento(Scanner sc, String mensaje, int min, int max) {
        while (true) {
            try {
                System.out.print(mensaje);
                String entrada = sc.nextLine().trim();

                // Validar que no esté vacía
                if (entrada.isEmpty()) {
                    throw new Exception("Este campo no puede estar vacío.");
                }

                // Validar que sea un número entero
                int numero;
                try {
                    numero = Integer.parseInt(entrada);
                } catch (NumberFormatException e) {
                    throw new Exception("Debe ingresar un número entero válido.");
                }

                // Validar rango
                if (numero < min || numero > max) {
                    throw new Exception("El número debe estar entre " + min + " y " + max + ".");
                }

                return numero;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                System.out.println("Por favor, ingrese el número nuevamente.");
            }
        }
    }

    // ==============================================
    // MÉTODOS PARA INGRESAR DATOS
    // ==============================================

    private static void ingresarAlumnoMagister(Scanner sc, List<Persona> listado) {
        System.out.println("\n=== INGRESAR ALUMNO MAGISTER ===");

        String cedula = obtenerCedulaValidaConReintento(sc, "Ingrese la cédula (10 dígitos): ", listado);
        String nombre = obtenerTextoNoVacioConReintento(sc, "Ingrese el nombre: ");
        String universidad = obtenerTextoNoVacioConReintento(sc, "Ingrese la universidad: ");
        String tesis = obtenerTextoNoVacioConReintento(sc, "Ingrese el tema de la tesis: ");

        listado.add(new AlumnoMagister(cedula, nombre, universidad, tesis));
        System.out.println("\n¡Alumno Magister registrado exitosamente!");
    }

    private static void ingresarAlumnoPregrado(Scanner sc, List<Persona> listado) {
        System.out.println("\n=== INGRESAR ALUMNO PREGRADO ===");

        String cedula = obtenerCedulaValidaConReintento(sc, "Ingrese la cédula (10 dígitos): ", listado);
        String nombre = obtenerTextoNoVacioConReintento(sc, "Ingrese el nombre: ");
        String universidad = obtenerTextoNoVacioConReintento(sc, "Ingrese la universidad: ");
        String carrera = obtenerTextoNoVacioConReintento(sc, "Ingrese la carrera: ");

        listado.add(new AlumnoPregrado(cedula, nombre, universidad, carrera));
        System.out.println("\n¡Alumno de Pregrado registrado exitosamente!");
    }

    private static void ingresarProfesorHoras(Scanner sc, List<Persona> listado) {
        System.out.println("\n=== INGRESAR PROFESOR POR HORAS ===");

        String cedula = obtenerCedulaValidaConReintento(sc, "Ingrese la cédula (10 dígitos): ", listado);
        String nombre = obtenerTextoNoVacioConReintento(sc, "Ingrese el nombre: ");
        String especialidad = obtenerTextoNoVacioConReintento(sc, "Ingrese la especialidad: ");
        int horas = obtenerEnteroConReintento(sc, "Ingrese el número de horas semanales (1-40): ", 1, 40);

        listado.add(new ProfesorHoras(cedula, nombre, especialidad, horas));
        System.out.println("\n¡Profesor por horas registrado exitosamente!");
    }

    // ==============================================
    // MÉTODOS PARA MOSTRAR DATOS
    // ==============================================

    private static void mostrarAlumnosMagister(List<Persona> listado) {
        System.out.println("\n=== LISTA DE ALUMNOS MAGISTER ===");
        boolean encontrados = false;

        for (Persona p : listado) {
            if (p instanceof AlumnoMagister) {
                System.out.println(p);
                encontrados = true;
            }
        }

        if (!encontrados) {
            System.out.println("No existen alumnos de Magister registrados.");
        }
    }

    private static void mostrarAlumnosPregrado(List<Persona> listado) {
        System.out.println("\n=== LISTA DE ALUMNOS PREGRADO ===");
        boolean encontrados = false;

        for (Persona p : listado) {
            if (p instanceof AlumnoPregrado) {
                System.out.println(p);
                encontrados = true;
            }
        }

        if (!encontrados) {
            System.out.println("No existen alumnos de Pregrado registrados.");
        }
    }

    private static void mostrarProfesoresHoras(List<Persona> listado) {
        System.out.println("\n=== LISTA DE PROFESORES POR HORA ===");
        boolean encontrados = false;

        for (Persona p : listado) {
            if (p instanceof ProfesorHoras) {
                ProfesorHoras prof = (ProfesorHoras) p;
                double salario = prof.getHoras() * 12.50 * 4; // 4 semanas al mes

                System.out.println("Nombre: " + prof.getNombre());
                System.out.println("Cédula: " + prof.getCedula());
                System.out.println("Especialidad: " + prof.getEspecialidad());
                System.out.println("Horas semanales: " + prof.getHoras());
                System.out.printf("Salario mensual estimado: $%.2f%n", salario);
                System.out.println("---");

                encontrados = true;
            }
        }

        if (!encontrados) {
            System.out.println("No existen profesores por hora registrados.");
        }
    }
}