package view;

import javax.swing.*;
import java.awt.*;

public class panelizquierdo extends JPanel {

    public panelizquierdo(){

        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setBackground(Color.LIGHT_GRAY);

        JButton btnconfig = new JButton("configurar");
        JButton btnver = new JButton("ver");
        JButton btnyo = new JButton("lol");

        btnconfig.setAlignmentX(JButton.CENTER_ALIGNMENT);
        btnver.setAlignmentX(JButton.CENTER_ALIGNMENT);
        btnyo.setAlignmentX(JButton.CENTER_ALIGNMENT);

        this.add(Box.createVerticalStrut(30));

        this.add(btnconfig);
        this.add(Box.createVerticalStrut(30));

        this.add(btnver);
        this.add(Box.createVerticalStrut(30));

        this.add(btnyo);
        this.add(Box.createVerticalStrut(30));

    }
}
