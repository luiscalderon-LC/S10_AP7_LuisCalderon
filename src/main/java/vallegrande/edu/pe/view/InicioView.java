package vallegrande.edu.pe.view;

import javax.swing.*;
import java.awt.*;

public class InicioView extends JFrame {

    public JButton btnUsuarios;
    public JButton btnProductos;
    public JButton btnVentas;
    public JButton btnCursos;

    public InicioView() {

        setTitle("Sistema MVC");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // PANEL PRINCIPAL
        JPanel panel = new JPanel();
        panel.setLayout(null);

        // TÍTULO
        JLabel titulo = new JLabel("SISTEMA DE GESTIÓN MVC");
        titulo.setBounds(140, 20, 250, 20);
        titulo.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(titulo);

        // BIENVENIDA
        JLabel bienvenida = new JLabel("Bienvenido al sistema desarrollado con");
        bienvenida.setBounds(110, 50, 300, 20);
        panel.add(bienvenida);

        JLabel descripcion = new JLabel("Java Swing y arquitectura MVC");
        descripcion.setBounds(140, 70, 250, 20);
        panel.add(descripcion);

        // TEXTO
        JLabel texto = new JLabel("Seleccione un módulo para continuar:");
        texto.setBounds(110, 100, 300, 20);
        panel.add(texto);

        // BOTÓN USUARIOS
        btnUsuarios = new JButton("Usuarios");
        btnUsuarios.setBounds(90, 140, 120, 35);
        panel.add(btnUsuarios);

        // BOTÓN PRODUCTOS
        btnProductos = new JButton("Productos");
        btnProductos.setBounds(250, 140, 120, 35);
        panel.add(btnProductos);

        // BOTÓN VENTAS
        btnVentas = new JButton("Ventas");
        btnVentas.setBounds(90, 200, 120, 35);
        panel.add(btnVentas);

        // BOTÓN CURSOS
        btnCursos = new JButton("Cursos");
        btnCursos.setBounds(250, 200, 120, 35);
        panel.add(btnCursos);

        // PIE
        JLabel pie = new JLabel("Equipo 3 - POO MVC");
        pie.setBounds(180, 270, 150, 20);
        panel.add(pie);

        add(panel);
    }
}