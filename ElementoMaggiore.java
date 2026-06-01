/*
 Creare un programma che stampi l'elemento maggiore in un array
*/

public class ElementoMaggiore {
    public static void main(String[] args) {
        int[] numeri = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        int maggiore = numeri[0];

        for (int i = 0; i < numeri.length; i++) {
            if (numeri[i] > maggiore) {
                maggiore = numeri[i];
            }
        }
        System.out.println(maggiore);
    }
}
