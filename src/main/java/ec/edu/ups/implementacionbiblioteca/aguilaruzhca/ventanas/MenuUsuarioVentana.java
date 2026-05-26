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
public class MenuUsuarioVentana extends Frame {

    public MenuUsuarioVentana() {

        setTitle("Menu Usuario");
        setSize(400, 300);

        Panel panel = new Panel(new GridLayout(4, 1));

        Button verLibros = new Button("Ver Libros");

        Button solicitar = new Button("Solicitar Libro");
        solicitar.setActionCommand("REGISTRAR_PRESTAMO");

        Button prestamos = new Button("Mis Prestamos");
        prestamos.setActionCommand("CONSULTAS");

        Button devolver = new Button("Devolver Libro");
        devolver.setActionCommand("DEVOLUCION");

        NavegacionListener listener = new NavegacionListener();

        solicitar.addActionListener(listener);
        prestamos.addActionListener(listener);
        devolver.addActionListener(listener);

        panel.add(verLibros);
        panel.add(solicitar);
        panel.add(prestamos);
        panel.add(devolver);

        add(panel);

        addWindowListener(new VentanaAdapter());

        setVisible(true);
    }
}
