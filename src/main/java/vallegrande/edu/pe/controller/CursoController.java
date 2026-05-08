package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.view.CursoView;
import vallegrande.edu.pe.view.InicioView;

public class CursoController {

    private CursoView view;

    public CursoController(CursoView view) {

        this.view = view;

        this.view.btnRegresar.addActionListener(e -> regresarInicio());
    }

    private void regresarInicio() {

        view.dispose();

        InicioView inicioView = new InicioView();

        new InicioController(inicioView);

        inicioView.setVisible(true);
    }
}