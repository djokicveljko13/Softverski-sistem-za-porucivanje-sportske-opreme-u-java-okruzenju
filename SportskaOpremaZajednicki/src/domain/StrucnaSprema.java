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
public class StrucnaSprema extends AbstractDomainObject {

    private int idStrSprema;
    private String naziv;

    public StrucnaSprema() {
    }

    public StrucnaSprema(int idStrSprema, String naziv) {
        this.idStrSprema = idStrSprema;
        this.naziv = naziv;
    }

    public StrucnaSprema(String naziv) {
        this.naziv = naziv;
    }

    public int getIdStrSprema() {
        return idStrSprema;
    }

    public void setIdStrSprema(int idStrSprema) {
        this.idStrSprema = idStrSprema;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    @Override
    public String nazivTabele() {
        return " strucnaSprema ";
    }

    @Override
    public String alijas() {
        return " s ";
    }

    @Override
    public String join() {
        return "";
    }

    @Override
    public ArrayList<AbstractDomainObject> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<AbstractDomainObject> lista = new ArrayList<>();

        while (rs.next()) {
            StrucnaSprema ss = new StrucnaSprema(rs.getInt("idStrSprema"),
                    rs.getString("naziv"));

            lista.add(ss);
        }

        rs.close();
        return lista;
    }

    @Override
    public String koloneZaInsert() {
        return " (naziv) ";
    }

    @Override
    public String vrednostiZaInsert() {
        return "'" + naziv + "' ";
    }

    @Override
    public String vrednostiZaUpdate() {
        return " naziv = '" + naziv + "' ";
    }

    @Override
    public String uslov() {
        return " idStrSprema = " + idStrSprema;
    }

    @Override
    public String uslovZaSelect() {
        return "";
    }

}
