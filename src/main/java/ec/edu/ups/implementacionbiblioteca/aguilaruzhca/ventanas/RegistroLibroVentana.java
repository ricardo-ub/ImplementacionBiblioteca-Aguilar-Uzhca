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
public class RegistroLibroVentana extends Frame {

    public RegistroLibroVentana() {

        setTitle("Registro Libro");
        setSize(500, 400);

        Panel panel = new Panel(new GridLayout(5, 2));

        panel.add(new Label("ISBN"));
        panel.add(new TextField());

        panel.add(new Label("Titulo"));
        panel.add(new TextField());

        panel.add(new Label("Autor"));
        panel.add(new TextField());

        panel.add(new Label("Anio"));
        panel.add(new TextField());

        panel.add(new Label("Categoria"));
        panel.add(new TextField());

        add(panel);

        addWindowListener(new VentanaAdapter());

        setVisible(true);
    }
}
