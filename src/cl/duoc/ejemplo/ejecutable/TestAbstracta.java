
package cl.duoc.ejemplo.ejecutable;

import cl.duoc.ejemplo.dominio.Alumno;
import cl.duoc.ejemplo.dominio.Docente;
import cl.duoc.ejemplo.dominio.Instituto;



public class TestAbstracta {
    public static void main(String[] args) {
        Docente doc1 = new Docente("temporal","111-k","Pedro");
        Docente doc2 = new Docente("Indefinido","333-3","Sandra");
        Alumno alu1 = new Alumno ("Semestral", "555-5","Andres");
        Alumno alu2 = new Alumno ("Semestral", "666-6","Juan");
        Instituto ins = new Instituto ();
        ins.setNombre("Duc");
        ins.agregar(doc1);
        ins.agregar(alu1);
        ins.agregar(doc2);
        ins.agregar(alu2);
        
        ins.mostrar();
        
        alu2.rendirPrueba("Teologia");
        ins.marcarAsistenciaTodos();
        alu2.reciclar();
        
    }
}
