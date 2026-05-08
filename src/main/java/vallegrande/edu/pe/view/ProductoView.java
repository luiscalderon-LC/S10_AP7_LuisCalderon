package vallegrande.edu.pe.view;

import javax.swing.*;
import java.awt.*;

public class ProductoView extends JFrame {

    public JButton btnRegresar;

    public ProductoView() {

        setTitle("MÓDULO PRODUCTOS");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        JLabel titulo = new JLabel("MÓDULO PRODUCTOS", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));

        add(titulo, BorderLayout.NORTH);

        JTextArea area = new JTextArea(
                "Aquí irá el CRUD de Productos"
        );

        add(area, BorderLayout.CENTER);

        JPanel panel = new JPanel();

        btnRegresar = new JButton("Regresar");

        panel.add(btnRegresar);

        add(panel, BorderLayout.SOUTH);
    }
}