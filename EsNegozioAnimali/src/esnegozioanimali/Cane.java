/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esnegozioanimali;

/**
 *
 * @author carvellip
 */
public class Cane extends Animale {
    private String taglia;

    public Cane(String nome, int eta, String taglia) {
        super(nome, eta);
        this.taglia = taglia;
    }

    @Override
    public String verso() {
        return "Bau";
    }

    @Override
    public String descrizione() {
        return "Cane: " + getNome() + ", età: " + getEta() + ", taglia: " + taglia;
    }

    public String abbaia() {
        return "Il cane " + getNome() + " sta abbaiando!";
    }
}