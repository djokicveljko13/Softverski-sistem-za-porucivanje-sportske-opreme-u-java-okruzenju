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
public class Klijent extends AbstractDomainObject {

    private int idKlijent;
    private String ime;
    private String prezime;
    private String email;
    private Mesto mesto;

    public Klijent() {
    }

    public Klijent(int idKlijent, String ime, String prezime, String email, Mesto mesto) {
        this.idKlijent = idKlijent;
        this.ime = ime;
        this.prezime = prezime;
        this.email = email;
        this.mesto = mesto;
    }

    public Klijent(String ime, String prezime, String email, Mesto m) {
        this.ime = ime;
        this.prezime = prezime;
        this.email = email;
        this.mesto = m;
    }

    public int getIdKlijent() {
        return idKlijent;
    }

    public void setIdKlijent(int idKlijent) {
        this.idKlijent = idKlijent;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Mesto getMesto() {
        return mesto;
    }

    public void setMesto(Mesto mesto) {
        this.mesto = mesto;
    }

    @Override
    public String toString() {
        return ime + " " + prezime;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Klijent other = (Klijent) obj;
        return this.idKlijent == other.idKlijent;
    }

    @Override
    public String nazivTabele() {
        return " klijent ";
    }

    @Override
    public String alijas() {
        return " k ";
    }

    @Override
    public String join() {
        return " JOIN MESTO M ON (M.IDMESTO = K.IDMESTO) ";
    }

    @Override
    public ArrayList<AbstractDomainObject> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<AbstractDomainObject> lista = new ArrayList<>();

        while (rs.next()) {

            Mesto m = new Mesto(rs.getInt("idMesto"),
                    rs.getString("naziv"));

            Klijent k = new Klijent(rs.getInt("idKlijent"),
                    rs.getString("Ime"), rs.getString("Prezime"),
                    rs.getString("Email"), m);

            lista.add(k);
        }

        rs.close();
        return lista;
    }

    @Override
    public String koloneZaInsert() {
        return " (Ime, Prezime, Email, idMesto) ";
    }

    @Override
    public String vrednostiZaInsert() {
        return "'" + ime + "', '" + prezime + "', "
                + "'" + email + "', " + mesto.getIdMesto() + " ";
    }

    @Override
    public String vrednostiZaUpdate() {
        return " Ime = '" + ime + "', Prezime = '" + prezime + "', "
                + "email = '" + email + "', idMesto = " + mesto.getIdMesto() + " ";
    }

    @Override
    public String uslov() {
        return " idKlijent = " + idKlijent;
    }

    @Override
    public String uslovZaSelect() {
        return "";
    }

}
