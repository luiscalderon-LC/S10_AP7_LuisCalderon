package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.view.InicioView;
import vallegrande.edu.pe.view.VentaView;

public class VentaController {

    private VentaView view;

    public VentaController(VentaView view) {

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