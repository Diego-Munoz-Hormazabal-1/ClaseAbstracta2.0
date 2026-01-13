package cl.duoc.ejemplo.dominio;

import java.util.ArrayList;

public class Instituto {

    private String nombre;
    private ArrayList<Persona> personas;

    public Instituto() {  // constructor vacio 
        personas = new ArrayList<Persona>();
    }

    public Instituto(String nombre, ArrayList<Persona> personas) {
        this.nombre = nombre;
        this.personas = personas;
    }

    @Override
    public String toString() {
        return "Instituto{" + "nombre=" + nombre + ", personas=" + personas + '}';
    }

    public boolean agregar(Persona personas) {

        return this.personas.add(personas);

    }

    public void mostrar() {
        for (Persona paso : personas) {
            System.out.println("Personas");
            System.out.println(paso.toString());

        }

    }

    public void marcarAsistenciaTodos(){
        
        for (Persona temp : personas) {
            temp.marcarAsistencia();
        }
    }
    
    //public String agregar1 (Persona personas){  // ejemplo de como devolver la variable con un String
    //    boolean res=false;
    //    res = this.personas.add(personas);
    //    if(res==true){
    //        return "ok";
    //    }else{
    //        return "No";
    //    }
    //}
    /**
     * @return the nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return the personas
     */
    public ArrayList<Persona> getPersonas() {
        return personas;
    }

    /**
     * @param personas the personas to set
     */
    public void setPersonas(ArrayList<Persona> personas) {
        this.personas = personas;
    }

}
