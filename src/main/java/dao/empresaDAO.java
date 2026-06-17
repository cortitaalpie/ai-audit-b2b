package dao;

import config.conexionDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class empresaDAO {

    public boolean registrarempresa(String nombre, String plan){

        String sql = "INSERT INTO empresa (nombre_empresa, plan_suscripcion) VALUES (?, ?);";

        Connection con  = conexionDB.getConexion();


        try(PreparedStatement ps = con.prepareStatement(sql)){

            ps.setString(1, nombre);
            ps.setString(2, plan);

            int filasafectadas = ps.executeUpdate();

            return filasafectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al intentar insertar la empresa en SQL: " + e.getMessage());
            return false;
        }
    }
}
