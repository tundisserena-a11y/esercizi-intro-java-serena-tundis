/*
 Creare un programma che controls se ci sono due vocali ripetute consecutivamente in una stringa
*/

public class VocaliConsecutive {
    public static void main(String[] args) {
        String parola = "coordinazione";

        boolean trovate = false;
        int lunghezza = parola.length();

        for (int i = 0; i < lunghezza - 1; i++) {
            char letteraCorrente = parola.charAt(i);
            char letteraSuccessiva = parola.charAt(i + 1);

            if (letteraCorrente == letteraSuccessiva) {
                if (letteraCorrente == 'a' || letteraCorrente == 'e' ||
                        letteraCorrente == 'i' || letteraCorrente == 'o' ||
                        letteraCorrente == 'u') {

                    trovate = true;
                    break;
                }
            }
        }

        if (trovate) {
            System.out.println("Ci sono due vocali ripetute consecutivamente");
        } else {
            System.out.println("Non ci sono due vocali ripetute consecutivamente");
        }
    }
}
