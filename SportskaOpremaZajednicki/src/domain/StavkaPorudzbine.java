/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author HP
 */
public class StavkaPorudzbine extends AbstractDomainObject {

    private Porudzbina porudzbina;
    private int rb;
    private int kolicina;
    private double cena;
    private double iznos;
    private Roba roba;

    public StavkaPorudzbine() {
    }

    public StavkaPorudzbine(Porudzbina porudzbina, int rb, int kolicina, double cena, double iznos, Roba roba) {
        this.porudzbina = porudzbina;
        this.rb = rb;
        this.kolicina = kolicina;
        this.cena = cena;
        this.iznos = iznos;
        this.roba = roba;
    }

    @Override
    public String nazivTabele() {
        return " StavkaPorudzbine ";
    }

    @Override
    public String alijas() {
        return " sp ";
    }

    @Override
    public String join() {
        return " JOIN PORUDZBINA P ON (P.IDPORUDZBINA = SP.IDPORUDZBINA)\n"
                + "JOIN KLIJENT K ON (K.IDKLIJENT = P.IDKLIJENT)\n"
                + "JOIN MESTO M ON (M.IDMESTO = K.IDMESTO)\n"
                + "JOIN ADMINISTRATOR A ON (A.IDADMINISTRATOR = P.IDADMINISTRATOR)\n"
                + "JOIN ROBA R ON (R.IDROBA = SP.IDROBA) ";
    }

    @Override
    public ArrayList<AbstractDomainObject> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<AbstractDomainObject> lista = new ArrayList<>();

        while (rs.next()) {
            Administrator a = new Administrator(rs.getInt("idAdministrator"),
                    rs.getString("a.Ime"), rs.getString("a.Prezime"),
                    rs.getString("a.Email"), rs.getString("Password"));

            Mesto m = new Mesto(rs.getInt("idMesto"),
                    rs.getString("m.naziv"));

            Klijent k = new Klijent(rs.getInt("idKlijent"),
                    rs.getString("k.Ime"), rs.getString("k.Prezime"),
                    rs.getString("k.Email"), m);

            Porudzbina p = new Porudzbina(rs.getInt("idPorudzbina"),
                    rs.getTimestamp("datumVreme"), rs.getDate("datumIsporuke"),
                    rs.getDouble("ukupanIznos"), k, a, null);

            Roba r = new Roba(rs.getInt("idRoba"),
                    rs.getString("r.naziv"), rs.getString("opis"),
                    rs.getDouble("r.cena"));

            StavkaPorudzbine sp = new StavkaPorudzbine(p, rs.getInt("rb"),
                    rs.getInt("kolicina"), rs.getDouble("cena"),
                    rs.getDouble("iznos"), r);

            lista.add(sp);
        }

        rs.close();
        return lista;
    }

    @Override
    public String koloneZaInsert() {
        return " (idPorudzbina, rb, kolicina, cena, iznos, idRoba) ";
    }

    @Override
    public String vrednostiZaInsert() {
        return " " + porudzbina.getIdPorudzbina() + ", " + rb + ", "
                + " " + kolicina + ", " + cena + ", " + iznos + ", "
                + roba.getIdRoba();
    }

    @Override
    public String vrednostiZaUpdate() {
        return "";
    }

    @Override
    public String uslov() {
        return " idPorudzbina = " + porudzbina.getIdPorudzbina();
    }

    @Override
    public String uslovZaSelect() {
        if (porudzbina != null) {
            return " WHERE P.IDPORUDZBINA = " + porudzbina.getIdPorudzbina();
        }
        return " WHERE R.IDROBA = " + roba.getIdRoba();
    }

    public Porudzbina getPorudzbina() {
        return porudzbina;
    }

    public void setPorudzbina(Porudzbina porudzbina) {
        this.porudzbina = porudzbina;
    }

    public int getRb() {
        return rb;
    }

    public void setRb(int rb) {
        this.rb = rb;
    }

    public int getKolicina() {
        return kolicina;
    }

    public void setKolicina(int kolicina) {
        this.kolicina = kolicina;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public double getIznos() {
        return iznos;
    }

    public void setIznos(double iznos) {
        this.iznos = iznos;
    }

    public Roba getRoba() {
        return roba;
    }

    public void setRoba(Roba roba) {
        this.roba = roba;
    }

}
