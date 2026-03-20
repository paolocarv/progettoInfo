/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esnegozioanimali;

/**
 *
 * @author carvellip
 */
public class Pappagallo extends Animale {
    private boolean parla;

    public Pappagallo(String nome, int eta, boolean parla) {
        super(nome, eta);
        this.parla = parla;
    }

    @Override
    public String verso() {
        return "Squawk";
    }

    @Override
    public String descrizione() {
        return "Pappagallo: " + getNome() + ", età: " + getEta() + ", parla: " + parla ;
    }

    public String parla() {
        return parla ? "Il pappagallo " + getNome() + " sta parlando!" : "Il pappagallo " + getNome() + " non parla.";
    }
}
