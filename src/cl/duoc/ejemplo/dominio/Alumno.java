package cl.duoc.ejemplo.dominio;

/**
 *
 * @author POAPCA02LC0100
 */
public class Alumno extends Persona {

    private String matricula;

    public Alumno(String matricula, String rut, String nombre) {
        super(rut, nombre);
        this.matricula = matricula;
    }

    public Alumno() {
    }

    @Override
    public String toString() {
        return super.toString() + "Alumno{" + "matricula=" + matricula + '}';
    }

    public void rendirPrueba(String nombrePrueba) {
        if (SUSPENSION == 'N') {
            System.out.println("El alumno " + super.getNombre() + " esta rindiendo prueba de " + nombrePrueba);
        } else {
            System.out.println("No hay prueba");

        }
    }

    @Override
    public void marcarAsistencia() {
        System.out.println("Dice presente");
    }

    /**
     * @return the matricula
     */
    public String getMatricula() {
        return matricula;
    }

    /**
     * @param matricula the matricula to set
     */
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    @Override
    public void reciclar() {
        System.out.println("Botando en contenedores");
    }

}
