package model;

import config.conexionDB;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class preubalectura {
    public static void main(String[] args) {

        // 1. Definimos la consulta de selección para tu view.tabla del lunes
        String sql = "SELECT id, operacion_ia, tokens_consumidos, estatus FROM auditoria_ia;";

        // 2. Pedimos la conexión activa a tu clase Singleton del martes
        Connection con = conexionDB.getConexion();

        System.out.println("Iniciando lectura de datos desde MySQL...");

        // 3. Abrimos el try-with-resources para asegurar que el Statement y el ResultSet se cierren solos
        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) { // <- ¡Aquí usamos executeQuery!

            // ==========================================
            // TU DESAFÍO COMIENZA AQUÍ:
            // ==========================================
            // Aquí debes armar tu bucle 'while' utilizando el método '.next()' del objeto 'rs'.
            // Adentro del bucle, declara variables locales para capturar las columnas:
            // Ejemplo: int id = rs.getInt("id");
            // Luego, usa un System.out.println() para imprimir la fila con un formato lindo.

            while (rs.next()){
                int id = rs.getInt("id");
                String estatus = rs.getString("estatus");
                int tokens = rs.getInt("tokens_consumidos");
                String operacion = rs.getString("operacion_ia");

                System.out.println("============");
                System.out.println("\nid: " + id);
                System.out.println("\nEstatus: " + estatus);
                System.out.println("\nTokens: " + tokens);
                System.out.println("\n-Operacion IA: " + operacion);
                System.out.println("===========");
            }

        } catch (SQLException e) {
            System.out.println("Error al intentar leer de la base de datos: " + e.getMessage());
        }
    }
}