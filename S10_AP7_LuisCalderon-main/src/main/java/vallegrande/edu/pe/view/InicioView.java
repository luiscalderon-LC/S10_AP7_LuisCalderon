package vallegrande.edu.pe.view;

import javax.swing.*;
import java.awt.*;

public class InicioView extends JFrame {

    public JButton btnUsuarios;

    public InicioView() {
        setTitle("Sistema Agromercado Ica");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel titulo = new JLabel("Agromercado Pallar Solar Iqueño", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));

        btnUsuarios = new JButton("Ver socios");

        setLayout(new BorderLayout());
        add(titulo, BorderLayout.CENTER);
        add(btnUsuarios, BorderLayout.SOUTH);
    }
}