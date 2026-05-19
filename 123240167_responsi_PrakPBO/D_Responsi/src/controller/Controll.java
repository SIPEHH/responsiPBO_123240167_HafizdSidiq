/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import model.Akademik;
import model.NonAkademik;
import model.Kandidat;
import View.Beasiswa.ViewData;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/**
 *
 * @author Lab Informatika
 */
public class Controll {
    private ViewData view;
    public Controll(ViewData view){
        this.view = view;
        this.view.btnAdd.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                tambahData();
            }
        });
        tampilkanData();
        this.view.btnUpdate.addActionListener(e -> ubahData());
        this.view.btnDelete.addActionListener(e -> hapusData());
        this.view.btnClear.addActionListener(e -> clearData());
        this.view.tabelKandidat.addMouseLstener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt){
            int baris = view.tableKandidat.getSelectRow();
            if(baris != 1){
                view.tfNama.setText(view.tableKandidat.getValueAt(baris, 0).toString());
                view.cbJalur.setSelectItem(view.tabelKandidat.getValueAt(baris, 1).toString());
                view.tfIpk.setText(view.tabelKandidat.getvalueAt(baris, 2).toString());
                view.tfPortofolio.setText(view.tabelKandidat.getvalueAt(baris, 3).toString());
                view.tfWawancara.setText(view.tabelKandidat.getvalueAt(baris, 4).toString());
            }
        }
        });
    }
    private void tambahData(){
        try{
            String nama = view.tfNama.getText();
            String jalur = view.cbJalur.getSelectedItem().toString();
            
            double ipk = Double.
        }catch(Exeception e){}
}
}
