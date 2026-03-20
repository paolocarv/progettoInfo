/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package esnegozioanimali;

/**
 *
 * @author carvellip
 */
public class Main {
    public static void main(String[] args) {

        GestioneNegozio negozio = new GestioneNegozio();

  
        negozio.aggiungiAnimale(new Gatto("Micio", 2, "Siamese"));
        negozio.aggiungiAnimale(new Cane("Fido", 4, "Media"));
        negozio.aggiungiAnimale(new Pesce("Nemo", 1, "Dolce"));
        negozio.aggiungiAnimale(new Pappagallo("Pappa", 3, true));
        negozio.aggiungiAnimale(new Gatto("Luna", 1, "Persiano"));

       
        System.out.println("=== LISTA ANIMALI ===");
        negozio.stampaAnimali();

      
        System.out.println("\nNumero animali: " + negozio.contaAnimali());

   
        System.out.println("\n=== RICERCA ===");
        Animale trovato = negozio.cercaPerNome("Fido");

        if (trovato != null) {
            System.out.println("Animale trovato: " + trovato);
            System.out.println("Verso: " + trovato.verso());
        } else {
            System.out.println("Animale non trovato");
        }

      
        System.out.println("\n=== RIMOZIONE ===");
        negozio.rimuoviAnimale("Nemo");

        // Stampa dopo rimozione
        System.out.println("Dopo la rimozione:");
        negozio.stampaAnimali();

      
        System.out.println("\nNumero animali aggiornato: " + negozio.contaAnimali());
    }
}
