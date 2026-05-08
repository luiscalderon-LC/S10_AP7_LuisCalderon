package vallegrande.edu.pe.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class UsuarioView extends JFrame {

    public JTextField txtNombre;
    public JTextField txtCorreo;
    public JTextField txtTelefono;

    public JButton btnAgregar;
    public JButton btnEliminar;
    public JButton btnRegresar;

    public JTable tablaUsuarios;
    public DefaultTableModel modeloTabla;

    public UsuarioView() {

        setTitle("Gestión de Usuarios");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // =========================
        // PANEL FORMULARIO
        // =========================
        JPanel panelFormulario = new JPanel(new GridLayout(3, 2));

        panelFormulario.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Correo:"));
        txtCorreo = new JTextField();
        panelFormulario.add(txtCorreo);

        panelFormulario.add(new JLabel("Teléfono:"));
        txtTelefono = new JTextField();
        panelFormulario.add(txtTelefono);

        panel.add(panelFormulario, BorderLayout.NORTH);

        // =========================
        // TABLA
        // =========================
        modeloTabla = new DefaultTableModel();

        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("Correo");
        modeloTabla.addColumn("Teléfono");

        tablaUsuarios = new JTable(modeloTabla);

        JScrollPane scroll = new JScrollPane(tablaUsuarios);

        panel.add(scroll, BorderLayout.CENTER);

        // =========================
        // PANEL BOTONES
        // =========================
        JPanel panelBotones = new JPanel();

        btnAgregar = new JButton("Agregar");
        btnEliminar = new JButton("Eliminar");
        btnRegresar = new JButton("Regresar");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnRegresar);

        panel.add(panelBotones, BorderLayout.SOUTH);

        // =========================
        // AGREGAR PANEL PRINCIPAL
        // =========================
        add(panel);
    }
}