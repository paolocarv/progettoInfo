/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esnegozioanimali;

/**
 *
 * @author carvellip
 */
public class Gatto extends Animale {
    private String razza;

    public Gatto(String nome, int eta, String razza) {
        super(nome, eta);
        this.razza = razza;
    }

    @Override
    public String verso() {
        return "Miao";
    }

    @Override
    public String descrizione() {
        return "Gatto: " + getNome() + ", età: " + getEta() + ", razza: " + razza;
    }

    public String miagola() {
        return "Il gatto " + getNome() + " sta miagolando!";
    }
}
