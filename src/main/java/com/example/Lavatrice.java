package com.example;

public class Lavatrice extends Elettrodomestico {
    private double carico;
    private int giriminuto;
    private String classeEnergetica;
    public double getCarico() {
        return carico;
    }
    public void setCarico(double carico) {
        this.carico = carico;
    }
    public int getGiriminuto() {
        return giriminuto;
    }
    public void setGiriminuto(int giriminuto) {
        this.giriminuto = giriminuto;
    }
    public String getClasseEnergetica() {
        return classeEnergetica;
    }
    public void setClasseEnergetica(String classeEnergetica) {
        this.classeEnergetica = classeEnergetica;
    }
    public Lavatrice(String marca,String modello,double prezzo,int mesigaranzia,double carico, int giriminuto, String classeEnergetica) {
        super(marca,modello,prezzo,mesigaranzia);
        this.carico = carico;
        this.giriminuto = giriminuto;
        this.classeEnergetica = classeEnergetica;
    }
     public Lavatrice(Lavatrice copia) {
        super(copia);
        this.carico = copia.carico;
        this.giriminuto = copia.giriminuto;
        this.classeEnergetica = copia.classeEnergetica;
    }
    @Override
    public String toString() {
        return "Lavatrice [carico=" + carico + ", giriminuto=" + giriminuto + ", classeEnergetica=" + classeEnergetica
                + ", toString()=" + super.toString() + "]";
    }

   
} 