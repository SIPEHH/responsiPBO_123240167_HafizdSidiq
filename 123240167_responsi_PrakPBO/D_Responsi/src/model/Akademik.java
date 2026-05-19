/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lab Informatika
 */
public class Akademik extends Kandidat{
    public Akademik(String nama, double ipk, double portofolio, double wawancara){
        super(nama, ipk, portofolio, wawancara);
    }
    @Override
    public double hitungNilaiAkhir(){
        return(getIpk()/2.0 + getPortofolio()/5.0 + getWawancara()/3.3);
    }
    @Override 
    public String tentukanStatus(){
        if(hitungNilaiAkhir() >= 82.5){
            return "LULUS";
        }else{
            return "TIDAK LULUS";
        }
    }
}
