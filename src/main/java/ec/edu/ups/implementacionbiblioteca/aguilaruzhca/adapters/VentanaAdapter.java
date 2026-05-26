/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.implementacionbiblioteca.aguilaruzhca.adapters;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 *
 * @author DELL
 */
public class VentanaAdapter extends WindowAdapter {

    @Override
    public void windowClosing(WindowEvent e) {
        e.getWindow().dispose();
    }
}