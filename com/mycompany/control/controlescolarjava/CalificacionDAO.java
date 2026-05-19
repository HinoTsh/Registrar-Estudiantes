/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author AJSL
 */
package dao;

import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import modelos.Calificacion;

public class CalificacionDAO {

    Connection conexion;

    public CalificacionDAO() {
        conexion = ConexionBD.conectar();
    }

    public void insertar(Calificacion calificacion) {

        try {

            String sql = """
                    INSERT INTO calificaciones
                    (estudiante_id, materia_id, calificacion)
                    VALUES(?,?,?)
                    """;

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setInt(1,
                    calificacion.getEstudiante().getId());

            ps.setInt(2,
                    calificacion.getMateria().getId());

            ps.setDouble(3,
                    calificacion.getCalificacion());

            ps.executeUpdate();

            System.out.println("Calificación registrada");

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    public void mostrar() {

        try {

            String sql = """
                    SELECT
                    e.nombre AS estudiante,
                    m.nombre AS materia,
                    c.calificacion
                    FROM calificaciones c
                    JOIN estudiantes e
                    ON c.estudiante_id = e.id
                    JOIN materias m
                    ON c.materia_id = m.id
                    """;

            Statement st = conexion.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                System.out.println(
                        rs.getString("estudiante")
                        + " | "
                        + rs.getString("materia")
                        + " | "
                        + rs.getDouble("calificacion")
                );
            }

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
}