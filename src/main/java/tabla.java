import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.concurrent.BrokenBarrierException;

public class tabla extends JPanel implements ActionListener {

    JButton boton, boton2, botoncarga;
    int id = 0;
    DefaultTableModel modelo;


    tabla() {

        this.setLayout(new BorderLayout());

        String[] columnas = {"ID", "Operacion IA", "Tokens", "Estatus"};
        modelo = new DefaultTableModel(columnas, 0);
        JTable tabla1 = new JTable(modelo);

        JScrollPane panel = new JScrollPane(tabla1);

        this.add(panel, BorderLayout.CENTER);

        boton = new JButton("agregar");
        boton.addActionListener(this);

        boton2 = new JButton("borrar");
        boton2.addActionListener(this);

        botoncarga = new JButton("Simular carga");
        botoncarga.addActionListener(this);

        JPanel panelbotones = new JPanel();
        panelbotones.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 0));
        panelbotones.add(boton);
        panelbotones.add(boton2);
        panelbotones.add(botoncarga);
        this.add(panelbotones, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == boton) {
            id++;
            int idactual = id;
            int tokens = (int) (Math.random() * 800) + (100);
            Object[] nuevafila = {id, "Empresa tu madre" + idactual, tokens, "que"};
            modelo.addRow(nuevafila);
        }

        if (e.getSource() == boton2){
            modelo.setRowCount(0);
            id = 0;
        }

        if (e.getSource() == botoncarga){

            for(int i = 0; i < 5; i++){
                id++;
                int idactual = id;
                int tokens = (int) (Math.random() * 800) + (100);
                Object[] nuevafila = {id, "Empresa tu madre" + idactual, tokens, "que"};
                modelo.addRow(nuevafila);
            }
        }
    }
}
