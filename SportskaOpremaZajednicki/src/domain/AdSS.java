/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author HP
 */
public class AdSS extends AbstractDomainObject {

    private Administrator administrator;
    private StrucnaSprema strucnaSprema;
    private Date datum;

    public AdSS() {
    }

    public AdSS(Administrator administrator, StrucnaSprema strucnaSprema, Date datum) {
        this.administrator = administrator;
        this.strucnaSprema = strucnaSprema;
        this.datum = datum;
    }

    public Administrator getAdministrator() {
        return administrator;
    }

    public void setAdministrator(Administrator administrator) {
        this.administrator = administrator;
    }

    public StrucnaSprema getStrucnaSprema() {
        return strucnaSprema;
    }

    public void setStrucnaSprema(StrucnaSprema strucnaSprema) {
        this.strucnaSprema = strucnaSprema;
    }

    public Date getDatum() {
        return datum;
    }

    public void setDatum(Date datum) {
        this.datum = datum;
    }

    @Override
    public String nazivTabele() {
        return " AdSS ";
    }

    @Override
    public String alijas() {
        return " adss ";
    }

    @Override
    public String join() {
        return "";
    }

    @Override
    public ArrayList<AbstractDomainObject> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<AbstractDomainObject> lista = new ArrayList<>();

        while (rs.next()) {
//            Administrator a = new Administrator(rs.getInt("AdministratorID"),
//                    rs.getString("Ime"), rs.getString("Prezime"),
//                    rs.getString("Email"), rs.getString("Password"));
//
//            lista.add(a);
        }

        rs.close();
        return lista;
    }

    @Override
    public String koloneZaInsert() {
        return "";
    }

    @Override
    public String vrednostiZaInsert() {
        return "";
    }

    @Override
    public String vrednostiZaUpdate() {
        return "";
    }

    @Override
    public String uslov() {
        return "";
    }

    @Override
    public String uslovZaSelect() {
        return "";
    }

    @Override
    public String toString() {
        return strucnaSprema.getNaziv();
    }

}
