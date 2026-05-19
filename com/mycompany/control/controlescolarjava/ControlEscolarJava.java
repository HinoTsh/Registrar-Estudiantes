/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.control.controlescolarjava;

/**
 *
 * @author AJSL
 */
import dao.CalificacionDAO;
import dao.CarreraDAO;
import dao.EstudianteDAO;
import dao.MateriaDAO;
import java.util.Scanner;
import modelos.Calificacion;
import modelos.Carrera;
import modelos.Estudiante;
import modelos.Materia;

public class ControlEscolarJava {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CarreraDAO carreraDAO = new CarreraDAO();
        EstudianteDAO estudianteDAO = new EstudianteDAO();
        MateriaDAO materiaDAO = new MateriaDAO();
        CalificacionDAO calificacionDAO =
                new CalificacionDAO();

        int opcion;

        do {

            System.out.println("\n===== CONTROL ESCOLAR =====");

            System.out.println("1. Registrar carrera");
            System.out.println("2. Registrar estudiante");
            System.out.println("3. Buscar estudiante");
            System.out.println("4. Eliminar estudiante");
            System.out.println("5. Registrar materia");
            System.out.println("6. Asignar calificación");
            System.out.println("7. Mostrar estudiantes");
            System.out.println("8. Mostrar calificaciones");
            System.out.println("9. Salir");

            System.out.print("Opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    System.out.print("Nombre carrera: ");

                    String nombreCarrera =
                            sc.nextLine();

                    Carrera carrera =
                            new Carrera(0, nombreCarrera);

                    carreraDAO.insertar(carrera);

                    break;

                case 2:

                    System.out.print("Nombre estudiante: ");
                    String nombre = sc.nextLine();

                    System.out.print("Matrícula: ");
                    String matricula = sc.nextLine();

                    carreraDAO.mostrar();

                    System.out.print("ID Carrera: ");
                    int carreraId = sc.nextInt();

                    Carrera carreraEst =
                            new Carrera(carreraId, "");

                    Estudiante estudiante =
                            new Estudiante(
                                    0,
                                    nombre,
                                    matricula,
                                    carreraEst
                            );

                    estudianteDAO.insertar(estudiante);

                    break;

                case 3:

                    System.out.print("Matrícula: ");
                    String mat = sc.nextLine();

                    estudianteDAO.buscar(mat);

                    break;

                case 4:

                    estudianteDAO.mostrar();

                    System.out.print("ID eliminar: ");
                    int idEliminar = sc.nextInt();

                    estudianteDAO.eliminar(idEliminar);

                    break;

                case 5:

                    System.out.print("Nombre materia: ");

                    String nombreMateria =
                            sc.nextLine();

                    Materia materia =
                            new Materia(0, nombreMateria);

                    materiaDAO.insertar(materia);

                    break;

                case 6:

                    estudianteDAO.mostrar();

                    System.out.print("ID estudiante: ");
                    int estudianteId = sc.nextInt();

                    materiaDAO.mostrar();

                    System.out.print("ID materia: ");
                    int materiaId = sc.nextInt();

                    System.out.print("Calificación: ");
                    double calif = sc.nextDouble();

                    Estudiante est =
                            new Estudiante();

                    est.setId(estudianteId);

                    Materia matObj =
                            new Materia();

                    matObj.setId(materiaId);

                    Calificacion calificacion =
                            new Calificacion(
                                    0,
                                    est,
                                    matObj,
                                    calif
                            );

                    calificacionDAO.insertar(calificacion);

                    break;

                case 7:

                    estudianteDAO.mostrar();

                    break;

                case 8:

                    calificacionDAO.mostrar();

                    break;

                case 9:

                    System.out.println("Adiós");

                    break;

                default:

                    System.out.println("Opción inválida");
            }

        } while (opcion != 9);
    }
}
