/*
 Creare un programma che controlla se un numero e' pari o dispari
*/
public class PariDispari {
    public static void main(String[] args) {
        int numero = 2; 

        if (numero % 2 == 0) {
            System.out.println("Il numero " + numero + " è pari.");
        } else {
            System.out.println("Il numero " + numero + " è dispari.");
        }
    }
}
