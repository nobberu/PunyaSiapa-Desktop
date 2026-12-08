/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Backend;

import java.sql.ResultSet;
import java.util.ArrayList;


/**
 *
 * @author Adrian
 */
public class Kategori {
    private int idKategori;
    private String namaKategori;
    private final String SELECT = "SELECT k.id_kategori as idKategori, k.nama_kategori as namaKategori "
                                +"FROM kategori k";
    public Kategori(){}
    public Kategori(int idKategori, String namaKategori){
        this.idKategori = idKategori;
        this.namaKategori = namaKategori;
    }
    
    public void setIdKategori(int idKatgori){this.idKategori = idKatgori;}
    public void setNamaKategori(String namaKategori){this.namaKategori = namaKategori;}
    public int getIdKategori(){return idKategori;}
    public String getNamaKategori(){return namaKategori;}

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Kategori)) {
            return false;
        }
        return idKategori == ((Kategori) o).idKategori;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idKategori);
    }

     public Kategori getById(int id){
        Kategori kategori = new Kategori();
        ResultSet rs = Koneksi.selectQuery(SELECT + " WHERE k.id_kategori = '"+id+"'");
        try {
            while (rs.next()) {
                kategori = new Kategori();
                kategori.setIdKategori(rs.getInt("idKategori"));
                kategori.setNamaKategori(rs.getString("namaKategori"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return kategori;
    }

    public ArrayList<Kategori> getAll(){
        ArrayList<Kategori> listKategori = new ArrayList();
        ResultSet rs = Koneksi.selectQuery(SELECT);
        try {
            while (rs.next()) {
                Kategori kategori = new Kategori();
                kategori.setIdKategori(rs.getInt("idKategori"));
                kategori.setNamaKategori(rs.getString("namaKategori"));
                listKategori.add(kategori);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return listKategori;
    }

    public ArrayList<Kategori> search(String keyword){
        ArrayList<Kategori> listKategori = new ArrayList();
        ResultSet rs = Koneksi.selectQuery(SELECT + " WHERE k.nama_kategori LIKE '%"+keyword+"%'");
        try {
            while (rs.next()) {
                Kategori kategori = new Kategori();
                kategori.setIdKategori(rs.getInt("idKategori"));
                kategori.setNamaKategori(rs.getString("namaKategori"));
                listKategori.add(kategori);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return  listKategori;
    }

    public void save(){
        if(getById(idKategori).getIdKategori() == 0){
            String SQL = "INSERT INTO kategori (nama_kategori) VALUES('"+this.namaKategori+"')";
            this.idKategori = Koneksi.insertQueryGetId(SQL);
        } else {
            String SQL = "UPDATE kategori set nama_kategori = '"+this.namaKategori+"' WHERE id_kategori = '"+this.idKategori+"'";
            Koneksi.executeQuery(SQL);
        }
    }

    public void delete(){
        String SQL = "DELETE FROM kategori WHERE id_kategori = '"+this.idKategori+"'";
        Koneksi.executeQuery(SQL);
    }
}
