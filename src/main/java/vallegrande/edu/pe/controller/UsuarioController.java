package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Usuario;
import vallegrande.edu.pe.model.UsuarioDAO;
import vallegrande.edu.pe.view.InicioView;
import vallegrande.edu.pe.view.UsuarioView;

import javax.swing.*;
import java.util.List;

public class UsuarioController {

    private UsuarioView view;
    private UsuarioDAO dao;

    public UsuarioController(UsuarioView view) {

        this.view = view;
        this.dao = new UsuarioDAO();

        cargarUsuarios();

        // BOTÓN AGREGAR
        this.view.btnAgregar.addActionListener(e -> agregarUsuario());

        // BOTÓN ELIMINAR
        this.view.btnEliminar.addActionListener(e -> eliminarUsuario());

        // BOTÓN REGRESAR
        this.view.btnRegresar.addActionListener(e -> regresarInicio());
    }

    private void cargarUsuarios() {

        view.modeloTabla.setRowCount(0);

        List<Usuario> lista = dao.listar();

        for (Usuario u : lista) {

            Object[] fila = {
                    u.getId(),
                    u.getNombre(),
                    u.getCorreo(),
                    u.getTelefono()
            };

            view.modeloTabla.addRow(fila);
        }
    }

    private void agregarUsuario() {

        String nombre = view.txtNombre.getText();
        String correo = view.txtCorreo.getText();
        String telefono = view.txtTelefono.getText();

        if (nombre.isEmpty() || correo.isEmpty() || telefono.isEmpty()) {

            JOptionPane.showMessageDialog(view, "Completa todos los campos");
            return;
        }

        Usuario usuario = new Usuario();

        usuario.setNombre(nombre);
        usuario.setCorreo(correo);
        usuario.setTelefono(telefono);

        dao.agregar(usuario);

        view.txtNombre.setText("");
        view.txtCorreo.setText("");
        view.txtTelefono.setText("");

        cargarUsuarios();

        JOptionPane.showMessageDialog(view, "Usuario agregado correctamente");
    }

    private void eliminarUsuario() {

        int fila = view.tablaUsuarios.getSelectedRow();

        if (fila == -1) {

            JOptionPane.showMessageDialog(view, "Selecciona un usuario");
            return;
        }

        int id = Integer.parseInt(
                view.modeloTabla.getValueAt(fila, 0).toString()
        );

        dao.eliminar(id);

        cargarUsuarios();

        JOptionPane.showMessageDialog(view, "Usuario eliminado correctamente");
    }

    // MÉTODO REGRESAR
    private void regresarInicio() {

        // CERRAR VENTANA ACTUAL
        view.dispose();

        // ABRIR VENTANA INICIO
        InicioView inicioView = new InicioView();

        new InicioController(inicioView);

        inicioView.setVisible(true);
    }
}