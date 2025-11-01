/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package models;

import controller.ClientController;
import domain.Klijent;
import domain.Porudzbina;
import domain.Roba;
import domain.StavkaPorudzbine;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.AbstractTableModel;


public class TableModelPorudzbine extends AbstractTableModel implements Runnable {

    private ArrayList<Porudzbina> lista;
    private String[] kolone = {"ID", "Klijent", "Datum isporuke", "Ukupan iznos"};
    private String parametar = "";

    public TableModelPorudzbine() {
        try {
            lista = ClientController.getInstance().getAllPorudzbina(null);
        } catch (Exception ex) {
            Logger.getLogger(TableModelPorudzbine.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public TableModelPorudzbine(Klijent klijent) {
        try {
            lista = ClientController.getInstance().getAllPorudzbina(klijent);
        } catch (Exception ex) {
            Logger.getLogger(TableModelPorudzbine.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public TableModelPorudzbine(Roba roba) {
        try {
            lista = new ArrayList<>();

            ArrayList<StavkaPorudzbine> stavkeRobe = ClientController
                    .getInstance().getAllStavkaRobe(roba);

            for (StavkaPorudzbine stavkaPorudzbine : stavkeRobe) {
                lista.add(stavkaPorudzbine.getPorudzbina());
            }

        } catch (Exception ex) {
            Logger.getLogger(TableModelPorudzbine.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public String getColumnName(int i) {
        return kolone[i];
    }

    @Override
    public Object getValueAt(int row, int column) {
        Porudzbina p = lista.get(row);
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");

        switch (column) {
            case 0:
                return p.getIdPorudzbina();
            case 1:
                return p.getKlijent();
            case 2:
                return sdf.format(p.getDatumIsporuke());
            case 3:
                return p.getUkupanIznos() + "din";

            default:
                return null;
        }
    }

    public Porudzbina getSelectedPorudzbina(int row) {
        return lista.get(row);
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Thread.sleep(10000);
                refreshTable();
            }
        } catch (InterruptedException ex) {
            Logger.getLogger(TableModelPorudzbine.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void setParametar(String parametar) {
        this.parametar = parametar;
        refreshTable();
    }

    public void refreshTable() {
        try {
            lista = ClientController.getInstance().getAllPorudzbina(null);
            if (!parametar.equals("")) {
                ArrayList<Porudzbina> novaLista = new ArrayList<>();
                for (Porudzbina p : lista) {
                    if (p.getKlijent().getIme().toLowerCase().contains(parametar.toLowerCase())
                            || p.getKlijent().getPrezime().toLowerCase().contains(parametar.toLowerCase())) {
                        novaLista.add(p);
                    }
                }
                lista = novaLista;
            }

            fireTableDataChanged();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

}
