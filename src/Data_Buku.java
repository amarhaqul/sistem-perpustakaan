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

   
public class Data_Buku extends javax.swing.JFrame {

    /**
     * Creates new form Data_Buku
     */
     private void tampilkanGambar() {
    // Pastikan label sudah punya ukuran valid
    ImageIcon icon = new ImageIcon(getClass().getResource("/Img/Logo UNESA Warna PNG.png"));
    Image img = icon.getImage();

    // Resize gambar sesuai ukuran jLabel2
    Image resizedImg = img.getScaledInstance(jLabel2.getWidth(), jLabel2.getHeight(), Image.SCALE_SMOOTH);
    jLabel2.setIcon(new ImageIcon(resizedImg));
}

    public Data_Buku() {
        initComponents();
          // Membuat frame fullscreen
    this.setExtendedState(JFrame.MAXIMIZED_BOTH); // Memaksimalkan jendela
    this.setLocationRelativeTo(null);             // Menengahkan tampilanmau
        setTitle("FORM DATA BUKU");
        this.setLocation(200, 100);
        Koneksi_db.getConnection();
        Koneksi_db.openConnection();
        refreshBuku();
        BtnEdit.setEnabled(false);
    }

private boolean isKodeBukuSudahAda(String kodeBuku) {
    String sql = "SELECT COUNT(*) FROM data_buku WHERE Kode_Buku=?";
    try {
        PreparedStatement st = Koneksi_db.conn.prepareStatement(sql);
        st.setString(1, kodeBuku);
        ResultSet rs = st.executeQuery();
        if (rs.next()) {
            return rs.getInt(1) > 0;
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error saat cek kode buku: " + e.getMessage());
    }
    return false;
}

    private void SimpanBuku() {
    String kodeBuku = TxtKode.getText();

    // Cek duplikasi sebelum menyimpan
    if (isKodeBukuSudahAda(kodeBuku)) {
        JOptionPane.showMessageDialog(null, "Kode Buku sudah terdaftar! Gunakan kode lain.");
        TxtKode.requestFocus();
        return; // hentikan proses penyimpanan
    }

    String sql = "INSERT INTO data_buku VALUES (?, ?, ?, ?, ?)";
    try {
        PreparedStatement st = Koneksi_db.conn.prepareStatement(sql);

        st.setString(1, kodeBuku);
        st.setString(2, TxtJudul.getText());
        st.setString(3, TxtPengarang.getText());
        st.setString(4, TxtPenerbit.getText());

        String tanggal = new SimpleDateFormat("yyyy-MM-dd").format(TahunTerbit.getDate());
        st.setString(5, tanggal);

        st.execute();
        JOptionPane.showMessageDialog(null, "Data Berhasil disimpan");

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat menyimpan: " + e.getMessage());
    }
}

    private void editBuku() {
        String sql = "UPDATE data_buku SET Kode_Buku=?, `Judul Buku`=?, Pengarang=?, Penerbit=?, Tahun_Terbit=? WHERE Kode_Buku=?";

    try {
        PreparedStatement st = Koneksi_db.conn.prepareStatement(sql);
        
        st.setString(1, TxtKode.getText());
        st.setString(2, TxtJudul.getText());
        st.setString(3, TxtPengarang.getText());
        st.setString(4, TxtPenerbit.getText());
        String tanggal = new SimpleDateFormat("yyyy-MM-dd").format(TahunTerbit.getDate());
        st.setString(5, tanggal);     
        st.setString(6, TxtKode.getText()); // WHERE nis = ?
        int updated = st.executeUpdate();
        if (updated > 0) {
            JOptionPane.showMessageDialog(null, "Data berhasil diperbarui");
        } else {
            JOptionPane.showMessageDialog(null, "Data tidak ditemukan atau tidak berubah");
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error saat update: " + e.getMessage());
        System.out.println(e);
    }
    }
    
    private void hapusBuku(String KODE){
         String sql = "DELETE FROM data_buku WHERE Kode_Buku=?";
    try {
        PreparedStatement st = Koneksi_db.conn.prepareStatement(sql);
        st.setString(1, KODE);
        st.executeUpdate();
        JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
    }
    
    private void tampilanBuku(String KODE){
        try {
        String sql = "SELECT * FROM data_buku WHERE Kode_Buku=?";
        PreparedStatement st = Koneksi_db.conn.prepareStatement(sql);
        st.setString(1, KODE);
        ResultSet rs = st.executeQuery();

        if (rs.next()) {
            TxtKode.setText(rs.getString("Kode_Buku"));
            TxtJudul.setText(rs.getString("Judul Buku"));
            TxtPengarang.setText(rs.getString("Pengarang"));
            TxtPenerbit.setText(rs.getString("Penerbit"));
            TahunTerbit.setDate(rs.getDate("Tahun_Terbit"));
            JOptionPane.showMessageDialog(null, "Data Ditemukan");
            BtnEdit.setEnabled(true);
        } else {
            JOptionPane.showMessageDialog(null, "Data Tidak Ditemukan");
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
    }
    
    public void refreshBuku(){
         Statement st;
        ResultSet rs;
        try{
            String sql="SELECT * FROM `data_buku` order by Kode_Buku ASC";
             st = Koneksi_db.conn.createStatement(
            ResultSet.TYPE_SCROLL_INSENSITIVE, 
            ResultSet.CONCUR_READ_ONLY
             );
            st.execute(sql);
            rs = st.getResultSet();
            String[]Header=
            {"Kode_Buku","Judul Buku","Pengarang","Penerbit","Tahun_Terbit"};
            int baris=0;
            rs.beforeFirst();
            while(rs.next()){
                baris = rs.getRow();
            }
            Object[][] dttbl = new Object[baris][5];
            rs.beforeFirst();
            int curbaris=0;
            while(rs.next()){
                dttbl[curbaris][0]=rs.getString("Kode_Buku");
                dttbl[curbaris][1]=rs.getString("Judul Buku");
                dttbl[curbaris][2]=rs.getString("Pengarang");
                dttbl[curbaris][3]=rs.getString("Penerbit");
                dttbl[curbaris][4]=rs.getString("Tahun_Terbit");
                curbaris++;
            }
            TableBuku.setModel(new DefaultTableModel(dttbl,Header));
        } catch(java.sql.SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    private void clearData(){
        TxtKode.setText("");
        TxtJudul.setText("");
        TxtPengarang.setText("");
        TxtPenerbit.setText("");
        TxtKode.requestFocus();
        BtnEdit.setEnabled(false);
        TxtKode.setEnabled(true);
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
        TxtKode = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        TxtJudul = new javax.swing.JTextField();
        TxtPengarang = new javax.swing.JTextField();
        TxtPenerbit = new javax.swing.JTextField();
        TahunTerbit = new com.toedter.calendar.JDateChooser();
        jScrollPane1 = new javax.swing.JScrollPane();
        TableBuku = new javax.swing.JTable();
        BtnKeluar = new javax.swing.JButton();
        BtnEdit = new javax.swing.JButton();
        BtnCari = new javax.swing.JButton();
        BtnHapus = new javax.swing.JButton();
        BtnTambah = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setIconImages(null);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(128, 0, 0));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("DATA BUKU PERPUSTAKAAN UNESA");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 40, 710, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Kode Buku :");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, 120, -1));

        TxtKode.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                TxtKodeFocusLost(evt);
            }
        });
        TxtKode.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtKodeActionPerformed(evt);
            }
        });
        jPanel1.add(TxtKode, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 140, 370, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Judul Buku :");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 166, -1, 30));

        jLabel4.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Pengarang :");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 200, -1, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Penerbit :");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 230, 100, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Tahun Terbit :");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 260, -1, 20));

        TxtJudul.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtJudulActionPerformed(evt);
            }
        });
        jPanel1.add(TxtJudul, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 170, 370, -1));

        TxtPengarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtPengarangActionPerformed(evt);
            }
        });
        jPanel1.add(TxtPengarang, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 200, 370, -1));

        TxtPenerbit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtPenerbitActionPerformed(evt);
            }
        });
        jPanel1.add(TxtPenerbit, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 230, 370, -1));
        jPanel1.add(TahunTerbit, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 262, 168, 20));

        TableBuku.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(TableBuku);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(95, 302, 1060, 220));

        BtnKeluar.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        BtnKeluar.setText("KELUAR");
        BtnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKeluarActionPerformed(evt);
            }
        });
        jPanel1.add(BtnKeluar, new org.netbeans.lib.awtextra.AbsoluteConstraints(446, 580, 359, 40));

        BtnEdit.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        BtnEdit.setText("EDIT");
        BtnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEditActionPerformed(evt);
            }
        });
        jPanel1.add(BtnEdit, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 170, 90, 30));

        BtnCari.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        BtnCari.setText("CARI");
        BtnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCariActionPerformed(evt);
            }
        });
        jPanel1.add(BtnCari, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 220, 90, 30));

        BtnHapus.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        BtnHapus.setText("HAPUS");
        BtnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnHapusActionPerformed(evt);
            }
        });
        jPanel1.add(BtnHapus, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 220, 90, 30));

        BtnTambah.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        BtnTambah.setText("TAMBAH");
        BtnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnTambahActionPerformed(evt);
            }
        });
        jPanel1.add(BtnTambah, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 170, 90, 30));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/Logo UNESA Warna PNG.png"))); // NOI18N
        jLabel8.setText("jLabel8");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 1260, 630));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -10, 1250, 640));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TxtKodeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtKodeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtKodeActionPerformed

    private void TxtJudulActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtJudulActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtJudulActionPerformed

    private void TxtPengarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtPengarangActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtPengarangActionPerformed

    private void TxtPenerbitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtPenerbitActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtPenerbitActionPerformed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        // TODO add your handling code here:
        editBuku();
        refreshBuku();
    }//GEN-LAST:event_BtnEditActionPerformed

    private void BtnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTambahActionPerformed
        // TODO add your handling code here:
      TxtKode.setEnabled(true); // Mengaktifkan kembali TxtKode
    SimpanBuku();
    this.requestFocus();
    refreshBuku();
    clearData();
    }//GEN-LAST:event_BtnTambahActionPerformed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        // TODO add your handling code here:
        String strInput = JOptionPane.showInputDialog("Silahkan Masukkan Kode_Buku");
        TxtKode.setEnabled(false);
        tampilanBuku(strInput);
    }//GEN-LAST:event_BtnCariActionPerformed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        // TODO add your handling code here:
         String strInput = JOptionPane.showInputDialog("Silahkan Masukkan Kode_Buku");
        hapusBuku(strInput);
            if(strInput.isEmpty() == false) {
                int jawab = javax.swing.JOptionPane.showConfirmDialog(null, "Kamu yakin ingin dihapus", "Konfirmasi", javax.swing.JOptionPane.YES_NO_OPTION);
                if (jawab==0){               
                }
                JOptionPane.showMessageDialog(null, "Data berhasil di hapus");
                refreshBuku();
                clearData();
            }
    }//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        // TODO add your handling code here:
        Keluar();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void TxtKodeFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_TxtKodeFocusLost

    String kode = TxtKode.getText();
    if (!kode.isEmpty() && isKodeBukuSudahAda(kode)) {
        JOptionPane.showMessageDialog(null, "Kode Buku sudah ada! Silakan ganti.");
        TxtKode.requestFocus();
    }

    // TODO add your handling code here:
    }//GEN-LAST:event_TxtKodeFocusLost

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
            java.util.logging.Logger.getLogger(Data_Buku.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Data_Buku.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Data_Buku.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Data_Buku.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Data_Buku().setVisible(true);
            }
        });
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnCari;
    private javax.swing.JButton BtnEdit;
    private javax.swing.JButton BtnHapus;
    private javax.swing.JButton BtnKeluar;
    private javax.swing.JButton BtnTambah;
    private javax.swing.JTable TableBuku;
    private com.toedter.calendar.JDateChooser TahunTerbit;
    private javax.swing.JTextField TxtJudul;
    private javax.swing.JTextField TxtKode;
    private javax.swing.JTextField TxtPenerbit;
    private javax.swing.JTextField TxtPengarang;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
