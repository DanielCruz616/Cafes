/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cafes.observer;

/**
 *
 * @author Estudiantes
 */
public class Barista implements Observer{
    
    private String name;
    private int id;
    
    public Barista(String name, int id){
        this.name = name;
        this.id = id;
    }

    @Override
    public void update(String varietal, String notas, String origen, String nombre, double altura, double libras) {
        System.out.println("[¡Nuevo Lote que puede ser tuyo "+name+"!]"+"\n"
                            +"Nombre: "+nombre+"\n"
                            +"Varietal: "+varietal+"\n"
                            +"Notas: "+notas+"\n"
                            +"Origen: "+origen+"\n"
                            +"Altura: "+altura+"\n"
                            +"Libras: "+libras+"\n");
    }
    
}
