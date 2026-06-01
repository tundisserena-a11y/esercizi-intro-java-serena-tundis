/*
 Creare un programma che calcoli la media dei numeri interi (pari e dispari) 
 poi media dei pari e media dei dispari
*/

public class CalcoloMedie {
    public static void main(String[] args) {
        int[] numeri = { 1, 2, 3, 4, 5, 6 };

        // Variabili per i totali delle somme
        int sommaTotale = 0;
        int sommaPari = 0;
        int sommaDispari = 0;

        // Variabili per contare quanti numeri ci sono in ogni categoria
        int contaPari = 0;
        int contaDispari = 0;

        // Uso ciclo for
        for (int i = 0; i < numeri.length; i++) {
            int numCorrente = numeri[i];
            sommaTotale = sommaTotale + numCorrente;
            if (numCorrente % 2 == 0) {
                sommaPari = sommaPari + numCorrente;
                contaPari = contaPari + 1;
            } else {
                sommaDispari = sommaDispari + numCorrente;
                contaDispari = contaDispari + 1;
            }
        }

        int mediaTotale = sommaTotale / numeri.length;
        int mediaPari = 0;
        if (contaPari > 0) {
            mediaPari = sommaPari / contaPari;
        }
        int mediaDispari = 0;
        if (contaDispari > 0) {
            mediaDispari = sommaDispari / contaDispari;
        }

        System.out.println("Media di tutti i numeri: " + mediaTotale);
        System.out.println("Media dei numeri pari: " + mediaPari);
        System.out.println("Media dei numeri dispari: " + mediaDispari);
    }
}
