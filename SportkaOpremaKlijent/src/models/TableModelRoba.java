/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package models;

import controller.ClientController;

import domain.Roba;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.AbstractTableModel;


public class TableModelRoba extends AbstractTableModel implements Runnable {

    private ArrayList<Roba> lista;
    private String[] kolone = {"ID", "Naziv", "Opis", "Cena"};
    private String parametar = "";

    public TableModelRoba() {
        try {
            lista = ClientController.getInstance().getAllRoba();
        } catch (Exception ex) {
            Logger.getLogger(TableModelRoba.class.getName()).log(Level.SEVERE, null, ex);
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
        Roba r = lista.get(row);

        switch (column) {
            case 0:
                return  r.getIdRoba();
            case 1:
                return r.getNaziv();
            case 2:
                return r.getOpis();
            case 3:
                return r.getCena();
           

            default:
                return null;
        }
    }

    public Roba getSelectedRoba(int row) {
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
            Logger.getLogger(TableModelRoba.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void setParametar(String parametar) {
        this.parametar = parametar;
        refreshTable();
    }

    public void refreshTable() {
        try {
            lista = ClientController.getInstance().getAllRoba();
           
            if (!parametar.equals("")) {
                ArrayList<Roba> novaLista = new ArrayList<>();
                for (Roba r : lista) {
                    if (r.getNaziv().toLowerCase().contains(parametar.toLowerCase())
                            || r.getOpis().toLowerCase().contains(parametar.toLowerCase()))
                           {
                        novaLista.add(r);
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
