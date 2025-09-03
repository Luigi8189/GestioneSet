import java.util.HashSet;
import java.util.Iterator;

public class GestioneSet {

    //Funzione che crea e restituisce un HashSet riempito
    public static HashSet<String> creaHashSet() {
    HashSet<String> set = new HashSet<>();
    set.add("Mela");
    set.add("Banana");
    set.add("Arancia");
    set.add("Pera");
    return set;
}

//Funzione che elimina un elemento dal Set se presente
public static void eliminaElemento(HashSet<String> set, String elemento) {
    Iterator<String> iterator = set.iterator();
    while(iterator.hasNext()) {
        String f = iterator.next();
        if (f.equals(elemento)) {
            iterator.remove();
        }
    }
}
// Funzione che il set
public static void svuotaSet(HashSet<String> set) {
    set.clear();
}

// Funzione che verifica se il Set è vuoto
public static boolean isVuoto(HashSet<String> set) {
    return set.isEmpty();
  }
}