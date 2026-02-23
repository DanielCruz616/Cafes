/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cafes.subject;
import java.util.ArrayList;
import java.util.List;
import cafes.observer.Observer;
/**
 *
 * @author Estudiantes
 */
public class Cooperativa implements Subject{
    
    private List<Observer> observers;
    public String varietal;
    public String notas;
    public String origen;
    public String nombre;
    public double altura;
    public double libras;
    
    public Cooperativa(){
        observers = new ArrayList<>();
    }
    
    @Override
    public void registerObserver(Observer O) {
        observers.add(O);
    }

    @Override
    public void removeObserver(Observer O) {
        observers.remove(O);
    }

    @Override
    public void notifyObserver() {
        for(Observer o: observers){
            o.update(varietal,notas,origen,nombre,altura,libras);
        }
    }
    
    public void nuevoLote(String nom, String var, String not, String orig, double alt, double lib){
        this.varietal = var;
        this.notas = not;
        this.origen = orig;
        this.nombre = nom;
        this.altura = alt;
        this.libras = lib;
        notifyObserver();
    }
}
