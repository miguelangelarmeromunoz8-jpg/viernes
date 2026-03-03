package gui;

import javax.swing.*;
import java.awt.*;
import clases.ModeloDatos;

public class VentanaRegistro extends JFrame {

    public VentanaRegistro(ModeloDatos modelo) {

        setTitle("REGISTRO DE OPERACIONES");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setText(modelo.listarEstudiantes());

        JScrollPane scroll = new JScrollPane(area);
        add(scroll, BorderLayout.CENTER);
    }
}