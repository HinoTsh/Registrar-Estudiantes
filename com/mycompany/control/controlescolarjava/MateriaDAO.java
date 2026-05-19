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
import modelos.Materia;

public class MateriaDAO {

    Connection conexion;

    public MateriaDAO() {
        conexion = ConexionBD.conectar();
    }

    public void insertar(Materia materia) {

        try {

            String sql =
                    "INSERT INTO materias(nombre) VALUES(?)";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setString(1, materia.getNombre());

            ps.executeUpdate();

            System.out.println("Materia registrada");

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    public void mostrar() {

        try {

            String sql = "SELECT * FROM materias";

            Statement st = conexion.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id")
                        + " - "
                        + rs.getString("nombre")
                );
            }

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
}