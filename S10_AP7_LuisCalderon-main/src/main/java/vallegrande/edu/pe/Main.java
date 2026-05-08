package vallegrande.edu.pe;

import vallegrande.edu.pe.controller.UsuarioController;
import vallegrande.edu.pe.view.UsuarioView;

public class Main {

    public static void main(String[] args) {
        UsuarioView usuarioView = new UsuarioView();
        new UsuarioController(usuarioView);
        usuarioView.setVisible(true);
    }
}