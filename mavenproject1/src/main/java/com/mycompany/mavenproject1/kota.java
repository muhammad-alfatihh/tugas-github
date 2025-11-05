/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author muham
 */

class kota {
    public static void main(String[] args) {
        String ibukota = "Banten,Bandung,Jakarta,Semarang,Yogyakarta,Surabaya";
        String[] ibukotaArray = ibukota.split(",");
        for (String i: ibukotaArray ) {
            System.out.println(i);
        }
    }
}