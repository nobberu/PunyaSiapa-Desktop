/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Frontend;

import java.util.ArrayList;

import javax.swing.DefaultComboBoxModel;
import javax.swing.table.DefaultTableModel;

import Backend.Kategori;
import Backend.Postingan;

/**
 *
 * @author Adrian
 */
public class FrmPostinganKategori extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmPostinganKategori.class.getName());

    /**
     * Creates new form FrmPostinganKategori
     */
    public FrmPostinganKategori() {
        initComponents();
        tampilkanKategori();
        tampilkanPostingan();
        tampilkanCmbJenisPostingan();
        tampilkanCmbKategori();
        kosongkanKategori();
        kosongkanPostingan();
    }

    public void kosongkanPostingan(){
        txtIdPostingan.setText("");
        cmbKategori.setSelectedIndex(0);
        txtNamaBarang.setText("");
        txtLokasiKejadian.setText("");
        txtWaktuKejadian.setText("");
        cmbJenisPostingan.setSelectedIndex(0);
        txtDeskripsiBarang.setText("");
    }

    public void kosongkanKategori(){
        txtIdKategori.setText("");
        txtNamaKategori.setText("");
    }

    public void tampilkanPostingan(){
        String[] kolom = {"ID", "Kategori", "Barang", "Lokasi", "Waktu", "Jenis Postingan", "Deskripsi"};
        ArrayList<Postingan> list = new Postingan().getAll();
        Object rowData[] = new Object[7];

        tblPost.setModel(new DefaultTableModel(new Object[][] {}, kolom));

        for (int i = 0; i < list.size(); i++) {
            rowData[0] = list.get(i).getIdPostingan();
            rowData[1] = list.get(i).getKategori().getNamaKategori();
            rowData[2] = list.get(i).getNamaBarang();
            rowData[3] = list.get(i).getLokasiKejadian();
            rowData[4] = list.get(i).getWaktuKejadian();
            rowData[5] = list.get(i).getJenisPostingan();
            rowData[6] = list.get(i).getDekripsi();

            ((DefaultTableModel)tblPost.getModel()).addRow(rowData);
        }
    }

    public void tampilkanKategori(){
        String[] kolom = {"ID", "Nama"};
        ArrayList<Kategori> list = new Kategori().getAll();
        Object rowData[] = new Object[2];

        tblKat.setModel(new DefaultTableModel(new Object[][] {}, kolom));

        for (int i = 0; i < list.size(); i++) {
            rowData[0] = list.get(i).getIdKategori();
            rowData[1] = list.get(i).getNamaKategori();

            ((DefaultTableModel)tblKat.getModel()).addRow(rowData);
        }
    }

    public void tampilkanCmbKategori(){
        cmbKategori.setModel(new DefaultComboBoxModel(new Kategori().getAll().toArray()));
        cmbKategori.setRenderer(new javax.swing.DefaultListCellRenderer() {
            @Override
            public java.awt.Component getListCellRendererComponent(javax.swing.JList<?> list,
                    Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Kategori) {
                    setText(((Kategori) value).getNamaKategori());
                }
                return this;
            }
        });
    }
    
    public void tampilkanCmbJenisPostingan(){
        cmbJenisPostingan.setModel(new DefaultComboBoxModel<>(
                new String[]{"Hilang", "Ditemukan"}));
    }

    public void cari(String keyword){
        String[] kolom = {"ID", "Kategori", "Barang", "Lokasi", "Waktu", "Jenis Postingan", "Deskripsi"};
        ArrayList<Postingan> list = new Postingan().search(keyword);
        Object rowData[] = new Object[7];

        tblPost.setModel(new DefaultTableModel(new Object[][] {}, kolom));

        for (int i = 0; i < list.size(); i++) {
            rowData[0] = list.get(i).getIdPostingan();
            rowData[1] = list.get(i).getKategori().getNamaKategori();
            rowData[2] = list.get(i).getNamaBarang();
            rowData[3] = list.get(i).getLokasiKejadian();
            rowData[4] = list.get(i).getWaktuKejadian();
            rowData[5] = list.get(i).getJenisPostingan();
            rowData[6] = list.get(i).getDekripsi();

            ((DefaultTableModel)tblPost.getModel()).addRow(rowData);
        }
    }

    public void cariKat(String keyword){
        String[] kolom = {"ID", "Nama"};
        ArrayList<Kategori> list = new Kategori().search(keyword);
        Object rowData[] = new Object[2];

        tblKat.setModel(new DefaultTableModel(new Object[][] {}, kolom));

        for (int i = 0; i < list.size(); i++) {
            rowData[0] = list.get(i).getIdKategori();
            rowData[1] = list.get(i).getNamaKategori();

            ((DefaultTableModel)tblKat.getModel()).addRow(rowData);
        }
    }

    public void caribyKat(String keyword){
        String[] kolom = {"ID", "Kategori", "Barang", "Lokasi", "Waktu", "Jenis Postingan", "Deskripsi"};
        ArrayList<Postingan> list = new Postingan().searchByKat(keyword);
        Object rowData[] = new Object[7];

        tblPost.setModel(new DefaultTableModel(new Object[][] {}, kolom));

        for (int i = 0; i < list.size(); i++) {
            rowData[0] = list.get(i).getIdPostingan();
            rowData[1] = list.get(i).getKategori().getNamaKategori();
            rowData[2] = list.get(i).getNamaBarang();
            rowData[3] = list.get(i).getLokasiKejadian();
            rowData[4] = list.get(i).getWaktuKejadian();
            rowData[5] = list.get(i).getJenisPostingan();
            rowData[6] = list.get(i).getDekripsi();

            ((DefaultTableModel)tblPost.getModel()).addRow(rowData);
        }
    }


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        cmbKategori = new javax.swing.JComboBox<>();
        txtNamaBarang = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtDeskripsiBarang = new javax.swing.JTextArea();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtLokasiKejadian = new javax.swing.JTextField();
        txtWaktuKejadian = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        cmbJenisPostingan = new javax.swing.JComboBox<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblPost = new javax.swing.JTable();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        btnSimpan = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblKat = new javax.swing.JTable();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        txtNamaKategori = new javax.swing.JTextField();
        txtIdKategori = new javax.swing.JTextField();
        btnHapusKat = new javax.swing.JButton();
        btnCariKat = new javax.swing.JButton();
        txtCariKat = new javax.swing.JTextField();
        btnSimpanKat = new javax.swing.JButton();
        txtIdPostingan = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Postingan");

        jLabel2.setText("Nama Barang");

        jLabel3.setText("Deskripsi Barang");

        jLabel4.setText("Kategori");

        cmbKategori.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbKategori.addActionListener(this::cmbKategoriActionPerformed);


        txtDeskripsiBarang.setColumns(20);
        txtDeskripsiBarang.setRows(5);
        jScrollPane1.setViewportView(txtDeskripsiBarang);

        jLabel5.setText("Lokasi Kejadian");

        jLabel6.setText("Waktu Kejadian");

        jLabel7.setText("Jenis Postingan");

        cmbJenisPostingan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbJenisPostingan.addActionListener(this::cmbJenisPostinganActionPerformed);

        tblPost.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tblPost.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblPostMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblPost);

        jLabel8.setText("Id Postingan");

        jLabel9.setText("YY/MM/DD");

        btnSimpan.setText("SImpan");
        btnSimpan.addActionListener(this::btnSimpanActionPerformed);

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(this::btnHapusActionPerformed);


        btnCari.setText("Cari");
        btnCari.addActionListener(this::btnCariActionPerformed);

        tblKat.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tblKat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblKatMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tblKat);

        jLabel10.setText("Kategori");

        jLabel11.setText("Id Kategori");

        jLabel12.setText("Nama Kategori");

        txtNamaKategori.addActionListener(this::txtNamaKategoriActionPerformed);

        txtIdKategori.addActionListener(this::txtIdKategoriActionPerformed);

        btnHapusKat.setText("Hapus");
        btnHapusKat.addActionListener(this::btnHapusKatActionPerformed);

        btnCariKat.setText("Cari");
        btnCariKat.addActionListener(this::btnCariKatActionPerformed);

      

        btnSimpanKat.setText("Simpan");
        btnSimpanKat.addActionListener(this::btnSimpanKatActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(114, 114, 114)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel10)
                        .addGap(193, 193, 193))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnSimpan)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnHapus)
                                .addGap(18, 18, 18)
                                .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnCari))
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 742, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 16, Short.MAX_VALUE))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(jLabel2)
                            .addComponent(jLabel5)
                            .addComponent(jLabel8))
                        .addGap(34, 34, 34)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtIdPostingan, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtNamaBarang, javax.swing.GroupLayout.DEFAULT_SIZE, 177, Short.MAX_VALUE)
                                .addComponent(txtLokasiKejadian)
                                .addComponent(cmbKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                            .addComponent(jLabel3))
                        .addGap(28, 28, 28)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbJenisPostingan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtWaktuKejadian, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel9)))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 45, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel12)
                            .addComponent(jLabel11))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtIdKategori, javax.swing.GroupLayout.DEFAULT_SIZE, 198, Short.MAX_VALUE)
                            .addComponent(txtNamaKategori)))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(btnHapusKat)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(txtCariKat)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(btnCariKat))
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 329, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnSimpanKat))
                .addGap(46, 46, 46))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel10))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(txtIdPostingan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(cmbKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtNamaBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(txtLokasiKejadian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(txtWaktuKejadian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(cmbJenisPostingan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnHapusKat)
                            .addComponent(btnCariKat)
                            .addComponent(txtCariKat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnSimpanKat)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel11)
                            .addComponent(txtIdKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel12)
                            .addComponent(txtNamaKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnSimpan)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnHapus)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCari))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbKategoriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbKategoriActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbKategoriActionPerformed
    private void cmbJenisPostinganActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbJenisPostinganActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbJenisPostinganActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        Postingan postingan = new Postingan();
        postingan.setIdPostingan(Integer.parseInt(txtIdPostingan.getText()));
        postingan.setKategori((Kategori)cmbKategori.getSelectedItem());
        postingan.setNamaBarang(txtNamaBarang.getText());
        postingan.setWaktuKejadian(txtWaktuKejadian.getText());
        postingan.setJenisPostingan((String)cmbJenisPostingan.getSelectedItem());
        postingan.setLokasiKejadian(txtLokasiKejadian.getText());
        postingan.setDekripsi(txtDeskripsiBarang.getText());
        postingan.save();
        
        txtIdPostingan.setText(Integer.toString(postingan.getIdPostingan()));

        tampilkanPostingan();
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        DefaultTableModel model = (DefaultTableModel)tblPost.getModel();
        int row = tblPost.getSelectedRow();

        Postingan postingan = new Postingan().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));
        postingan.delete();
        kosongkanPostingan();
        tampilkanPostingan();
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        cari(txtCari.getText());
    }//GEN-LAST:event_btnCariActionPerformed

    private void btnHapusKatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusKatActionPerformed
        DefaultTableModel model = (DefaultTableModel)tblKat.getModel();
        int row = tblKat.getSelectedRow();

        Kategori kategori = new Kategori().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));
        kategori.delete();
        kosongkanKategori();
        tampilkanKategori();
    }//GEN-LAST:event_btnHapusKatActionPerformed

    private void btnSimpanKatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanKatActionPerformed
        Kategori kategori = new Kategori();
        kategori.setIdKategori(Integer.parseInt(txtIdKategori.getText()));
        kategori.setNamaKategori(txtNamaKategori.getText());
        kategori.save();

        txtIdKategori.setText(Integer.toString(kategori.getIdKategori()));

        tampilkanKategori();
    }//GEN-LAST:event_btnSimpanKatActionPerformed

    private void btnCariKatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariKatActionPerformed
        cariKat(txtCariKat.getText());
    }//GEN-LAST:event_btnCariKatActionPerformed

    private void txtIdKategoriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdKategoriActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdKategoriActionPerformed

    private void txtNamaKategoriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNamaKategoriActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNamaKategoriActionPerformed

    private void tblPostMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblPostMouseClicked
        DefaultTableModel model = (DefaultTableModel)tblPost.getModel();
        int row = tblPost.getSelectedRow();
        Postingan postingan = new Postingan();

        postingan = postingan.getById(Integer.parseInt(model.getValueAt(row, 0).toString()));

        txtIdPostingan.setText(String.valueOf(postingan.getIdPostingan()));
        cmbKategori.setSelectedItem(postingan.getKategori());
        txtNamaBarang.setText(postingan.getNamaBarang());
        txtLokasiKejadian.setText(postingan.getLokasiKejadian());
        txtWaktuKejadian.setText(postingan.getWaktuKejadian());
        String jenis = postingan.getJenisPostingan();
        for (int i = 0; i < cmbJenisPostingan.getItemCount(); i++) {
            if (cmbJenisPostingan.getItemAt(i).equalsIgnoreCase(jenis)) {
                cmbJenisPostingan.setSelectedIndex(i);
                break;
            }
        }
        txtDeskripsiBarang.setText(postingan.getDekripsi());
    }//GEN-LAST:event_tblPostMouseClicked

    private void tblKatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblKatMouseClicked
        DefaultTableModel model = (DefaultTableModel)tblKat.getModel();
        int row = tblKat.getSelectedRow();
        Kategori kategori = new Kategori();

        kategori = kategori.getById(Integer.parseInt(model.getValueAt(row, 0).toString()));

        txtIdKategori.setText(String.valueOf(kategori.getIdKategori()));
        txtNamaKategori.setText(kategori.getNamaKategori());

        caribyKat(kategori.getNamaKategori());
    }//GEN-LAST:event_tblKatMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FrmPostinganKategori().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnCariKat;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnHapusKat;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnSimpanKat;
    private javax.swing.JComboBox<String> cmbJenisPostingan;
    private javax.swing.JComboBox<String> cmbKategori;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable tblKat;
    private javax.swing.JTable tblPost;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtCariKat;
    private javax.swing.JTextArea txtDeskripsiBarang;
    private javax.swing.JTextField txtIdKategori;
    private javax.swing.JTextField txtIdPostingan;
    private javax.swing.JTextField txtLokasiKejadian;
    private javax.swing.JTextField txtNamaBarang;
    private javax.swing.JTextField txtNamaKategori;
    private javax.swing.JTextField txtWaktuKejadian;
    // End of variables declaration//GEN-END:variables
}
