/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;



/**
 *
 * @author Vizsga230
 */
public class SzovegKezeloModel {
    private String teljesszoveg="";
    private List<Szoveg> betuk= new ArrayList();
    
    public void beolvas(String fajlutvonal) throws IOException{
        betuk.clear();
        Scanner sc = new Scanner(new File(fajlutvonal));{
        if(sc.hasNextLine()){
        sc.nextLine();
        }
        
        while(sc.hasNextLine()){
        String sor = sc.nextLine();
        String[]adatok = sor.split("");
        }
        sc.close();
        }
       
    }
        
    public int getBetukSzama(){
           return betuk.size();
    }
    
    public int BetukDB(){
        int db = 0;
        for(Szoveg sz:betuk){
        if(sz.getBetukDbSzama()> )
        }
    }
        
}
        
    
    

