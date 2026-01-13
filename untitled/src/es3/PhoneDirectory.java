package es3;

import java.util.HashMap;
import java.util.Set;

public class PhoneDirectory {

    private HashMap<String, Integer> phoneDirectoryMap = new HashMap<>();

    // 1. Inserisco il numero
    public void addNumber(String name, Integer phoneNumber) {
        phoneDirectoryMap.put(name, phoneNumber);
    }

    // 2. Rimuovo il numero
    public void removeNumber(String name) {
        phoneDirectoryMap.remove(name);
    }

    // 3. Ricerco il nome attraverso il numero
    public String findName(Integer number) {
        Set<String> nomi = phoneDirectoryMap.keySet();
        for (String nome : nomi) {
            if (number.equals(phoneDirectoryMap.get(nome))) {
                return nome;
            }
        }
        return null; // se non lo trova
    }

    // 4. Ricerco il numero inserendo il nome
    public Integer findNumber(String name) {
        return phoneDirectoryMap.get(name);
    }

    // 5. Stampo la rubrica
    public void printDirectory() {
        Set<String> nomi = phoneDirectoryMap.keySet();
        for (String nome : nomi) {
            System.out.println(nome + ", " + phoneDirectoryMap.get(nome));
        }
    }
}
