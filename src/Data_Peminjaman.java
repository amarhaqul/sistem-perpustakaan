/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author user
 */
import javax.swing.JOptionPane;
import com.mysql.jdbc.*;
import java.sql.SQLException;
import com.toedter.calendar.JDateChooser;
import java.awt.Image;
import java.text.SimpleDateFormat;
import javax.swing.table.DefaultTableModel;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.*;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class Data_Peminjaman extends javax.swing.JFrame {

    /**
     * Creates new form Data_Peminjaman
     */
     private void tampilkanGambar() {
    // Pastikan label sudah punya ukuran valid
    ImageIcon icon = new ImageIcon(getClass().getResource("/Img/Logo UNESA Warna PNG.png"));
    Image img = icon.getImage();

    // Resize gambar sesuai ukuran jLabel2
    Image resizedImg = img.getScaledInstance(jLabel8.getWidth(), jLabel8.getHeight(), Image.SCALE_SMOOTH);
    jLabel8.setIcon(new ImageIcon(resizedImg));
    
}
     private void loadNIM() {
    try {
        String sql = "SELECT nis FROM data_anggota";
        PreparedStatement pst = Koneksi_db.conn.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();
        
        CmbNim.removeAllItems(); // bersihkan dulu
        while(rs.next()) {
            CmbNim.addItem(rs.getString("nis"));
        }
    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal load NIM: " + e.getMessage());
    }
}

private void loadKodeBuku() {
    try {
        String sql = "SELECT kode_buku FROM data_buku";
        PreparedStatement pst = Koneksi_db.conn.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();
        
        CmbKodeBuku.removeAllItems(); // bersihkan dulu
        while(rs.next()) {
            CmbKodeBuku.addItem(rs.getString("kode_buku"));
        }
    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal load Kode Buku: " + e.getMessage());
    }
}

    public Data_Peminjaman() {
        initComponents();
          // Membuat frame fullscreen
    this.setExtendedState(JFrame.MAXIMIZED_BOTH); // Memaksimalkan jendela
    this.setLocationRelativeTo(null);             // Menengahkan tampilanmau
    Koneksi_db.getConnection();     // Tambahkan baris ini
    Koneksi_db.openConnection();    // Atau gunakan sesuai method di kelas Koneksi_db
    loadNIM();
    loadKodeBuku();
    refreshData();
    BtnEdit.setEnabled(false);
   this.addComponentListener(new java.awt.event.ComponentAdapter() {
    @Override
    public void componentShown(java.awt.event.ComponentEvent evt) {
        tampilkanGambar(); // saat form pertama kali muncul
    }

    @Override
    public void componentResized(java.awt.event.ComponentEvent evt) {
        tampilkanGambar(); // saat ukuran frame berubah
    }
});

        setTitle("FORM DATA PEMINJAMAN");
        this.setLocation(200, 100);
        Koneksi_db.getConnection();
        Koneksi_db.openConnection();
        refreshData();
        BtnEdit.setEnabled(false);
    }
    
    private void SimpanPeminjaman(){
        String sql="Insert into data_peminjaman Values(?,?,?,?,?,?)";       
        try{
            PreparedStatement st = Koneksi_db.conn.prepareStatement(sql);
            Koneksi_db.conn.prepareStatement(sql);
            
            st.setString(1, CmbNim.getSelectedItem().toString());
            st.setString(2, TxtNama.getText());
            st.setString(3, CmbKodeBuku.getSelectedItem().toString());
            st.setString(4, TxtNamBuk.getText());
            String tanggal1 = new SimpleDateFormat("yyyy-MM-dd").format(TanggalPinjam.getDate());
            st.setString(5, tanggal1);
            String tanggal2 = new SimpleDateFormat("yyyy-MM-dd").format(TanggalKembali.getDate());
            st.setString(6, tanggal2);
            st.execute();
                JOptionPane.showMessageDialog(null, "Data Berhasil disimpan");
        }catch (SQLException e){
           JOptionPane.showMessageDialog(null, e);
           System.out.println(e);
        }
    }
    private void editPeminjaman(){
        String sql = "UPDATE data_peminjaman SET Nim=?, nama=?, Kode_Buku=?, Nama_Buku=?, Tanggal_Pinjam=?, Tanggal_Kembali=? WHERE Nim=?";
         try{
            PreparedStatement st = Koneksi_db.conn.prepareStatement(sql);
            Koneksi_db.conn.prepareStatement(sql);
            
            st.setString(1, CmbNim.getSelectedItem().toString());
            st.setString(2, TxtNama.getText());
            st.setString(3, CmbKodeBuku.getSelectedItem().toString());
            st.setString(4, TxtNamBuk.getText());
            String tanggal1 = new SimpleDateFormat("yyyy-MM-dd").format(TanggalPinjam.getDate());
            st.setString(5, tanggal1);
            String tanggal2 = new SimpleDateFormat("yyyy-MM-dd").format(TanggalKembali.getDate());
            st.setString(6, tanggal2);
            st.setString(7, CmbNim.getSelectedItem().toString());
            st.execute();
                JOptionPane.showMessageDialog(null, "Data Berhasil disimpan");
        }catch (SQLException e){
           JOptionPane.showMessageDialog(null, e);
           System.out.println(e);
        }
    }
    
    private void hapusPeminjaman(String NIM){
    String sql = "DELETE FROM data_peminjaman WHERE Nim=?";
    try {
        PreparedStatement st = Koneksi_db.conn.prepareStatement(sql);
        st.setString(1, NIM);
        st.executeUpdate();
        JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
    }
    
    private void tampilData(String NIM){
        try {
        String sql = "SELECT * FROM data_peminjaman WHERE Nim=?";
        PreparedStatement st = Koneksi_db.conn.prepareStatement(sql);
        st.setString(1, NIM);
        ResultSet rs = st.executeQuery();

        if (rs.next()) {
            CmbNim.setSelectedItem(rs.getString("Nim"));
            TxtNama.setText(rs.getString("nama"));
            CmbKodeBuku.setSelectedItem(rs.getString("Kode_Buku"));
            TxtNamBuk.setText(rs.getString("Nama_Buku"));
            TanggalPinjam.setDate(rs.getDate("Tanggal_Pinjam"));
            TanggalKembali.setDate(rs.getDate("Tanggal_Kembali"));
            JOptionPane.showMessageDialog(null, "Data Ditemukan");
            BtnEdit.setEnabled(true);
        } else {
            JOptionPane.showMessageDialog(null, "Data Tidak Ditemukan");
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
    }
    
    public void refreshData(){
        Statement st;
        ResultSet rs;
        try{
            String sql="SELECT * FROM `data_peminjaman` order by Nim ASC";
             st = Koneksi_db.conn.createStatement(
            ResultSet.TYPE_SCROLL_INSENSITIVE, 
            ResultSet.CONCUR_READ_ONLY
             );
            st.execute(sql);
            rs = st.getResultSet();
            String[]Header=
            {"Nim","nama","Kode_Buku","Nama_Buku","Tanggl_Pinjam","Tanggal_Kembali"};
            int baris=0;
            rs.beforeFirst();
            while(rs.next()){
                baris = rs.getRow();
            }
            Object[][] dttbl = new Object[baris][6];
            rs.beforeFirst();
            int curbaris=0;
            while(rs.next()){
                dttbl[curbaris][0]=rs.getString("Nim");
                dttbl[curbaris][1]=rs.getString("nama");
                dttbl[curbaris][2]=rs.getString("Kode_Buku");
                dttbl[curbaris][3]=rs.getString("Nama_Buku");
                dttbl[curbaris][4]=rs.getString("Tanggal_Pinjam");
                dttbl[curbaris][5]=rs.getString("Tanggal_Kembali");
                curbaris++;
            }
            TabelPeminjaman.setModel(new DefaultTableModel(dttbl,Header));
        } catch(java.sql.SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    private void clearData(){
        CmbNim.setSelectedIndex(-1);
        TxtNama.setText("");
        CmbKodeBuku.setSelectedIndex(-1);
        TxtNamBuk.setText("");
        CmbNim.requestFocus();
        BtnEdit.setEnabled(false);
        CmbNim.setEnabled(true);
    }
    
    void Keluar(){
        int jawab = javax.swing.JOptionPane.showConfirmDialog(null, "Kamu yakin ingin keluar", "Konfirmasi", javax.swing.JOptionPane.YES_NO_OPTION);
        if (jawab==0) this.dispose();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        TxtNama = new javax.swing.JTextField();
        TxtNamBuk = new javax.swing.JTextField();
        TanggalPinjam = new com.toedter.calendar.JDateChooser();
        TanggalKembali = new com.toedter.calendar.JDateChooser();
        jScrollPane1 = new javax.swing.JScrollPane();
        TabelPeminjaman = new javax.swing.JTable();
        BtnTambah = new javax.swing.JButton();
        BtnEdit = new javax.swing.JButton();
        BtnHapus = new javax.swing.JButton();
        BtnCari = new javax.swing.JButton();
        BtnKeluar = new javax.swing.JButton();
        CmbNim = new javax.swing.JComboBox<>();
        CmbKodeBuku = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(128, 0, 0));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("DATA PEMNJAMAN BUKU UNESA");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 20, 670, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("NIM :");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(21, 98, 60, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("NAMA :");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(21, 132, -1, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("KODE BUKU :");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(21, 166, -1, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("NAMA BUKU :");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(21, 202, -1, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("TANGGAL PINJAM :");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 240, -1, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("TANGGAL KEMBALI :");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 280, -1, -1));

        TxtNama.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtNamaActionPerformed(evt);
            }
        });
        jPanel1.add(TxtNama, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 130, 310, -1));

        TxtNamBuk.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtNamBukActionPerformed(evt);
            }
        });
        jPanel1.add(TxtNamBuk, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 200, 304, -1));
        jPanel1.add(TanggalPinjam, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 240, 170, -1));
        jPanel1.add(TanggalKembali, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 280, 170, -1));

        TabelPeminjaman.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(TabelPeminjaman);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(111, 343, 1030, 130));

        BtnTambah.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        BtnTambah.setText("TAMBAH");
        BtnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnTambahActionPerformed(evt);
            }
        });
        jPanel1.add(BtnTambah, new org.netbeans.lib.awtextra.AbsoluteConstraints(608, 195, -1, 30));

        BtnEdit.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        BtnEdit.setText("EDIT");
        BtnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEditActionPerformed(evt);
            }
        });
        jPanel1.add(BtnEdit, new org.netbeans.lib.awtextra.AbsoluteConstraints(725, 195, -1, 30));

        BtnHapus.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        BtnHapus.setText("HAPUS");
        BtnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnHapusActionPerformed(evt);
            }
        });
        jPanel1.add(BtnHapus, new org.netbeans.lib.awtextra.AbsoluteConstraints(815, 195, -1, 30));

        BtnCari.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        BtnCari.setText("CARI");
        BtnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCariActionPerformed(evt);
            }
        });
        jPanel1.add(BtnCari, new org.netbeans.lib.awtextra.AbsoluteConstraints(916, 195, -1, 30));

        BtnKeluar.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        BtnKeluar.setText("KELUAR");
        BtnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKeluarActionPerformed(evt);
            }
        });
        jPanel1.add(BtnKeluar, new org.netbeans.lib.awtextra.AbsoluteConstraints(606, 256, 380, 35));

        CmbNim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CmbNimActionPerformed(evt);
            }
        });
        jPanel1.add(CmbNim, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 100, 190, -1));

        CmbKodeBuku.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CmbKodeBukuActionPerformed(evt);
            }
        });
        jPanel1.add(CmbKodeBuku, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 170, 190, -1));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/Logo UNESA Warna PNG.png"))); // NOI18N
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1250, 610));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1250, 620));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TxtNamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtNamaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtNamaActionPerformed

    private void TxtNamBukActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtNamBukActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtNamBukActionPerformed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        // TODO add your handling code here:
         String strInput = JOptionPane.showInputDialog("Silahkan Masukkan Nim");
        hapusPeminjaman(strInput);
            if(strInput.isEmpty() == false) {
                int jawab = javax.swing.JOptionPane.showConfirmDialog(null, "Kamu yakin ingin dihapus", "Konfirmasi", javax.swing.JOptionPane.YES_NO_OPTION);
                if (jawab==0){               
                }
                JOptionPane.showMessageDialog(null, "Data berhasil di hapus");
                refreshData();
                clearData();
            }
    }//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        // TODO add your handling code here:
        String strInput = JOptionPane.showInputDialog("Silahkan Masukkan Nim");
        CmbNim.setEnabled(false);
        tampilData(strInput);
    }//GEN-LAST:event_BtnCariActionPerformed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        // TODO add your handling code here:
         Keluar();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTambahActionPerformed
        // TODO add your handling code here:
        SimpanPeminjaman();
        this.requestFocus();
        refreshData();
        clearData();
    }//GEN-LAST:event_BtnTambahActionPerformed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        // TODO add your handling code here:
        editPeminjaman();
        refreshData();
    }//GEN-LAST:event_BtnEditActionPerformed

    private void CmbNimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CmbNimActionPerformed

    try {
        String sql = "SELECT nama FROM data_anggota WHERE nis=?";
        PreparedStatement pst = Koneksi_db.conn.prepareStatement(sql);
        pst.setString(1, CmbNim.getSelectedItem().toString());
        ResultSet rs = pst.executeQuery();
        if (rs.next()) {
            TxtNama.setText(rs.getString("nama"));
        }
    } catch (Exception e) {
        // log error
    }

    // TODO add your handling code here:
    }//GEN-LAST:event_CmbNimActionPerformed

    private void CmbKodeBukuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CmbKodeBukuActionPerformed

    try {
        String sql = "SELECT `Judul Buku` FROM data_buku WHERE kode_buku=?";
        PreparedStatement pst = Koneksi_db.conn.prepareStatement(sql);
        pst.setString(1, CmbKodeBuku.getSelectedItem().toString());
        ResultSet rs = pst.executeQuery();
        if (rs.next()) {
            TxtNamBuk.setText(rs.getString("Judul Buku"));
        }
    } catch (Exception e) {
        // log error
    }

    // TODO add your handling code here:
    }//GEN-LAST:event_CmbKodeBukuActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Data_Peminjaman.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Data_Peminjaman.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Data_Peminjaman.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Data_Peminjaman.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Data_Peminjaman().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnCari;
    private javax.swing.JButton BtnEdit;
    private javax.swing.JButton BtnHapus;
    private javax.swing.JButton BtnKeluar;
    private javax.swing.JButton BtnTambah;
    private javax.swing.JComboBox<String> CmbKodeBuku;
    private javax.swing.JComboBox<String> CmbNim;
    private javax.swing.JTable TabelPeminjaman;
    private com.toedter.calendar.JDateChooser TanggalKembali;
    private com.toedter.calendar.JDateChooser TanggalPinjam;
    private javax.swing.JTextField TxtNamBuk;
    private javax.swing.JTextField TxtNama;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
