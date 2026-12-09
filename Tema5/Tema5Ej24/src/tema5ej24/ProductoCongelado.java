/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ej24;

/**
 *
 * @author Alberto Navarro Perez
 */
public class ProductoCongelado extends Producto { //Creo la herencia

    //Atributos
    private double temperaturaRecomendada;

    //Constructores
    //Por defecto
    public ProductoCongelado() {
        super();
        this.temperaturaRecomendada = 0.0;
    }
    
    //Parametrizado
    public ProductoCongelado(String fechaCaducidad, int numeroLote, double temperaturaRecomendada) {
        super(fechaCaducidad, numeroLote);
        this.temperaturaRecomendada = temperaturaRecomendada;
    }
    
    // Getters y Setters propio
    public double getTemperaturaRecomendada() {
        return temperaturaRecomendada;
    }

    public void setTemperaturaRecomendada(double temperaturaRecomendada) {
        this.temperaturaRecomendada = temperaturaRecomendada;
    }

    // Sobrescritura de mostrarInformacion()
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Temperatura de congelacion recomendada: " + this.temperaturaRecomendada + " C");
    }

    // Sobrescritura de toString()
    @Override
    public String toString() {
        return super.toString() + " [Temp. Recomendada=" + temperaturaRecomendada + " C]";
    }

}
