/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ej24;

/**
 *
 * @author Alberto Navarro Perez
 */
public class Producto {

    //Atributos
    private String fechaCaducidad;
    private int numeroLote;

    //Constructores
    //Por defecto
    public Producto() {
        this.fechaCaducidad = "";
        this.numeroLote = 0;
    }

    //Parametrizado
    public Producto(String fechaCaducidad, int numeroLote) {
        this.fechaCaducidad = fechaCaducidad;
        this.numeroLote = numeroLote;
    }

    // Getters y Setters
    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(String fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    public int getNumeroLote() {
        return numeroLote;
    }

    public void setNumeroLote(int numeroLote) {
        this.numeroLote = numeroLote;
    }

    //Metodo para mostrar la informacion
    public void mostrarInformacion() {
        System.out.println("Fecha de caducidad: " + this.fechaCaducidad);
        System.out.println("Numero de lote: " + this.numeroLote);
    }

    //Metodo toString
    @Override
    public String toString() {
        return "Producto [Caducidad=" + fechaCaducidad + ", Lote=" + numeroLote + "]";
    }
}
