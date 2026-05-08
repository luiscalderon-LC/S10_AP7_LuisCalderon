package vallegrande.edu.pe.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class UsuarioView extends JFrame {

    public JTable tablaUsuarios;
    public DefaultTableModel modeloTabla;

    public JTextField txtNombre;
    public JTextField txtCorreo;
    public JTextField txtTelefono;

    public JButton btnAgregar;
    public JButton btnEliminar;

    public UsuarioView() {
        setTitle("LISTADO DE USUARIOS");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel titulo = new JLabel("LISTADO DE USUARIOS", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        add(titulo, BorderLayout.NORTH);

        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("Correo");
        modeloTabla.addColumn("Teléfono");

        tablaUsuarios = new JTable(modeloTabla);
        JScrollPane scroll = new JScrollPane(tablaUsuarios);
        add(scroll, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel();

        panelInferior.add(new JLabel("Nombre:"));
        txtNombre = new JTextField(10);
        panelInferior.add(txtNombre);

        panelInferior.add(new JLabel("Correo:"));
        txtCorreo = new JTextField(10);
        panelInferior.add(txtCorreo);

        panelInferior.add(new JLabel("Teléfono:"));
        txtTelefono = new JTextField(10);
        panelInferior.add(txtTelefono);

        btnAgregar = new JButton("Agregar");
        panelInferior.add(btnAgregar);

        btnEliminar = new JButton("Eliminar");
        panelInferior.add(btnEliminar);

        add(panelInferior, BorderLayout.SOUTH);
    }
}