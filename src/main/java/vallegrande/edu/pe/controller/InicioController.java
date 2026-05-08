package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.view.*;

public class InicioController {

    private InicioView view;

    public InicioController(InicioView view) {

        this.view = view;

        // BOTÓN USUARIOS
        this.view.btnUsuarios.addActionListener(e -> abrirUsuarios());

        // BOTÓN PRODUCTOS
        this.view.btnProductos.addActionListener(e -> abrirProductos());

        // BOTÓN VENTAS
        this.view.btnVentas.addActionListener(e -> abrirVentas());

        // BOTÓN CURSOS
        this.view.btnCursos.addActionListener(e -> abrirCursos());
    }

    // USUARIOS
    private void abrirUsuarios() {

        UsuarioView usuarioView = new UsuarioView();

        new UsuarioController(usuarioView);

        usuarioView.setVisible(true);

        view.dispose();
    }

    // PRODUCTOS
    private void abrirProductos() {

        ProductoView productoView = new ProductoView();

        new ProductoController(productoView);

        productoView.setVisible(true);

        view.dispose();
    }

    // VENTAS
    private void abrirVentas() {

        VentaView ventaView = new VentaView();

        new VentaController(ventaView);

        ventaView.setVisible(true);

        view.dispose();
    }

    // CURSOS
    private void abrirCursos() {

        CursoView cursoView = new CursoView();

        new CursoController(cursoView);

        cursoView.setVisible(true);

        view.dispose();
    }
}