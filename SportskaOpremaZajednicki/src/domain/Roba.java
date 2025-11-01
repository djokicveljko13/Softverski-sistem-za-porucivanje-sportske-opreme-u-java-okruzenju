/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author HP
 */
public class Roba extends AbstractDomainObject {

    private int idRoba;
    private String naziv;
    private String opis;
    private double cena;

    public Roba() {
    }

    public Roba(int idRoba, String naziv, String opis, double cena) {
        this.idRoba = idRoba;
        this.naziv = naziv;
        this.opis = opis;
        this.cena = cena;
    }

    public Roba(String naziv) {
        this.naziv = naziv;
    }

    public int getIdRoba() {
        return idRoba;
    }

    public void setIdRoba(int idRoba) {
        this.idRoba = idRoba;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    @Override
    public String toString() {
        return naziv + " (Cena: " + cena + "din)";
    }

    @Override
    public String nazivTabele() {
        return " Roba ";
    }

    @Override
    public String alijas() {
        return " r ";
    }

    @Override
    public String join() {
        return "";
    }

    @Override
    public ArrayList<AbstractDomainObject> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<AbstractDomainObject> lista = new ArrayList<>();

        while (rs.next()) {
            Roba r = new Roba(rs.getInt("idRoba"),
                    rs.getString("naziv"), rs.getString("opis"),
                    rs.getDouble("r.cena"));

            lista.add(r);
        }

        rs.close();
        return lista;
    }

    @Override
    public String koloneZaInsert() {
        return " (naziv, opis, cena) ";
    }

    @Override
    public String vrednostiZaInsert() {
        return "'" + naziv + "', '" + opis + "', "
                + " " + cena + " ";
    }

    @Override
    public String vrednostiZaUpdate() {
        return " naziv = '" + naziv + "', opis = '" + opis + "', "
                + "cena = " + cena + " ";
    }

    @Override
    public String uslov() {
        return " idRoba = " + idRoba;
    }

    @Override
    public String uslovZaSelect() {
        return "";
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

}
