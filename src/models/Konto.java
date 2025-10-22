package models;

import java.util.Arrays;

public class Konto {
    private int regNr;
    private int ktoNr;

    private String tekst;
    private double saldo;
    private double renteIndlån;
    private double renteUdlån;

    public Konto(String regNr, String ktoNr) {
        this.regNr = Integer.parseInt(regNr);
        this.ktoNr = Integer.parseInt(ktoNr);
    }

    public Konto(int regNr, int ktoNr, String tekst, double saldo, double renteIndlån, double renteUdlån) {
        this.regNr = regNr;
        this.ktoNr = ktoNr;
        this.tekst = tekst;
        this.saldo = saldo;
        this.renteIndlån = renteIndlån;
        this.renteUdlån = renteUdlån;
    }

    public int getRegNr() {
        return regNr;
    }

    public void setRegNr(int regNr) {
        this.regNr = regNr;
    }

    public int getKtoNr() {
        return ktoNr;
    }

    public void setKtoNr(int ktoNr) {
        this.ktoNr = ktoNr;
    }

    public String getTekst() {
        return tekst;
    }

    public void setTekst(String tekst) {
        this.tekst = tekst;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getRenteIndlån() {
        return renteIndlån;
    }

    public void setRenteIndlån(double renteIndlån) {
        this.renteIndlån = renteIndlån;
    }

    public double getRenteUdlån() {
        return renteUdlån;
    }

    public void setRenteUdlån(double renteUdlån) {
        this.renteUdlån = renteUdlån;
    }

    @Override
    public String toString() {
        return "Konto{" +
                "regNr=" + regNr +
                ", ktoNr=" + ktoNr +
                ", tekst='" + tekst + '\'' +
                ", saldo=" + saldo +
                ", renteIndlån=" + renteIndlån +
                ", renteUdlån=" + renteUdlån +
                '}';
    }
}
