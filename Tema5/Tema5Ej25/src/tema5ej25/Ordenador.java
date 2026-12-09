/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ej25;

/**
 *
 * @author Alberto Navarro Perez
 */
public class Ordenador {

    //Atributos
    private int ram;
    private int discoDuro;
    private String modeloProcesador;
    private String modeloGrafica;
    private double precio;

    //Constructores
    //Por defecto
    public Ordenador() {
        this.ram = 0;
        this.discoDuro = 0;
        this.modeloProcesador = "";
        this.modeloGrafica = "";
        this.precio = 0;
    }

    //Parametrizado
    public Ordenador(int ram, int discoDuro, String modeloProcesador, String modeloGrafica, double precio) {
        this.ram = ram;
        this.discoDuro = discoDuro;
        this.modeloProcesador = modeloProcesador;
        this.modeloGrafica = modeloGrafica;
        this.precio = precio;
    }
    
    //Getters y setters
    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public int getDiscoDuro() {
        return discoDuro;
    }

    public void setDiscoDuro(int discoDuro) {
        this.discoDuro = discoDuro;
    }

    public String getModeloProcesador() {
        return modeloProcesador;
    }

    public void setModeloProcesador(String modeloProcesador) {
        this.modeloProcesador = modeloProcesador;
    }

    public String getModeloGrafica() {
        return modeloGrafica;
    }

    public void setModeloGrafica(String modeloGrafica) {
        this.modeloGrafica = modeloGrafica;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    // Metodo para mostrar los datos comunes del ordenador
    public void mostrarOrdenador() {
        System.out.println("Memoria RAM: " + this.ram + " GB");
        System.out.println("Capacidad disco duro: " + this.discoDuro + " GB");
        System.out.println("Procesador: " + this.modeloProcesador);
        System.out.println("Tarjeta grafica: " + this.modeloGrafica);
        System.out.println("Precio: " + this.precio + " euros");
    }
    
    // Metodo toString()
    @Override
    public String toString() {
        return "Ordenador [RAM=" + ram + "GB, Disco=" + discoDuro + "GB, CPU="
                + modeloProcesador + ", GPU=" + modeloGrafica + ", Precio=" + precio + " euros]";
    }

}
