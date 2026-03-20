/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esnegozioanimali;

/**
 *
 * @author carvellip
 */
abstract  class Animale {
    private String nome;
    int eta;

    public int getEta() {
        return eta;
    }

    public Animale(String nome, int eta) {
        this.nome = nome;
        this.eta = eta;
    }
    
    abstract String verso();
    abstract String descrizione(); 

    @Override
    public String toString() {  
        return descrizione();
    }

    public String getNome() {
        return nome;
    }
    
    
}
