package view;

import javax.swing.*;
import java.awt.*;

public class myframe extends JFrame {

    myframe(){

        this.setTitle("corpo");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setSize(800,600);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
        this.setLayout(new BorderLayout());

        ImageIcon image = new ImageIcon("stiff.png");
        this.setIconImage(image.getImage());
        this.getContentPane().setBackground(new Color(10,100,56));
    }
}
