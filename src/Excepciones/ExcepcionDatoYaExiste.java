package Excepciones;

/**
 *
 * @author Limber
 */
public class ExcepcionDatoYaExiste  extends Exception{
    
    public ExcepcionDatoYaExiste() {
        this("Dato ya existente en el arbol");
    }
    
    public ExcepcionDatoYaExiste(String msg){
        super (msg);
    }
    
}
