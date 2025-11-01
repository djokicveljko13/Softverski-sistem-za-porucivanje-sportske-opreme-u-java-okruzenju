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
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;
import so.AbstractSO;


public class SOAddPorudzbina extends AbstractSO {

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
        // Vracamo ps sa generisanim kljucem
        PreparedStatement ps = DBBroker.getInstance().insert(ado);
        
        // Uzimamo taj kljuc
        ResultSet tableKeys = ps.getGeneratedKeys();
        tableKeys.next();
        int idPorudzbina = tableKeys.getInt(1);
        
        // Setujemo ga za nasu porudzbinu
        Porudzbina p = (Porudzbina) ado;
        p.setIdPorudzbina(idPorudzbina);
        
        // Dodajemo redom stavku po stavku nakon sto setujemo
        // da potice iz nase porudzbine
        for (StavkaPorudzbine stavkaPorudzbine : p.getStavke()) {
            stavkaPorudzbine.setPorudzbina(p); // Ovo smo morali da uradimo jer je prethodno
                                               // porudzbina bila NULL u stavci, pogledaj
                                               // btnDodajStavku na MainFormi
            DBBroker.getInstance().insert(stavkaPorudzbine);
        }
        
    }

}
