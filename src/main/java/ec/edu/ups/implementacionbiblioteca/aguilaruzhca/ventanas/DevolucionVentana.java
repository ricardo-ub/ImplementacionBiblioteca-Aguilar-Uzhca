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
public class DevolucionVentana extends Frame {

    public DevolucionVentana() {

        setTitle("Devolucion");
        setSize(400, 250);

        Panel panel = new Panel(new GridLayout(2, 2));

        panel.add(new Label("ID Prestamo"));
        panel.add(new TextField());

        panel.add(new Label("Libro"));
        panel.add(new TextField());

        add(panel);

        addWindowListener(new VentanaAdapter());

        setVisible(true);
    }
}