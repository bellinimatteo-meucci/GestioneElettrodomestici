package com.example;

public class Elettrodomestico implements Comparable<Elettrodomestico>{
    private String marca;
    private String modello;
    private double prezzo;
    private int mesigaranzia;
    public Elettrodomestico(String marca, String modello, double prezzo, int mesigaranzia) {
        this.marca = marca;
        this.modello = modello;
        this.prezzo = prezzo;
        this.mesigaranzia = mesigaranzia;
    }
    public Elettrodomestico(Elettrodomestico copia) {
        this.marca = copia.marca;
        this.modello = copia.modello;
        this.prezzo = copia.prezzo;
        this.mesigaranzia = copia.mesigaranzia;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getModello() {
        return modello;
    }
    public void setModello(String modello) {
        this.modello = modello;
    }
    public double getPrezzo() {
        return prezzo;
    }
    public void setPrezzo(double prezzo) {
        this.prezzo = prezzo;
    }
    public int getMesigaranzia() {
        return mesigaranzia;
    }
    public void setMesigaranzia(int mesigaranzia) {
        this.mesigaranzia = mesigaranzia;
    }
    @Override
    public String toString() {
        return "Elettrodomestico [marca=" + marca + ", modello=" + modello + ", prezzo=" + prezzo + ", mesigaranzia="
                + mesigaranzia + "]";
    }
    
   @Override
    public int compareTo(Elettrodomestico altro) {
        return Double.compare(this.prezzo, altro.prezzo);
    }
    
}