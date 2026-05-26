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
public class RegistroUsuarioVentana extends Frame {

    public RegistroUsuarioVentana() {

        setTitle("Registro Usuario");
        setSize(400, 300);

        Panel panel = new Panel(new GridLayout(3, 2));

        panel.add(new Label("Nombre"));
        panel.add(new TextField());

        panel.add(new Label("Correo"));
        panel.add(new TextField());

        panel.add(new Label("Cedula"));
        panel.add(new TextField());

        add(panel);

        addWindowListener(new VentanaAdapter());

        setVisible(true);
    }
}
