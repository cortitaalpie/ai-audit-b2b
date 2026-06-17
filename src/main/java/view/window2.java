package view;

import dao.empresaDAO;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class window2 extends JPanel implements ActionListener {

    JFrame frame2 = new JFrame();
    JTextField textf1;
    JTextField textf2;
    JButton button;

    window2() {

        this.setLayout(new BorderLayout(10, 10));
        //this.setLocationRelativeTo(null);
        //this.getContentPane().setBackground(new Color(200,200,200));
        this.setBackground(new Color(200, 200, 200));

        JPanel panelcampos = new JPanel();
        panelcampos.setLayout(new GridLayout(2, 2, 10, 10));
        panelcampos.setBackground(new Color(200, 200, 200));

        JLabel label1 = new JLabel("Nombre de la Empresa:");
        label1.setForeground(Color.BLACK);
        panelcampos.add(label1);
        textf1 = new JTextField();
        textf1.setPreferredSize(new Dimension(240, 25));
        panelcampos.add(textf1);

        JLabel label2 = new JLabel("Nombre del Plan ('Premium', 'Gratis', 'Enterprise'):");
        label2.setForeground(Color.BLACK);
        panelcampos.add(label2);
        textf2 = new JTextField();
        textf2.setPreferredSize(new Dimension(240, 25));
        panelcampos.add(textf2);

        button = new JButton("Registrar");
        button.addActionListener(this);

        this.add(panelcampos, BorderLayout.CENTER);
        this.add(button, BorderLayout.SOUTH);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == button) {

            String nombre = textf1.getText().trim();
            String plan = textf2.getText().trim();

            //

            empresaDAO dao = new empresaDAO();
            boolean exito = dao.registrarempresa(nombre, plan);

            if (exito) {
                // Si la base de datos guardó la fila, le avisamos al usuario con un Pop-up amigable
                JOptionPane.showMessageDialog(this,
                        "¡Empresa '" + nombre + "' registrada con éxito en MySQL!",
                        "SaaS Registro",
                        JOptionPane.INFORMATION_MESSAGE);

                // Limpiamos el cuadro de texto para el próximo ingreso
                textf1.setText("");
            } else {

                JOptionPane.showMessageDialog(this,
                        "Error interno: No se pudo guardar en la base de datos.",
                        "Error de Conectividad",
                        JOptionPane.ERROR_MESSAGE);
            }
        //
        if (nombre.isEmpty() || plan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Campos Incompletos", "Complete todo", JOptionPane.WARNING_MESSAGE);
            return;
        }
    }
}
}
