/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.implementacionbiblioteca.aguilaruzhca.ventanas;

import ec.edu.ups.implementacionbiblioteca.aguilaruzhca.adapters.VentanaAdapter;
import ec.edu.ups.implementacionbiblioteca.aguilaruzhca.listeners.NavegacionListener;
import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.Panel;
import java.awt.TextField;

/**
 *
 * @author DELL
 */
public class LoginVentana extends Frame {

    public LoginVentana() {

        setTitle("Sistema Biblioteca");
        setSize(500, 300);
        setLayout(new BorderLayout());

        Label titulo = new Label("SISTEMA DE BIBLIOTECA", Label.CENTER);

        Panel panelCentro = new Panel(new GridLayout(4, 1));

        Label usuario = new Label("Usuario:");
        TextField campoUsuario = new TextField();

        Label clave = new Label("Clave:");
        TextField campoClave = new TextField();

        panelCentro.add(usuario);
        panelCentro.add(campoUsuario);
        panelCentro.add(clave);
        panelCentro.add(campoClave);

        Panel panelBotones = new Panel(new FlowLayout());

        Button botonUsuario = new Button("Ingresar Usuario");
        botonUsuario.setActionCommand("USUARIO");

        Button botonBibliotecario = new Button("Ingresar Bibliotecario");
        botonBibliotecario.setActionCommand("BIBLIOTECARIO");

        NavegacionListener listener = new NavegacionListener();

        botonUsuario.addActionListener(listener);
        botonBibliotecario.addActionListener(listener);

        panelBotones.add(botonUsuario);
        panelBotones.add(botonBibliotecario);

        add(titulo, BorderLayout.NORTH);
        add(panelCentro, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        addWindowListener(new VentanaAdapter());

        setVisible(true);
    }
}
