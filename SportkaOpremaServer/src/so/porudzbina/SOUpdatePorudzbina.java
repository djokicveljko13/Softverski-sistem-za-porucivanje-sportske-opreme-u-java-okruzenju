/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package so.porudzbina;

import db.DBBroker;
import domain.AbstractDomainObject;
import domain.Porudzbina;
import domain.StavkaPorudzbine;
import java.util.Date;
import so.AbstractSO;


public class SOUpdatePorudzbina extends AbstractSO {

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Porudzbina)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Porudzbina!");
        }

        Porudzbina p = (Porudzbina) ado;

        if (!p.getDatumIsporuke().after(new Date())) {
            throw new Exception("Datum isporuke mora biti posle danasnjeg datuma!");
        }

        if (p.getStavke().isEmpty()) {
            throw new Exception("Morate uneti barem jednu stavku!");
        }

    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        // Azuriramo porudzbinu
        DBBroker.getInstance().update(ado);

        Porudzbina p = (Porudzbina) ado;
        // Obrisemo stare stavke
        // Sledeca linija koda izvrsava naredbu
        // DELETE FROM STAVKAPORUDZBINE WHERE IDPORUDZBINA = nasID
        // cime brisemo SVE stavke nase porudzbine ODJEDNOM !!!
        DBBroker.getInstance().delete(p.getStavke().get(0));
        // Poslali smo nasu prvu stavku jer ona uvek postoji
        // i ima ID nase porudzbine

        // Dodamo nove
        for (StavkaPorudzbine stavkaPorudzbine : p.getStavke()) {
            DBBroker.getInstance().insert(stavkaPorudzbine);
        }
        
        // ovaj nacin nije optimalan, mogu da te pitaju sta ako imas 
        // milion stavki, onda bi milion brisao i milion novih dodavao
        // sto oduzima mnogo resursa
        // optimalan nacin je da imamo uvid u to (neki status) koja stavka je 
        // obrisana, koja izmenjena, koja dodata i te odredjene
        // da brisemo, menjamo i dodajemo
        // mi smo odradili na ovaj daleko laksi i brzi nacin
        // ako te pitaju za bolji nacin i zasto si ovako radio, samo ovo ispricaj

    }

}
