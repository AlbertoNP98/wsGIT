/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ej29;

/**
 *
 * @author Alberto Navarro Perez
 */
public class Examen {

    //Atributos
    private String asignatura;
    private String aula;
    private String fecha;
    private String hora;

    //Constructores
    //Por defecto
    public Examen() {
        this.asignatura = "";
        this.aula = "";
        this.fecha = "";
        this.hora = "";
    }
    
    //Parametrizado
    public Examen(String asignatura, String aula, String fecha, String hora) {
        this.asignatura = asignatura;
        this.aula = aula;
        this.fecha = fecha;
        this.hora = hora;
    }
    
    //Getters y Setters
    public String getAsignatura() {
        return asignatura;
    }

    public void setAsignatura(String asignatura) {
        this.asignatura = asignatura;
    }

    public String getAula() {
        return aula;
    }

    public void setAula(String aula) {
        this.aula = aula;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }
    
    public void setHora(String hora) {
        this.hora = hora;
    }
    
    // Otros metodos
    // Mostrar examen
    public void mostrarExamen() {
        System.out.println("Asignatura: " + this.asignatura);
        System.out.println("Aula: " + this.aula);
        System.out.println("Fecha: " + this.fecha);
        System.out.println("Hora: " + this.hora);
    }
    
    @Override
    public String toString() {
        return "Examen{" + "asignatura=" + asignatura + ", aula=" + aula + ", fecha=" + fecha + ", hora=" + hora + '}';
    }
    
}
