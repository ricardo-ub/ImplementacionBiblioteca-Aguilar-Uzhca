/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.implementacionbiblioteca.aguilaruzhca.ventanas;

import ec.edu.ups.implementacionbiblioteca.aguilaruzhca.adapters.VentanaAdapter;
import ec.edu.ups.implementacionbiblioteca.aguilaruzhca.listeners.NavegacionListener;
import java.awt.Button;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Panel;

/**
 *
 * @author DELL
 */
public class MenuBibliotecarioVentana extends Frame {

    public MenuBibliotecarioVentana() {

        setTitle("Menu Bibliotecario");
        setSize(500, 400);

        Panel panel = new Panel(new GridLayout(5, 1));

        Button libro = new Button("Registrar Libro");
        libro.setActionCommand("REGISTRAR_LIBRO");

        Button usuario = new Button("Registrar Usuario");
        usuario.setActionCommand("REGISTRAR_USUARIO");

        Button prestamo = new Button("Registrar Prestamo");
        prestamo.setActionCommand("REGISTRAR_PRESTAMO");

        Button devolucion = new Button("Registrar Devolucion");
        devolucion.setActionCommand("DEVOLUCION");

        NavegacionListener listener = new NavegacionListener();

        libro.addActionListener(listener);
        usuario.addActionListener(listener);
        prestamo.addActionListener(listener);
        devolucion.addActionListener(listener);

        panel.add(libro);
        panel.add(usuario);
        panel.add(prestamo);
        panel.add(devolucion);

        add(panel);

        addWindowListener(new VentanaAdapter());

        setVisible(true);
    }
}