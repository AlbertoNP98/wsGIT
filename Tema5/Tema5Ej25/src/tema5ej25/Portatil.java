/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ej25;

/**
 *
 * @author Alberto Navarro Perez
 */
public class Portatil extends Ordenador {//Pongo la herencia
    //Atributos propios
    private String marca;
    private double tamanioPantalla;
    private double peso;

    //Constructores
    //Por defecto
    public Portatil() {
        super();
        this.marca = "";
        this.tamanioPantalla = 0.0;
        this.peso = 0.0;
    }
    
    //Parametrizado
    public Portatil(String marca, double tamanoPantalla, double peso, int ram, int discoDuro, String modeloProcesador, String modeloGrafica, double precio) {
        super(ram, discoDuro, modeloProcesador, modeloGrafica, precio);
        this.marca = marca;
        this.tamanioPantalla = tamanoPantalla;
        this.peso = peso;
    }
    
    //Getters y Setters
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getTamanoPantalla() {
        return tamanioPantalla;
    }

    public void setTamanoPantalla(double tamanoPantalla) {
        this.tamanioPantalla = tamanoPantalla;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }
    
    // Sobrescribe mostrarOrdenador() reutilizando primero la parte de la superclase
    @Override
    public void mostrarOrdenador() {
        super.mostrarOrdenador();
        System.out.println("Marca: " + this.marca);
        System.out.println("Tamano de pantalla: " + this.tamanioPantalla + " pulgadas");
        System.out.println("Peso: " + this.peso + " kg");
    }

    // Sobrescribe toString() reutilizando el de la superclase
    @Override
    public String toString() {
        return super.toString() + " [Marca=" + marca + ", Pantalla="
                + tamanioPantalla + "\", Peso=" + peso + "kg]";
    }

    void establecerRam(int pedirRam) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void establecerDiscoDuro(int pedirDiscoDuro) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void establecerModeloProcesador(String pedirModeloProcesador) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void establecerModeloGrafica(String pedirModeloGrafica) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void establecerPrecio(double pedirPrecio) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void establecerMarca(String pedirMarca) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void establecerTamanoPantalla(double pedirTamanioPantalla) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void establecerPeso(double pedirPeso) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
    
    

}
