package com.example;

public class Televisore extends Elettrodomestico{
    private int pollici;
    private String tiposchermo;
    public int getPollici() {
        return pollici;
    }
    public void setPollici(int pollici) {
        this.pollici = pollici;
    }
    public String getTiposchermo() {
        return tiposchermo;
    }
    public void setTiposchermo(String tiposchermo) {
        this.tiposchermo = tiposchermo;
    }
    public Televisore( String marca,String modello,double prezzo,int mesigaranzia,int pollici, String tiposchermo) {
        super(marca,modello,prezzo,mesigaranzia);
        this.pollici = pollici;
        this.tiposchermo = tiposchermo;
    }
       public Televisore(Televisore copia) {
        super(copia);
        this.pollici = copia.pollici;
        this.tiposchermo = copia.tiposchermo;
    }
       @Override
       public String toString() {
        return "Televisore [pollici=" + pollici + ", tiposchermo=" + tiposchermo + "]";
       }
    
    
}
