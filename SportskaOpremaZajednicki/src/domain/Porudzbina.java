/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author HP
 */
public class Porudzbina extends AbstractDomainObject {

    private int idPorudzbina;
    private Date datumVreme;
    private Date datumIsporuke;
    private double ukupanIznos;
    private Klijent klijent;
    private Administrator administrator;
    private ArrayList<StavkaPorudzbine> stavke;

    public Porudzbina(int idPorudzbina, Date datumVreme, Date datumIsporuke, double ukupanIznos, Klijent klijent, Administrator administrator, ArrayList<StavkaPorudzbine> stavke) {
        this.idPorudzbina = idPorudzbina;
        this.datumVreme = datumVreme;
        this.datumIsporuke = datumIsporuke;
        this.ukupanIznos = ukupanIznos;
        this.klijent = klijent;
        this.administrator = administrator;
        this.stavke = stavke;
    }

    public Porudzbina() {
    }

    public int getIdPorudzbina() {
        return idPorudzbina;
    }

    public void setIdPorudzbina(int idPorudzbina) {
        this.idPorudzbina = idPorudzbina;
    }

    public Date getDatumVreme() {
        return datumVreme;
    }

    public void setDatumVreme(Date datumVreme) {
        this.datumVreme = datumVreme;
    }

    public Date getDatumIsporuke() {
        return datumIsporuke;
    }

    public void setDatumIsporuke(Date datumIsporuke) {
        this.datumIsporuke = datumIsporuke;
    }

    public double getUkupanIznos() {
        return ukupanIznos;
    }

    public void setUkupanIznos(double ukupanIznos) {
        this.ukupanIznos = ukupanIznos;
    }

    public Klijent getKlijent() {
        return klijent;
    }

    public void setKlijent(Klijent klijent) {
        this.klijent = klijent;
    }

    public ArrayList<StavkaPorudzbine> getStavke() {
        return stavke;
    }

    public void setStavke(ArrayList<StavkaPorudzbine> stavke) {
        this.stavke = stavke;
    }

    @Override
    public String nazivTabele() {
        return " Porudzbina ";
    }

    @Override
    public String alijas() {
        return " p ";
    }

    @Override
    public String join() {
        return " JOIN KLIJENT K ON (K.IDKLIJENT = P.IDKLIJENT)\n"
                + "JOIN MESTO M ON (M.IDMESTO = K.IDMESTO)\n"
                + "JOIN ADMINISTRATOR A ON (A.IDADMINISTRATOR = P.IDADMINISTRATOR)";
    }

    @Override
    public ArrayList<AbstractDomainObject> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<AbstractDomainObject> lista = new ArrayList<>();

        while (rs.next()) {
            Administrator a = new Administrator(rs.getInt("idAdministrator"),
                    rs.getString("a.Ime"), rs.getString("a.Prezime"),
                    rs.getString("a.Email"), rs.getString("Password"));

            Mesto m = new Mesto(rs.getInt("idMesto"),
                    rs.getString("naziv"));

            Klijent k = new Klijent(rs.getInt("idKlijent"),
                    rs.getString("k.Ime"), rs.getString("k.Prezime"),
                    rs.getString("k.Email"), m);

            Porudzbina p = new Porudzbina(rs.getInt("idPorudzbina"),
                    rs.getTimestamp("datumVreme"), rs.getDate("datumIsporuke"),
                    rs.getDouble("ukupanIznos"), k, a, null);

            lista.add(p);
        }

        rs.close();
        return lista;
    }

    @Override
    public String koloneZaInsert() {
        return " (datumVreme, datumIsporuke, ukupanIznos, idKlijent, idAdministrator) ";
    }

    @Override
    public String vrednostiZaInsert() {
        return "'" + new Timestamp(datumVreme.getTime()) + "', "
                + "'" + new java.sql.Date(datumIsporuke.getTime()) + "', "
                + " " + ukupanIznos + ", " + klijent.getIdKlijent() + ", "
                + administrator.getIdAdministrator();
    }

    @Override
    public String vrednostiZaUpdate() {
        return " datumIsporuke = '" + new java.sql.Date(datumIsporuke.getTime()) + "', "
                + "ukupanIznos = " + ukupanIznos + " ";
    }

    @Override
    public String uslov() {
        return " idPorudzbina = " + idPorudzbina;
    }

    @Override
    public String uslovZaSelect() {
        if (klijent == null) {
            return "";
        }
        return " WHERE K.IDKLIJENT = " + klijent.getIdKlijent();
    }

    public Administrator getAdministrator() {
        return administrator;
    }

    public void setAdministrator(Administrator administrator) {
        this.administrator = administrator;
    }

}
