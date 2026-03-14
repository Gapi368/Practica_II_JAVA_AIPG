package org.upiiz;

import org.upiiz.Tienda.Controlador.TiendaControlador;
import org.upiiz.Tienda.Vista.TiendaVista;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        TiendaVista vista = new TiendaVista();
        new TiendaControlador(vista);
        vista.setVisible(true);
    }
}