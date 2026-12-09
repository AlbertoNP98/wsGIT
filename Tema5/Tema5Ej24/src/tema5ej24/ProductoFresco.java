/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ej24;

/**
 *
 * @author Alberto Navarro Perez
 */
public class ProductoFresco extends Producto { //Aplico la herencia
    //Atributos

    private String fechaEnvasado;
    private String paisOrigen;

    //Constructores
    //Por defecto
    public ProductoFresco() {
        super(); // Llamo al constructor vacio de Producto
        this.fechaEnvasado = "";
        this.paisOrigen = "";
    }

    //Parametrizado
    public ProductoFresco(String fechaCaducidad, int numeroLote, String fechaEnvasado, String paisOrigen) {
        super(fechaCaducidad, numeroLote); // Inicializa los atributos heredados en el padre
        this.fechaEnvasado = fechaEnvasado;
        this.paisOrigen = paisOrigen;
    }

    // Getters y Setters propios
    public String getFechaEnvasado() {
        return fechaEnvasado;
    }

    public void setFechaEnvasado(String fechaEnvasado) {
        this.fechaEnvasado = fechaEnvasado;
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }

    //Sobreescribo mostrarInformacion() usando primero la parte de Producto 
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Fecha de envasado: " + this.fechaEnvasado);
        System.out.println("Pais de origen: " + this.paisOrigen);
    }

    //Sobreescribo toString() reusando el de la superclase
    @Override
    public String toString() {
        return super.toString() + " [Envasado=" + fechaEnvasado + ", Pais=" + paisOrigen + "]";
    }
}
