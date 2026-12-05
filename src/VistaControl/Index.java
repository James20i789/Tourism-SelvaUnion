/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package VistaControl;

import java.util.NoSuchElementException;

/**
 * Punto de entrada del proyecto UnionSelva.
 *
 * @author James Rios
 */
public class Index {

    public static void main(String[] args) {
        try {
            new Menu().validar();
        } catch (NoSuchElementException e) {
            // Ocurre si se corta la entrada de la consola (Ctrl+Z / Ctrl+D)
            System.out.println("\nEntrada finalizada. Programa cerrado.");
        }
    }
}