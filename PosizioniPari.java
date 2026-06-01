/*
 Creare un programma che stampi solo gli elementi in posizione pari di un array
*/

public class PosizioniPari {
    public static void main(String[] args) {
        int[] numeri = { 10, 20, 30, 40, 50, 60 };
        for (int i = 0; i < numeri.length; i = i + 2) {
            System.out.println(numeri[i]);
        }
    }
}
