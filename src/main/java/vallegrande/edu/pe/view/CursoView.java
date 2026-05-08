package vallegrande.edu.pe.view;

import javax.swing.*;
import java.awt.*;

public class CursoView extends JFrame {

    public JButton btnRegresar;

    public CursoView() {

        setTitle("MÓDULO CURSOS");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        JLabel titulo = new JLabel("MÓDULO CURSOS", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));

        add(titulo, BorderLayout.NORTH);

        JTextArea area = new JTextArea(
                "Aquí irá el CRUD de Cursos"
        );

        add(area, BorderLayout.CENTER);

        JPanel panel = new JPanel();

        btnRegresar = new JButton("Regresar");

        panel.add(btnRegresar);

        add(panel, BorderLayout.SOUTH);
    }
}