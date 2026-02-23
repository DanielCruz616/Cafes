/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cafes;

import cafes.subject.*;
import cafes.observer.*;



public class Cafes {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Cooperativa coop = new Cooperativa();
        Barista pedro = new Barista("Pedro Sanchez", 100020);
        Barista maria = new Barista("Maria Huerfano", 2003648);
        Barista daniel = new Barista("Daniel Cruz", 9523005);
        
        
        coop.registerObserver(pedro);
        coop.registerObserver(maria);
        coop.registerObserver(daniel);
        
        // Nombre, Varietal, Notas, Origen, Altura, Libras
        coop.nuevoLote("Orquidea Gigante","Tabi","Este Tabi tiene notas de frutos rojos con caramelo", "Huila", 1.256, 50);
       
        coop.removeObserver(pedro);
        
        coop.nuevoLote("Madam","Geisha","Este Geisha tiene notas de acidez alta", "Quindio", 1.52, 30);
    }
    
}
