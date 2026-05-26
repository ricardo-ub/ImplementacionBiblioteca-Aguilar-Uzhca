/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.implementacionbiblioteca.aguilaruzhca.ventanas;

import ec.edu.ups.implementacionbiblioteca.aguilaruzhca.adapters.VentanaAdapter;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.Panel;
import java.awt.TextField;

/**
 *
 * @author DELL
 */
public class RegistroPrestamoVentana extends Frame {

    public RegistroPrestamoVentana() {

        setTitle("Registro Prestamo");
        setSize(500, 350);

        Panel panel = new Panel(new GridLayout(4, 2));

        panel.add(new Label("Usuario"));
        panel.add(new TextField());

        panel.add(new Label("Libro"));
        panel.add(new TextField());

        panel.add(new Label("Fecha Prestamo"));
        panel.add(new TextField());

        panel.add(new Label("Fecha Devolucion"));
        panel.add(new TextField());

        add(panel);

        addWindowListener(new VentanaAdapter());

        setVisible(true);
    }
}