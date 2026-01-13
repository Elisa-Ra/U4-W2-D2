// Scrivere un programma che chieda all'utente di inserire un intero N che rappresenti
// il numero di elementi da inserire e poi gli chieda di inserire N parole.
// Il programma dovrà:
// - Stampare tutte le parole duplicate
// - Stampare il numero di parole distinte
// - Stampare l'elenco delle parole distinte
// Utilizzare l'interfaccia Set e l'implementazione HashSet
package es1;

import java.util.HashSet;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        paroleList();

    }

    public static void paroleList() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Quante parole vuoi nella lista?");
        int n = Integer.parseInt(scanner.nextLine());
        HashSet<String> duplicate = new HashSet<>();
        HashSet<String> distinte = new HashSet<>();

        for (int i = 0; i < n; i++) {
            System.out.println("Scrivi la parola da aggiungere");
            String word = scanner.nextLine();
            // Con i set, di solito, se l'elemento non è presente, add() lo inserisce, altrimenti ritorna false
            // con l'if controllo se l'elemento è già presente e nel caso lo aggiungo al set duplicate.
            if (!distinte.add(word)) {
                duplicate.add(word);
            } else {
                System.out.println("Parola aggiunte!");
            }
        }
        System.out.println("Le parole duplicate sono: " + duplicate);
        System.out.println("Le parole distinte sono: " + distinte.size() + ", ovvero: " + distinte);
    }

}
