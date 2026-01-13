/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cl.duoc.ejemplo.dominio;

/**
 *
 * @author POAPCA02LC0100
 */
public class Docente extends Persona {

    private String contato;

    public Docente(String contato, String rut, String nombre) {
        super(rut, nombre);
        this.contato = contato;
    }

    public Docente() {
    }

    public void evaluarPrueba(int nota) {
        System.out.println("El alumno " + super.getNombre() + " tuvo la nota en la prueba de matematica de " + nota);
    }

    /**
     * @return the contato
     */
    public String getContato() {
        return contato;
    }

    /**
     * @param contato the contato to set
     */
    public void setContato(String contato) {
        this.contato = contato;
    }

    @Override
    public void marcarAsistencia() {
        System.out.println("Marcando en sistema");
    }

    @Override
    public String toString() {
        return super.toString() + "Docente{" + "contato=" + contato + '}';
    }

    @Override
    public void reciclar() {
        System.out.println("Reciclando plumones");
    }

}
