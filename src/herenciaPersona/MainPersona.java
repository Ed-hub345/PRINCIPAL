package herenciaPersona;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainPersona {
    public static void main(String[] args){
        List<Persona> listado = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        String cedula;
        String nombre;
        String especialidad;
        int horas;
        String universidad;
        String carrera;
        String tesis;
        int opc;
        do {
            menu();
            opc = Integer.parseInt(sc.nextLine());
            switch (opc){
                case 1: {
                    System.out.println("Ingrese la cedula: ");
                    cedula = sc.nextLine();
                    System.out.println("Ingrese el nombre: ");
                    nombre = sc.nextLine();
                    System.out.println("Ingrese la universidad: ");
                    universidad = sc.nextLine();
                    System.out.println("Ingrese el tipo de la tesis: ");
                    tesis = sc.nextLine();
                    listado.add(new AlumnoMagister(cedula, nombre, universidad, tesis));
                }break;
                case 2: {
                    System.out.println("Ingrese la cedula: ");
                    cedula = sc.nextLine();
                    System.out.println("Ingrese el nombre: ");
                    nombre = sc.nextLine();
                    System.out.println("Ingrese la universidad: ");
                    universidad = sc.nextLine();
                    System.out.println("Ingrese la carrera: ");
                    carrera = sc.nextLine();
                    listado.add(new AlumnoPregrado(cedula, nombre, universidad, carrera));
                }break;
                case 3: {
                    System.out.println("Ingrese la cedula: ");
                    cedula = sc.nextLine();
                    System.out.println("Ingrese el nombre: ");
                    nombre = sc.nextLine();
                    System.out.println("Ingrese la universidad: ");
                    universidad = sc.nextLine();
                    System.out.println("Ingrese el numero de horas (semanales): ");
                    horas = Integer.parseInt(sc.nextLine());
                    listado.add(new ProfesorHoras(cedula, nombre, universidad, horas));
                }break;
                case 4: {
                    StringBuilder sb = new StringBuilder();
                    for (Persona p : listado) {
                        if (p instanceof AlumnoMagister) {
                            sb.append(p).append("\n");
                        }
                    }
                    if (sb.length() == 0) {
                        System.out.println("No existen alumnos de Magister registrados.");
                    } else {
                        System.out.println("----Lista de Alumnos Magister----");
                        System.out.println(sb);
                    }
                } break;
                case 5: {
                    StringBuilder sb = new StringBuilder();
                    for (Persona p : listado) {
                        if (p instanceof AlumnoPregrado) {
                            sb.append(p).append("\n");
                        }
                    }
                    if (sb.length() == 0) {
                        System.out.println("No existen alumnos de Pregrado registrados.");
                    } else {
                        System.out.println("----Lista de Alumnos Pregrado----");
                        System.out.println(sb);
                    }
                } break;
                case 6: {
                    StringBuilder sb = new StringBuilder();
                    for (Persona p : listado) {
                        if (p instanceof ProfesorHoras) {
                            ProfesorHoras prof = (ProfesorHoras) p;
                            double salario = prof.getHoras() * 12.50; // valor constante por hora
                            sb.append("Nombre: ").append(prof.getNombre());
                            sb.append("\nCedula: ").append(prof.getCedula());
                            sb.append("\nHoras semanales: ").append(prof.getHoras());
                            sb.append("\nSalario (mensual): ").append(salario);
                            sb.append("\n\n");
                        }
                    }
                    if (sb.length() == 0) {
                        System.out.println("No existen profesores por hora registrados.");
                    } else {
                        System.out.println("----Lista de Profesores por Hora----");
                        System.out.println(sb);
                    }
                } break;
                default:
                    System.out.println("Opcion no valida");
            }
        }while(opc != 7);
    }
    static void menu(){
        System.out.println("----SISTEMA DE REGISTRO UNIVERSIDAD----");
        System.out.println("1. Ingresar un Alumno Magister");
        System.out.println("2. Ingresar Alumno Pregrado");
        System.out.println("3. Ingresar Profesor por horas");
        System.out.println("4. Mostrar lista de Alumnos Magister");
        System.out.println("5. Mostrar lista de Alumnos Pregrado");
        System.out.println("6. Mostrar lista de Profesores por hora");
        System.out.println("Selecciona una opcion: ");
    }
}
