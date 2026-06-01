/*
 Controllare se una stringa e' palindroma
*/

public class StringaPalindroma {
    public static void main(String[] args) {
        String parola = "anna";

        boolean ePalindroma = true;
        int lunghezza = parola.length();

        for (int i = 0; i < lunghezza / 2; i++) {
            char letteraInizio = parola.charAt(i);
            char letteraFine = parola.charAt(lunghezza - 1 - i);

            if (letteraInizio != letteraFine) {
                ePalindroma = false;
                break;
            }
        }

        if (ePalindroma) {
            System.out.println("La stringa è palindroma");
        } else {
            System.out.println("La stringa non è palindroma");
        }
    }
}
