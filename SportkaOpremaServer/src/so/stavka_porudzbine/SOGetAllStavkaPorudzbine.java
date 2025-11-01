/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package so.stavka_porudzbine;

import db.DBBroker;
import domain.AbstractDomainObject;
import domain.StavkaPorudzbine;
import java.util.ArrayList;
import so.AbstractSO;


public class SOGetAllStavkaPorudzbine extends AbstractSO {

    private ArrayList<StavkaPorudzbine> lista;

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof StavkaPorudzbine)) {
            throw new Exception("Prosledjeni objekat nije instanca klase StavkaPorudzbine!");
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        ArrayList<AbstractDomainObject> stavke = DBBroker.getInstance().select(ado);
        lista = (ArrayList<StavkaPorudzbine>) (ArrayList<?>) stavke;
    }

    public ArrayList<StavkaPorudzbine> getLista() {
        return lista;
    }

}
