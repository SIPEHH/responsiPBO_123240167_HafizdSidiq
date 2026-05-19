/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lab Informatika
 */
public abstract class Kandidat implements Penilaian{
    private String nama;
    private double ipk;
    private double portofolio;
    private double wawancara;
    
    public Kandidat(String nama, double ipk, double portofolio, double wawancara){
        this.nama = nama;
        this.ipk = ipk;
        this.portofolio = portofolio;
        this.wawancara = wawancara;
        
    }
    public String getNama(){
        return nama;
    }
    public void setNama(String nama){
        this.nama = nama;
    }
    public double getIpk(){
        return ipk;
    }
    public void setIpk(double ipk){
        this.ipk = ipk;
    }
    public double getPortofolio(){
        return portofolio;
    }
    public void setPortofolio(double portofolio){
        this.portofolio = portofolio;
    }
    public double getWawancara(){
        return wawancara;
    }
    public void setWawancara(double wawancara){
        this.wawancara = wawancara;
    }
}

