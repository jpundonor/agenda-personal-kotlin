package cl.unab.agendapersonal;

public class IdGenerator {

    private static int current = 0;

    // Metodo que genera un identificador incremental unico
    public static synchronized int nextId(){
        current++;
        return current;
    }
}
