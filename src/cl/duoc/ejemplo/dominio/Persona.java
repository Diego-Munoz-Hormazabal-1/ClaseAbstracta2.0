
package cl.duoc.ejemplo.dominio;


public abstract class Persona implements Parametros {   // el "implements" se hace para casar la clase parametros con la clase persona, el abstracto es para hacer la jerarquia de clases
    
   private String rut;
   private String nombre;

    public Persona() {
    }

    public Persona(String rut, String nombre) {
        this.rut = rut;
        this.nombre = nombre;
    }

    public abstract void marcarAsistencia();
    
    /**
     * @return the rut
     */
    public String getRut() {
        return rut;
    }

    /**
     * @param rut the rut to set
     */
    public void setRut(String rut) {
        this.rut = rut;
    }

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

    @Override
    public String toString() {
        return "Persona{" + "rut=" + rut + ", nombre=" + nombre + '}';
    }
   
   
 
    
}
