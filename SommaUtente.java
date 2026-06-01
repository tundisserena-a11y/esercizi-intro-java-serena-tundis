/*
 Creare un programma che chiede un numero all'utente per poi dichiarare un array con lunghezza pari al numero inserito.
 Successivamente riempire l'array chiedendo quali numeri inserire all'utente per poi calcolarne la sommatoria
 
 NOTA: Per rispondere alla richiesta della traccia ("chiede all'utente"), ho utilizzato la classe Scanner. 
 Questo strumento permette al programma di mettersi in ascolto della tastiera (System.in) e di leggere i numeri 
 digitati nel terminale tramite il comando nextInt().
*/

import java.util.Scanner;

public class SommaUtente {
    public static void main(String[] args) {
        // Accendiamo lo scanner e lo chiamiamo "tastiera"
        Scanner tastiera = new Scanner(System.in);

        // Chiediamo la lunghezza dell'array all'utente
        System.out.print("Inserisci la lunghezza dell'array: ");
        int lunghezza = tastiera.nextInt();

        // Dichiariamo l'array vuoto con la lunghezza inserita dall'utente
        int[] numeri = new int[lunghezza];

        // Ciclo for per riempire l'array chiedendo i numeri uno alla volta
        for (int i = 0; i < numeri.length; i++) {
            System.out.print("Inserisci il numero per la posizione " + i + ": ");
            numeri[i] = tastiera.nextInt();
        }

        // Calcoliamo la somma di tutti gli elementi
        int sommatoria = 0;
        for (int i = 0; i < numeri.length; i++) {
            sommatoria = sommatoria + numeri[i];
        }

        // Stampiamo
        System.out.println(sommatoria);

        // Chiudiamo lo scanner alla fine del programma
        tastiera.close();
    }
}
