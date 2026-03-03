package gui;

import javax.swing.*;
import java.awt.*;

public class VentanaBienvenido extends JFrame {

    public VentanaBienvenido() {

        setTitle("Bienvenido");
        setSize(400, 250);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        JLabel mensaje = new JLabel(
                "<html><center>BIENVENIDO<br><br>Código creado por Miguel</center></html>",
                SwingConstants.CENTER);

        mensaje.setFont(new Font("Arial", Font.BOLD, 18));
        mensaje.setForeground(new Color(0, 102, 204));

        add(mensaje, BorderLayout.CENTER);
    }
}