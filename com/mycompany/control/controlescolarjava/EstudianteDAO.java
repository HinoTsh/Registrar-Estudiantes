/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import modelos.Estudiante;

public class EstudianteDAO {

    Connection conexion;

    public EstudianteDAO() {
        conexion = ConexionBD.conectar();
    }

    public void insertar(Estudiante estudiante) {

        try {

            String sql = """
                    INSERT INTO estudiantes
                    (nombre, matricula, carrera_id)
                    VALUES(?,?,?)
                    """;

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setString(1, estudiante.getNombre());
            ps.setString(2, estudiante.getMatricula());
            ps.setInt(3,
                    estudiante.getCarrera().getId());

            ps.executeUpdate();

            System.out.println("Estudiante registrado");

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    public void mostrar() {

        try {

            String sql = """
                    SELECT e.id,
                    e.nombre,
                    e.matricula,
                    c.nombre AS carrera
                    FROM estudiantes e
                    JOIN carreras c
                    ON e.carrera_id = c.id
                    """;

            Statement st = conexion.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id")
                        + " | "
                        + rs.getString("nombre")
                        + " | "
                        + rs.getString("matricula")
                        + " | "
                        + rs.getString("carrera")
                );
            }

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    public void buscar(String matricula) {

        try {

            String sql = """
                    SELECT e.id,
                    e.nombre,
                    e.matricula,
                    c.nombre AS carrera
                    FROM estudiantes e
                    JOIN carreras c
                    ON e.carrera_id = c.id
                    WHERE matricula = ?
                    """;

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setString(1, matricula);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        rs.getString("nombre")
                        + " | "
                        + rs.getString("matricula")
                        + " | "
                        + rs.getString("carrera")
                );

            } else {

                System.out.println("No encontrado");
            }

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    public void eliminar(int id) {

        try {

            String sql =
                    "DELETE FROM estudiantes WHERE id = ?";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Estudiante eliminado");

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
}