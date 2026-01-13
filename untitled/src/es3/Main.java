// Scrivere una classe Java che permetta di gestire una rubrica telefonica. La lista dei contatti è realizzata
// mediante una HashMap in cui le chiavi sono i nomi delle persone e i valori sono i numeri di telefono.
// Realizzare i metodi per:
// 1. L'inserimento di una coppia <Nome, telefono>
// 2. La cancellazione di una coppia <Nome, telefono> a partire dal nome
// 3. La ricerca di una Persona di cui si conosce il numero di telefono
// 4. La ricerca del numero di telefono di una Persona di cui si conosce il Nome
// 5. La stampa di tutti i contatti con nome e numero.

package es3;

import java.util.HashMap;
import java.util.Set;

public class Main {
    private HashMap<String, Integer> PhoneDirectoryMap = new HashMap<>();

    public static void main(String[] args) {

    }

    public void addNumber(String name, Integer phoneNumber) {
        PhoneDirectoryMap.put(name, phoneNumber);
    }

    public void removeNumber(String name) {
        PhoneDirectoryMap.remove(name);
    }

    public void findName(Integer num) {
        Set<String> nomi = PhoneDirectoryMap.keySet();
        for (String nome : nomi) {
            if (num.equals(PhoneDirectoryMap.get(nome))) {
                System.out.println(nome);
            }
        }
    }

    public void findNumber(String nome) {

        System.out.println(PhoneDirectoryMap.get(nome));

    }
}
