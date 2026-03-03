package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import clases.Procesos;
import clases.ModeloDatos;
import entidades.Estudiante;
import java.text.DecimalFormat;

public class VentanaPromedio extends JFrame implements ActionListener {

    private JTextField txtNombre, txtMateria, txtNota1, txtNota2, txtNota3;
    private JLabel lblResultado;
    private JButton btnCalcular, btnLimpiar;

    private Procesos misProcesos;
    private ModeloDatos miModelo;
    private DecimalFormat df = new DecimalFormat("#.00");

    public VentanaPromedio(ModeloDatos modelo) {

        misProcesos = new Procesos();
        miModelo = modelo;

        setTitle("Sistema Control de Notas");
        setSize(650, 400);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        iniciarComponentes();
    }

    private void iniciarComponentes() {

        JLabel lblTitulo = new JLabel("SISTEMA CONTROL DE NOTAS");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitulo.setBounds(170, 20, 400, 30);
        add(lblTitulo);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(50, 80, 80, 25);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(130, 80, 150, 25);
        add(txtNombre);

        JLabel lblMateria = new JLabel("Materia:");
        lblMateria.setBounds(320, 80, 80, 25);
        add(lblMateria);

        txtMateria = new JTextField();
        txtMateria.setBounds(390, 80, 150, 25);
        add(txtMateria);

        JLabel lblNota1 = new JLabel("Nota 1:");
        lblNota1.setBounds(50, 120, 80, 25);
        add(lblNota1);

        txtNota1 = new JTextField();
        txtNota1.setBounds(130, 120, 100, 25);
        add(txtNota1);

        JLabel lblNota2 = new JLabel("Nota 2:");
        lblNota2.setBounds(250, 120, 80, 25);
        add(lblNota2);

        txtNota2 = new JTextField();
        txtNota2.setBounds(320, 120, 100, 25);
        add(txtNota2);

        JLabel lblNota3 = new JLabel("Nota 3:");
        lblNota3.setBounds(440, 120, 80, 25);
        add(lblNota3);

        txtNota3 = new JTextField();
        txtNota3.setBounds(510, 120, 80, 25);
        add(txtNota3);

        lblResultado = new JLabel("Resultado:");
        lblResultado.setBounds(50, 170, 550, 25);
        add(lblResultado);

        btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(180, 230, 120, 35);
        add(btnCalcular);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(330, 230, 120, 35);
        add(btnLimpiar);

        btnCalcular.addActionListener(this);
        btnLimpiar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnCalcular) {
            calcular();
        }

        if (e.getSource() == btnLimpiar) {
            limpiar();
        }
    }

    private void calcular() {

        try {

            Estudiante est = new Estudiante();
            est.setNombre(txtNombre.getText());
            est.setMateria(txtMateria.getText());
            est.setNota1(Double.parseDouble(txtNota1.getText()));
            est.setNota2(Double.parseDouble(txtNota2.getText()));
            est.setNota3(Double.parseDouble(txtNota3.getText()));

            double promedio = misProcesos.calcularPromedio(est);

            if (promedio != -1) {

                miModelo.registrarEstudiante(est);

                if (promedio < 3.5) {
                    lblResultado.setText("REPROBADO - Promedio: " + df.format(promedio));
                    lblResultado.setForeground(Color.RED);
                } else {
                    lblResultado.setText("APROBADO - Promedio: " + df.format(promedio));
                    lblResultado.setForeground(new Color(0, 128, 0));
                }

            } else {
                lblResultado.setText("Notas inválidas (0 - 5)");
                lblResultado.setForeground(Color.RED);
            }

        } catch (Exception ex) {
            lblResultado.setText("Ingrese solo números válidos");
            lblResultado.setForeground(Color.RED);
        }
    }

    private void limpiar() {
        txtNombre.setText("");
        txtMateria.setText("");
        txtNota1.setText("");
        txtNota2.setText("");
        txtNota3.setText("");
        lblResultado.setText("Resultado:");
        lblResultado.setForeground(Color.BLACK);
    }
}