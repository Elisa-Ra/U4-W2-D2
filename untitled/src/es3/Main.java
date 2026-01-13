// Scrivere una classe Java che permetta di gestire una rubrica telefonica. La lista dei contatti è realizzata
// mediante una HashMap in cui le chiavi sono i nomi delle persone e i valori sono i numeri di telefono.
// Realizzare i metodi per:
// 1. L'inserimento di una coppia <Nome, telefono>
// 2. La cancellazione di una coppia <Nome, telefono> a partire dal nome
// 3. La ricerca di una Persona di cui si conosce il numero di telefono
// 4. La ricerca del numero di telefono di una Persona di cui si conosce il Nome
// 5. La stampa di tutti i contatti con nome e numero.

package es3;

public class Main {
    public static void main(String[] args) {
        PhoneDirectory dir = new PhoneDirectory();
        dir.addNumber("Elisa", 12345);
        dir.addNumber("Pietro", 67890);

        dir.printDirectory();
        System.out.println("Il numero di Elisa è: " + dir.findNumber("Elisa"));
        System.out.println("Di chi è il numero 67890? " + dir.findName(67890));
    }
}


