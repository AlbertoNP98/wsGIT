/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ej24;

/**
 *
 * @author Alberto Navarro Perez
 */
public class ProductoRefrigerado extends Producto { //Pongo la herencia
    //Atributo
    private String codigoOrganismo;
    
    //Constructores
    //Por defecto
    public ProductoRefrigerado() {
        super();
        this.codigoOrganismo = "";
    }
    
    //Parametrizado
    public ProductoRefrigerado(String fechaCaducidad, int numeroLote, String codigoOrganismo) {
        super(fechaCaducidad, numeroLote);
        this.codigoOrganismo = codigoOrganismo;
    }
    
    // Getters y Setters
    public String getCodigoOrganismo() {
        return codigoOrganismo;
    }

    public void setCodigoOrganismo(String codigoOrganismo) {
        this.codigoOrganismo = codigoOrganismo;
    }
    
    // Sobrescritura de mostrarInformacion()
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Codigo organismo supervision: " + this.codigoOrganismo);
    }

    // Sobrescritura de toString()
    @Override
    public String toString() {
        return super.toString() + " [Codigo Organismo=" + codigoOrganismo + "]";
    }
}
