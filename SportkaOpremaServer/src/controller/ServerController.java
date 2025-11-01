/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import domain.Administrator;
import domain.Klijent;
import domain.Mesto;
import domain.Porudzbina;
import domain.Roba;
import domain.StavkaPorudzbine;
import java.util.ArrayList;
import so.klijent.SOAddKlijent;
import so.klijent.SODeleteKlijent;
import so.klijent.SOGetAllKlijent;
import so.klijent.SOUpdateKlijent;
import so.login.SOLogin;
import so.mesto.SOGetAllMesto;
import so.porudzbina.SOAddPorudzbina;
import so.porudzbina.SODeletePorudzbina;
import so.porudzbina.SOGetAllPorudzbina;
import so.porudzbina.SOUpdatePorudzbina;
import so.roba.SOAddRoba;
import so.roba.SODeleteRoba;
import so.roba.SOGetAllRoba;
import so.roba.SOUpdateRoba;
import so.stavka_porudzbine.SOGetAllStavkaPorudzbine;


public class ServerController {

    private static ServerController instance;
    private ArrayList<Administrator> ulogovaniAdministratori = new ArrayList<>();

    private ServerController() {
    }

    public static ServerController getInstance() {
        if (instance == null) {
            instance = new ServerController();
        }
        return instance;
    }

    public ArrayList<Administrator> getUlogovaniAdministratori() {
        return ulogovaniAdministratori;
    }

    public void setUlogovaniAdministratori(ArrayList<Administrator> ulogovaniAdministratori) {
        this.ulogovaniAdministratori = ulogovaniAdministratori;
    }

    public Administrator login(Administrator administrator) throws Exception {
        SOLogin so = new SOLogin();
        so.templateExecute(administrator);
        return so.getUlogovani();
    }

    public void addKlijent(Klijent klijent) throws Exception {
        (new SOAddKlijent()).templateExecute(klijent);
    }

    public void addPorudzbina(Porudzbina porudzbina) throws Exception {
        (new SOAddPorudzbina()).templateExecute(porudzbina);
    }

    public void deleteKlijent(Klijent klijent) throws Exception {
        (new SODeleteKlijent()).templateExecute(klijent);
    }

    public void deletePorudzbina(Porudzbina porudzbina) throws Exception {
        (new SODeletePorudzbina()).templateExecute(porudzbina);
    }

    public void updateKlijent(Klijent klijent) throws Exception {
        (new SOUpdateKlijent()).templateExecute(klijent);
    }

    public void updatePorudzbina(Porudzbina porudzbina) throws Exception {
        (new SOUpdatePorudzbina()).templateExecute(porudzbina);
    }

    public ArrayList<Klijent> getAllKlijent() throws Exception {
        SOGetAllKlijent so = new SOGetAllKlijent();
        so.templateExecute(new Klijent());
        return so.getLista();
    }

    public ArrayList<Porudzbina> getAllPorudzbina(Klijent klijent) throws Exception {
        SOGetAllPorudzbina so = new SOGetAllPorudzbina();
        
        Porudzbina p = new Porudzbina();
        p.setKlijent(klijent);
        
        so.templateExecute(p);
        return so.getLista();
    }

    public ArrayList<Mesto> getAllMesto() throws Exception {
        SOGetAllMesto so = new SOGetAllMesto();
        so.templateExecute(new Mesto());
        return so.getLista();
    }

    public ArrayList<StavkaPorudzbine> getAllStavkaPorudzbine(Porudzbina porudzbina) throws Exception {
        SOGetAllStavkaPorudzbine so = new SOGetAllStavkaPorudzbine();

        StavkaPorudzbine sp = new StavkaPorudzbine();
        sp.setPorudzbina(porudzbina);

        so.templateExecute(sp);
        return so.getLista();
    }

    public void logout(Administrator ulogovani) {
        ulogovaniAdministratori.remove(ulogovani);
    }

    public void addRoba(Roba roba) throws Exception {
        (new SOAddRoba()).templateExecute(roba);
    }

    public ArrayList<Roba> getAllRoba() throws Exception {
        SOGetAllRoba so = new SOGetAllRoba();
        so.templateExecute(new Roba());
        return so.getLista();
    }

    public void updateRoba(Roba roba) throws Exception {
        (new SOUpdateRoba()).templateExecute(roba);
    }

    public void deleteRoba(Roba roba) throws Exception {
        (new SODeleteRoba()).templateExecute(roba);
    }

    public ArrayList<StavkaPorudzbine> getAllStavkaRobe(Roba roba) throws Exception {
        SOGetAllStavkaPorudzbine so = new SOGetAllStavkaPorudzbine();

        StavkaPorudzbine sp = new StavkaPorudzbine();
        sp.setRoba(roba);

        so.templateExecute(sp);
        return so.getLista();
    }
}
