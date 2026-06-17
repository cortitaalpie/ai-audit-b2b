import javax.swing.*;
import java.awt.*;
import java.sql.Connection;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLaf;

public class main {

    public static void main(String[] args) {

        Connection conexion = conexionDB.getConexion();

        FlatDarkLaf.setup();
        myframe frame = new myframe();
        panelizquierdo panel2 = new panelizquierdo();
        window2 pantall2 = new window2();
        tabla Tabla = new tabla();

        frame.setLayout(new BorderLayout());

        frame.add(pantall2, BorderLayout.NORTH);
        frame.add(Tabla, BorderLayout.CENTER);
        frame.add(panel2, BorderLayout.WEST);

        frame.setVisible(true);
    }
}
