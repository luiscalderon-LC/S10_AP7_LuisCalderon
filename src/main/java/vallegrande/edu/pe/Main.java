package vallegrande.edu.pe;

import vallegrande.edu.pe.controller.InicioController;
import vallegrande.edu.pe.view.InicioView;

public class Main {

    public static void main(String[] args) {

        InicioView inicioView = new InicioView();

        new InicioController(inicioView);

        inicioView.setVisible(true);
    }
}