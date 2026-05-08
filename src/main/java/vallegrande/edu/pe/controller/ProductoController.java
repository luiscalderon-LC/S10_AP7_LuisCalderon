package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.view.InicioView;
import vallegrande.edu.pe.view.ProductoView;

public class ProductoController {

    private ProductoView view;

    public ProductoController(ProductoView view) {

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