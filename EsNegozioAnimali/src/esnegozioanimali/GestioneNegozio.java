/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esnegozioanimali;

import java.util.ArrayList;

/**
 *
 * @author carvellip
 */

public class GestioneNegozio {
    ArrayList<Animale> animali = new ArrayList<Animale>();
    
    public void aggiungiAnimale(Animale a) {
        animali.add(a);
    }
    
    public void stampaAnimali() {
        for(int i = 0; i < animali.size(); i++) {
            System.out.println(animali.get(i)); 
        }
    }
    
    public int contaAnimali() {
        int cont = 0;
        for(int i = 0; i < animali.size(); i++) {
            cont++;
        }
        return cont;            
    }
    
    public Animale cercaPerNome(String nome) {
        for(int i = 0; i < animali.size(); i++) {
            if(animali.get(i).getNome().equals(nome)) {
                return animali.get(i);
            }
        }
        return null;
    }
    
    public void rimuoviAnimale(String nome) {
    for(int i = 0; i < animali.size(); i++) {
        if(animali.get(i).getNome().equalsIgnoreCase(nome)) {
            animali.remove(i);
            return;
        }
    }
}
    
    
}