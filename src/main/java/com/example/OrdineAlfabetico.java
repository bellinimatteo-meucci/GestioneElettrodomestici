package com.example;
import java.util.Comparator;
public class OrdineAlfabetico implements Comparator<Elettrodomestico> {

    @Override
    public int compare(Elettrodomestico o1, Elettrodomestico o2) {
        if( o1.getMarca().compareToIgnoreCase(o2.getMarca()) == 0 ){
            return o1.getModello().compareToIgnoreCase(o2.getModello());
        } 
        return o1.getMarca().compareToIgnoreCase(o2.getMarca());
    }
    
}
