/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ej19;

/**
 *
 * @author Alberto Navarro Perez
 */
public class Empleado {

    //Atributos
    private String nombre;
    private int horas;
    private double tarifa;

    //Constructores
    //Constructor por defecto
    public Empleado() {
        this.nombre = "";
        this.horas = 0;
        this.tarifa = 0;
    }

    //Constructor parametrizado
    public Empleado(String nombre, int horas, double tarifa) {
        this.nombre = nombre;
        this.horas = horas;
        this.tarifa = tarifa;
    }

    //Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public double getTarifa() {
        return tarifa;
    }

    public void setTarifa(double tarifa) {
        this.tarifa = tarifa;
    }
    
    //Mostrar empleado
    public void mostrarEmpleado() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Horas trabajadas: " +horas);
        System.out.println("Tarifa por hora: " + tarifa + " euros.");
    }
    
    //toString
    @Override
    public String toString() {
        return "Empleado [Nombre=" + nombre + ", Horas=" + horas + ", Tarifa=" + tarifa + " €/h]";
    }
}
