package com.example;
import java.util.ArrayList;
import java.util.Collections;

public class Negozio {
    ArrayList<Elettrodomestico> catalogo;

    public Negozio() {
        this.catalogo = new ArrayList<>();
    }
    public void inserisci(Elettrodomestico o){
        catalogo.add(o);
    }
    public boolean elimina(int index){
        if(index<= 0 || index>catalogo.size()){
            System.out.println("indice non valido");
            return false;
        }
        catalogo.remove(index-1);
        System.out.println("eliminazione avvenuta con successo");
        return true;
    }
    public void visualizza(){
        int index = 1;
        for(Elettrodomestico o : catalogo){
            System.out.println(index + ") " + o);
            index++;
        }
    }
    public boolean visualizzaprodotto(int index){
        if(index<= 0 || index>catalogo.size()){
            System.out.println("indice non valido");
            return false;
        }
        System.out.println(catalogo.get(index-1));
        return true;
    }
    public boolean modifica(int index,Elettrodomestico o){
        if(index<= 0 || index>catalogo.size()){
            System.out.println("indice non valido");
            return false;
        }
        catalogo.set(index-1, o);
        System.out.println("modifica avvenuta con successo");
        return true;
    }
    public void ordinaprezzo(){
        Collections.sort(catalogo);
        visualizza();
    }
    public void ordinamarca(){
        Collections.sort(catalogo,new OrdineAlfabetico());
        visualizza();
    }

}
