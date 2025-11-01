/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package transfer.util;


public interface Operation {

    public static final int LOGIN = 0;
    public static final int LOGOUT = 1;

    public static final int ADD_KLIJENT = 2;
    public static final int DELETE_KLIJENT = 3;
    public static final int UPDATE_KLIJENT = 4;
    public static final int GET_ALL_KLIJENT = 5;

   public static final int ADD_ROBA = 6;
  public static final int DELETE_ROBA = 7;
   public static final int UPDATE_ROBA = 8;
    public static final int GET_ALL_ROBA = 9;

    public static final int ADD_PORUDZBINA = 10;
    public static final int DELETE_PORUDZBINA = 11;
    public static final int UPDATE_PORUDZBINA = 12;
    public static final int GET_ALL_PORUDZBINA = 13;

    public static final int GET_ALL_STAVKA_PORUDZBINE = 14;

    public static final int GET_ALL_MESTO = 15;

}
