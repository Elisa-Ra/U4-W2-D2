// Scrivere una funzione che accetti un intero N e restituisca una lista ordinata di N interi
// casuali da 0 a 100.
// Scrivere una seconda funzione che accetti una lista e restituisca una nuova lista composta
// dagli elementi della prima lista seguiti dagli stessi elementi disposti in ordine inverso.
// Scrivere una terza funzione che accetti una lista e un booleano: se il booleano è true
// stampa i valori in posizione pari, altrimenti stampa i valori in posizioni dispari.
// Creare un main che utilizzi le tre funzioni.
// Utilizzare l'interfaccia List e l'implementazione ArrayList.

package es2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        // Invocazione prima funzione
        // Provo con due liste diverse
        List<Integer> list1 = randomList(5);
        List<Integer> list2 = randomList(10);
        System.out.println(list1);
        System.out.println(list2);
        // Invocazione seconda funzione, la chiamo usando la randomList di 5 elementi
        System.out.println(reverseList(list1));
        // Invocazione terza funzione
        pariDispari(list1, true);
        pariDispari(list1, false);
    }

    // PRIMA FUNZIONE (accetta intero n e restituisce lista ordinata di n interi casuali da 0 a 100)
    public static List<Integer> randomList(int n) {
        List<Integer> numbersList = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int randomNum = (int) (Math.random() * 101);
            numbersList.add(randomNum);
        }
        Collections.sort(numbersList);
        return numbersList;
    }

    // SECONDA FUNZIONE (accetta una lista e restituisce nuova lista con gli elem della prima +
    // gli elem della prima in ordine inverso. Es. l1= 12345, l2=1234554321)
    public static List<Integer> reverseList(List<Integer> lista) {
        // Creo la nuova lista
        List<Integer> newList = new ArrayList<>();
        // e gli aggiungo gli elementi della prima, così come sono.
        newList.addAll(lista);
        // Faccio un for al contrario per prendere prima l'ultimo elemento
        for (int i = lista.size() - 1; i >= 0; i--) {
            newList.add(lista.get(i));
        }
        return newList;
    }

    // TERZA FUNZIONE (accetta una lista e un booleano, booleano true -> stampo elem in posizione pari,
    // false in posizione dispari)

    public static void pariDispari(List<Integer> lista, boolean trueFalse) {
        for (int i = 0; i < lista.size(); i++) {
            if (trueFalse && i % 2 == 0) {
                System.out.println("Gli elementi in posizione pari sono: ");
                System.out.println(lista.get(i));
            } else if (!trueFalse && i % 2 != 0) {
                System.out.println("Gli elementi in posizione dispari sono: ");
                System.out.println(lista.get(i));
            }
        }
    }
}
