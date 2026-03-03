package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import clases.ModeloDatos;

public class VentanaMenu extends JFrame implements ActionListener {

    private JButton btnSistema, btnRegistro, btnBienvenido;
    private ModeloDatos modeloCompartido;

    public VentanaMenu() {

        modeloCompartido = new ModeloDatos();

        setTitle("MENÚ PRINCIPAL");
        setSize(400, 300);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel titulo = new JLabel("MENÚ PRINCIPAL");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setBounds(110, 30, 250, 30);
        add(titulo);

        btnSistema = new JButton("Sistema de Notas");
        btnSistema.setBounds(100, 90, 200, 35);
        add(btnSistema);

        btnRegistro = new JButton("Ver Registro");
        btnRegistro.setBounds(100, 140, 200, 35);
        add(btnRegistro);

        btnBienvenido = new JButton("Bienvenido");
        btnBienvenido.setBounds(100, 190, 200, 35);
        add(btnBienvenido);

        btnSistema.addActionListener(this);
        btnRegistro.addActionListener(this);
        btnBienvenido.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnSistema) {
            new VentanaPromedio(modeloCompartido).setVisible(true);
        }

        if (e.getSource() == btnRegistro) {
            new VentanaRegistro(modeloCompartido).setVisible(true);
        }

        if (e.getSource() == btnBienvenido) {
            new VentanaBienvenido().setVisible(true);
        }
    }
}