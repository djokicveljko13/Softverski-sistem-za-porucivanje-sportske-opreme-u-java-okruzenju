/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package so.roba;

import so.klijent.*;
import db.DBBroker;
import domain.AbstractDomainObject;
import domain.Klijent;
import domain.Roba;
import java.util.ArrayList;
import so.AbstractSO;


public class SOGetAllRoba extends AbstractSO {

    private ArrayList<Roba> lista;

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Roba)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Klijent!");
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        ArrayList<AbstractDomainObject> roba = DBBroker.getInstance().select(ado);
        lista = (ArrayList<Roba>) (ArrayList<?>) roba;
    }

    public ArrayList<Roba> getLista() {
        return lista;
    }

}
