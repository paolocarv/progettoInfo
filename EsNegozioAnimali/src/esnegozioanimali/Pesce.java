/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esnegozioanimali;

/**
 *
 * @author carvellip
 */
public class Pesce extends Animale {
    private String acqua;

    public Pesce(String nome, int eta, String acqua) {
        super(nome, eta);
        this.acqua = acqua;
    }

    @Override
    public String verso() {
        return "Glub glub";
    }

    @Override
    public String descrizione() {
        return "Pesce: " + getNome() + ", età: " + getEta() + ", acqua: " + acqua;
    }

    public String nuota() {
        return "Il pesce " + getNome() + " sta nuotando!";
    }
}
