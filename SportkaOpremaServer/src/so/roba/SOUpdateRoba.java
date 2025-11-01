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


public class SOUpdateRoba extends AbstractSO {

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Roba)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Roba!");
        }

        Roba r = (Roba) ado;

        if (r.getCena() < 0 || r.getCena() > 1000000) {
            throw new Exception("Cena robe mora biti izmedju 0din i 1000000din!");
        }

    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        DBBroker.getInstance().update(ado);
    }

}
