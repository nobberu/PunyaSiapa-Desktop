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
public class Postingan {
    private int idPostingan;
    private String namaBarang;
    private String dekripsi;
    private String lokasiKejadian;
    private String waktuKejadian;
    private String jenisPostingan;
    private Kategori kategori;
    private final String SELECT = "SELECT p.id_postingan as idPostingan, p.id_kategori as idKategori, k.nama_kategori as namaKategori,p.nama_barang as namaBarang, p.deskripsi as deskripsi, p.lokasi_kejadian as lokasiKejadian, p.waktu_kejadian as waktuKejadian, p.jenis_postingan as jenisPostingan "
                                + "FROM postingan p "
                                + "LEFT JOIN kategori k ON p.id_kategori = k.id_kategori ";

    public Postingan() {
    }

    public Postingan(int idPostingan, String namaBarang, String dekripsi, String lokasiKejadian, String waktuKejadian, String jenisPostingan, Kategori kategori) {
        this.idPostingan = idPostingan;
        this.namaBarang = namaBarang;
        this.dekripsi = dekripsi;
        this.lokasiKejadian = lokasiKejadian;
        this.waktuKejadian = waktuKejadian;
        this.jenisPostingan = jenisPostingan;
        this.kategori = kategori;
    }

    public int getIdPostingan() {
        return idPostingan;
    }

    public void setIdPostingan(int idPostingan) {
        this.idPostingan = idPostingan;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }

    public String getDekripsi() {
        return dekripsi;
    }

    public void setDekripsi(String dekripsi) {
        this.dekripsi = dekripsi;
    }

    public String getLokasiKejadian() {
        return lokasiKejadian;
    }

    public void setLokasiKejadian(String lokasiKejadian) {
        this.lokasiKejadian = lokasiKejadian;
    }

    public String getWaktuKejadian() {
        return waktuKejadian;
    }

    public void setWaktuKejadian(String waktuKejadian) {
        this.waktuKejadian = waktuKejadian;
    }

    public String getJenisPostingan() {
        return jenisPostingan;
    }

    public void setJenisPostingan(String jenisPostingan) {
        this.jenisPostingan = jenisPostingan;
    }

    public Kategori getKategori() {
        return kategori;
    }

    public void setKategori(Kategori kategori) {
        this.kategori = kategori;
    }

    public Postingan getById(int id) {
        Postingan postingan = new Postingan();
        ResultSet rs = Koneksi.selectQuery(SELECT + " WHERE p.id_postingan = '" + id + "'");
        try {
            while (rs.next()) {
                postingan = new Postingan();
                postingan.setIdPostingan(rs.getInt("idPostingan"));
                postingan.setKategori(new Kategori().getById(rs.getInt("idKategori")));
                postingan.setNamaBarang(rs.getString("namaBarang"));
                postingan.setDekripsi(rs.getString("deskripsi"));
                postingan.setLokasiKejadian(rs.getString("lokasiKejadian"));
                postingan.setWaktuKejadian(rs.getString("waktuKejadian"));
                postingan.setJenisPostingan(rs.getString("jenisPostingan"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return postingan;
    }

    public ArrayList<Postingan> getAll() {
        ArrayList<Postingan> listPostingan = new ArrayList();
        ResultSet rs = Koneksi.selectQuery(SELECT + "WHERE status_tampil = 'tampil'");
        try {
            while (rs.next()) {
                Postingan postingan = new Postingan();
                postingan.setIdPostingan(rs.getInt("idPostingan"));
                postingan.setKategori(new Kategori().getById(rs.getInt("idKategori")));
                postingan.setNamaBarang(rs.getString("namaBarang"));
                postingan.setDekripsi(rs.getString("deskripsi"));
                postingan.setLokasiKejadian(rs.getString("lokasiKejadian"));
                postingan.setWaktuKejadian(rs.getString("waktuKejadian"));
                postingan.setJenisPostingan(rs.getString("jenisPostingan"));
                listPostingan.add(postingan);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return listPostingan;
    }

    public ArrayList<Postingan> search(String keyword) {
        ArrayList<Postingan> listPostingan = new ArrayList();
        ResultSet rs = Koneksi.selectQuery(SELECT + " WHERE p.nama_barang LIKE '%" + keyword + "%' AND status_tampil = 'tampil'");
        try {
            while (rs.next()) {
                Postingan postingan = new Postingan();
                postingan.setIdPostingan(rs.getInt("idPostingan"));
                postingan.setKategori(new Kategori().getById(rs.getInt("idKategori")));
                postingan.setNamaBarang(rs.getString("namaBarang"));
                postingan.setDekripsi(rs.getString("deskripsi"));
                postingan.setLokasiKejadian(rs.getString("lokasiKejadian"));
                postingan.setWaktuKejadian(rs.getString("waktuKejadian"));
                postingan.setJenisPostingan(rs.getString("jenisPostingan"));
                listPostingan.add(postingan);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return listPostingan;
    }

    public ArrayList<Postingan> searchByKat(String keyword) {
        ArrayList<Postingan> listPostingan = new ArrayList();
        ResultSet rs = Koneksi.selectQuery(SELECT + " WHERE k.nama_kategori = '" + keyword + "' AND status_tampil = 'tampil'");
        try {
            while (rs.next()) {
                Postingan postingan = new Postingan();
                postingan.setIdPostingan(rs.getInt("idPostingan"));
                postingan.setKategori(new Kategori().getById(rs.getInt("idKategori")));
                postingan.setNamaBarang(rs.getString("namaBarang"));
                postingan.setDekripsi(rs.getString("deskripsi"));
                postingan.setLokasiKejadian(rs.getString("lokasiKejadian"));
                postingan.setWaktuKejadian(rs.getString("waktuKejadian"));
                postingan.setJenisPostingan(rs.getString("jenisPostingan"));
                listPostingan.add(postingan);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return listPostingan;
    }

    public void save() {
        if (getById(idPostingan).getIdPostingan() == 0) {
            // Placeholders until login and photo upload are implemented.
            int idPengguna = 1;
            String foto = "";
            String statusBarang = "Ditemukan".equalsIgnoreCase(this.jenisPostingan)
                    ? "menunggu_klaim" : "belum_ditemukan";

            String SQL = "INSERT INTO postingan (id_pengguna, id_kategori, nama_barang, deskripsi, foto, "
                    + "lokasi_kejadian, waktu_kejadian, jenis_postingan, status_barang) VALUES ('"
                    + idPengguna + "', '"
                    + this.kategori.getIdKategori() + "', '"
                    + this.namaBarang + "', '"
                    + this.dekripsi + "', '"
                    + foto + "', '"
                    + this.lokasiKejadian + "', '"
                    + this.waktuKejadian + "', '"
                    + this.jenisPostingan + "', '"
                    + statusBarang + "')";
            this.idPostingan = Koneksi.insertQueryGetId(SQL);
        } else {
            String SQL = "UPDATE postingan SET id_kategori = '" + this.kategori.getIdKategori()
                    + "', nama_barang = '" + this.namaBarang
                    + "', deskripsi = '" + this.dekripsi
                    + "', lokasi_kejadian = '" + this.lokasiKejadian
                    + "', waktu_kejadian = '" + this.waktuKejadian
                    + "', jenis_postingan = '" + this.jenisPostingan
                    + "' WHERE id_postingan = '" + this.idPostingan + "'";
            Koneksi.executeQuery(SQL);
        }
    }

    public void delete() {
        String SQL = "UPDATE postingan SET status_tampil = 'dihapus' WHERE id_postingan = '"+this.idPostingan+"'";
        Koneksi.executeQuery(SQL);
    }
}