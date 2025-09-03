import java.util.HashSet;

public class Main {
    public static void main (String[] args) {
        // 1 Creo l'HashSet
        HashSet<String> frutti = GestioneSet.creaHashSet();

    // 2 Creo un oggetto dello stesso tipo degli elementi del Set
        String fruttoDaEliminare = "Banana";
    // 3 Elimino l'elemento dal Set
    GestioneSet.eliminaElemento(frutti, fruttoDaEliminare);

    //Stampiamo il Set dopo l'eliminazione
        System.out.println("Hash dopo eleminizione di '" + fruttoDaEliminare + "' " + frutti);

    // 4 Svuotare l'HashSet
    GestioneSet.svuotaSet(frutti);

    // 5 Verificare se è vuoto e stampare il risultato
        if (GestioneSet.isVuoto(frutti)) {
            System.out.println("HashSet è vuoto. ");
        } else {
            System.out.println("HashSet non è vuoto. ");
        }
        }
}