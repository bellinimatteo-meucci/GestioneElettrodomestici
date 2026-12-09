package com.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner tastiera = new Scanner(System.in);
        Negozio n=new Negozio();
        Lavatrice l=new Lavatrice("padrenieri","cadavere", 104, 0, 0, 0, "morto");

        boolean continua = true;
        while (continua) {
            mostraMenu();

            int scelta;
            try {
                scelta = Integer.parseInt(tastiera.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Inserisci un numero da 0 a 10.");
                continue;
            }

            switch (scelta) {
                case 1:
                    System.out.println("Da completare - Inserisci una lavatrice");
                    n.visualizza();
                    break;
                case 2:
                    System.out.println("Da completare - Inserisci un televisore");
                    break;
                case 3:
                    System.out.println("Da completare - Elimina un prodotto");
                    break;
                case 4:
                    System.out.println("Da completare - Modifica un prodotto");
                    break;
                case 5:
                    System.out.println("Da completare - Visualizza un singolo prodotto");
                    break;
                case 6:
                    System.out.println("Da completare - Visualizza tutti i prodotti");
                    break;
                case 7:
                    System.out.println("Da completare - Ordina per prezzo crescente");
                    break;
                case 8:
                    System.out.println("Da completare - Ordina per marca e modello");
                    break;
                case 9:
                    System.out.println("Da completare - Crea preventivo");
                    break;
                case 10:
                    System.out.println("Da completare - Visualizza preventivo");
                    break;
                case 0:
                    System.out.println("Programma terminato.");
                    continua = false;
                    break;
                default:
                    System.out.println("Inserisci un numero da 0 a 10.");
            }
        }
        tastiera.close();
    }

    private static void mostraMenu() {
        System.out.println();
        System.out.println("=== NEGOZIO DI ELETTRODOMESTICI ===");
        System.out.println("1. Inserisci una lavatrice");
        System.out.println("2. Inserisci un televisore");
        System.out.println("3. Elimina un prodotto");
        System.out.println("4. Modifica un prodotto");
        System.out.println("5. Visualizza le informazioni di un singolo prodotto");
        System.out.println("6. Visualizza tutti i prodotti");
        System.out.println("7. Ordina per prezzo crescente");
        System.out.println("8. Ordina per marca e modello");
        System.out.println("9. Crea preventivo");
        System.out.println("10. Visualizza preventivo");
        System.out.println("0. Esci");
        System.out.print("Scelta: ");
    }
}
