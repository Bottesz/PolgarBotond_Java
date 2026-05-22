/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Vizsga230
 */
public class Szoveg {
    private String betuk;
    private int betukDbSzama;

    public Szoveg(String betuk, int betukDbSzama) {
        this.betuk = betuk;
        this.betukDbSzama = betukDbSzama;
    }

    public String getBetuk() {
        return betuk;
    }

    public int getBetukDbSzama() {
        return betukDbSzama;
    }

    @Override
    public String toString() {
        return "Szoveg{" + "betuk=" + betuk + ", betukDbSzama=" + betukDbSzama + '}';
    }


    
}
