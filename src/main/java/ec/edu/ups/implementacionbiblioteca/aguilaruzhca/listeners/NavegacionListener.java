/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.implementacionbiblioteca.aguilaruzhca.listeners;

import ec.edu.ups.implementacionbiblioteca.aguilaruzhca.ventanas.ConsultaVentana;
import ec.edu.ups.implementacionbiblioteca.aguilaruzhca.ventanas.DevolucionVentana;
import ec.edu.ups.implementacionbiblioteca.aguilaruzhca.ventanas.MenuBibliotecarioVentana;
import ec.edu.ups.implementacionbiblioteca.aguilaruzhca.ventanas.MenuUsuarioVentana;
import ec.edu.ups.implementacionbiblioteca.aguilaruzhca.ventanas.RegistroLibroVentana;
import ec.edu.ups.implementacionbiblioteca.aguilaruzhca.ventanas.RegistroPrestamoVentana;
import ec.edu.ups.implementacionbiblioteca.aguilaruzhca.ventanas.RegistroUsuarioVentana;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author DELL
 */
public class NavegacionListener implements ActionListener {

    @Override
    public void actionPerformed(ActionEvent e) {

        String accion = e.getActionCommand();

        switch (accion) {

            case "USUARIO":
                new MenuUsuarioVentana();
                break;

            case "BIBLIOTECARIO":
                new MenuBibliotecarioVentana();
                break;

            case "REGISTRAR_LIBRO":
                new RegistroLibroVentana();
                break;

            case "REGISTRAR_USUARIO":
                new RegistroUsuarioVentana();
                break;

            case "REGISTRAR_PRESTAMO":
                new RegistroPrestamoVentana();
                break;

            case "DEVOLUCION":
                new DevolucionVentana();
                break;

            case "CONSULTAS":
                new ConsultaVentana();
                break;
        }
    }
}