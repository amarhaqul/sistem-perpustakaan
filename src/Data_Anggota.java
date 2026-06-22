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
import java.awt.Image;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.*;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import java.io.File;
import java.nio.file.Path;

public class Data_Anggota extends javax.swing.JFrame {

    /**
     * Creates new form Data_Anggota
     */
     private void tampilkanGambar() {
    // Pastikan label sudah punya ukuran valid
    ImageIcon icon = new ImageIcon(getClass().getResource("/Img/Logo UNESA Warna PNG.png"));
    Image img = icon.getImage();

    // Resize gambar sesuai ukuran jLabel2
    Image resizedImg = img.getScaledInstance(jLabel7.getWidth(), jLabel7.getHeight(), Image.SCALE_SMOOTH);
    jLabel7.setIcon(new ImageIcon(resizedImg));
    
     // Saat frame sudah siap tampil, gambar baru di-resize
    this.addComponentListener(new java.awt.event.ComponentAdapter() {
        public void componentShown(java.awt.event.ComponentEvent evt) {
            tampilkanGambar();
        }
    });
}
 
    public Data_Anggota() {
        initComponents();
        Koneksi_db.openConnection();
        loadNIMtoComboBox();
          // Membuat frame fullscreen
    this.setExtendedState(JFrame.MAXIMIZED_BOTH); // Memaksimalkan jendela
    this.setLocationRelativeTo(null);             // Menengahkan tampilanmau
    
    this.addComponentListener(new java.awt.event.ComponentAdapter() {
        public void componentShown(java.awt.event.ComponentEvent evt) {
            tampilkanGambar();
        }
    });
        setTitle("FORM DATA ANGGOTA");
        this.setLocation(200, 100);
        Koneksi_db.getConnection();
        Koneksi_db.openConnection();
        refreshSiswa();
        BtnEdit.setEnabled(false);
    }
    private void loadNIMtoComboBox() {
    try {
        Connection conn = Koneksi_db.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT nis FROM data_anggota"); // ganti sesuai nama tabel

        while (rs.next()) {
            cmbNIM.addItem(rs.getString("nis"));
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal memuat data NIM: " + e.getMessage());
    }
}
    public class BarcodeGenerator {

    public static void generateBarcode(String nim, String filePath) {
        try {
            String data = nim; // NIM Mahasiswa
            String path = filePath; // contoh: "D:/barcode_nim.png"
            
            BitMatrix matrix = new MultiFormatWriter().encode(data, BarcodeFormat.CODE_128, 300, 100);
            Path outputPath = new File(path).toPath();
            MatrixToImageWriter.writeToPath(matrix, "PNG", outputPath);
            
            System.out.println("Barcode berhasil dibuat di: " + path);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
    private void SimpanSiswa(){
        String sql="Insert into data_anggota Values(?,?,?,?,?)";
        String jkel="";
        
        try{
            PreparedStatement st = Koneksi_db.conn.prepareStatement(sql);
            Koneksi_db.conn.prepareStatement(sql);
            
            st.setString(1, TxtNis.getText());
            st.setString(2, TxtNama.getText());
            if (RbLk.isSelected()==true)jkel="Laki-Laki";
                else
                    if(RbPr.isSelected()==true)jkel="Perempuan";
            st.setString(3, jkel);
            st.setString(4, TxtTelp.getText());
            st.setString(5, CmbKls.getSelectedItem().toString());
            st.execute();
                JOptionPane.showMessageDialog(null, "Data Berhasil disimpan");
        }catch (SQLException e){
           JOptionPane.showMessageDialog(null, e);
           System.out.println(e);
        }
        
    }
    
    //edit siswa
    private void editSiswa() {
    String sql = "UPDATE data_anggota SET nis=?, nama=?, `jenis kelamin`=?, telpon=?, kelas=? WHERE nis=?";

    try {
        PreparedStatement st = Koneksi_db.conn.prepareStatement(sql);
        String jkel = "";

        if (RbLk.isSelected()) {
            jkel = "Laki-Laki";
        } else if (RbPr.isSelected()) {
            jkel = "Perempuan";
        }

        st.setString(1, TxtNis.getText());
        st.setString(2, TxtNama.getText());
        st.setString(3, jkel);
        st.setString(4, TxtTelp.getText());
        st.setString(5, CmbKls.getSelectedItem().toString());
        st.setString(6, TxtNis.getText()); // WHERE nis = ?

        int updated = st.executeUpdate();

        if (updated > 0) {
            JOptionPane.showMessageDialog(null, "Data berhasil diperbarui");
        } else {
            JOptionPane.showMessageDialog(null, "Data tidak ditemukan atau tidak berubah");
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error saat update: " + e.getMessage());
    }
}

    //hapusSiswa
   private void hapusSiswa(String NIS) {
    String sql = "DELETE FROM data_anggota WHERE Nis=?";
    try {
        PreparedStatement st = Koneksi_db.conn.prepareStatement(sql);
        st.setString(1, NIS);
        st.executeUpdate();
        JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
}

private void cariDataBuku(String keyword) {
    Statement st;
    ResultSet rs;
    try {
        String sql = "SELECT * FROM data_buku WHERE " +
                     "kode_buku LIKE '%" + keyword + "%' OR " +
                     "judul LIKE '%" + keyword + "%' OR " +
                     "pengarang LIKE '%" + keyword + "%' OR " +
                     "penerbit LIKE '%" + keyword + "%' OR " +
                     "tahun_terbit LIKE '%" + keyword + "%' " +
                     "ORDER BY kode_buku ASC";
        
        st = Koneksi_db.conn.createStatement(
                ResultSet.TYPE_SCROLL_INSENSITIVE, 
                ResultSet.CONCUR_READ_ONLY
        );
        rs = st.executeQuery(sql);
        
        String[] Header = {"kode_buku", "judul", "pengarang", "penerbit", "tahun_terbit"};
        int baris = 0;
        rs.beforeFirst();
        while (rs.next()) {
            baris = rs.getRow();
        }

        Object[][] data = new Object[baris][5];
        rs.beforeFirst();
        int i = 0;
        while (rs.next()) {
            data[i][0] = rs.getString("kode_buku");
            data[i][1] = rs.getString("judul");
            data[i][2] = rs.getString("pengarang");
            data[i][3] = rs.getString("penerbit");
            data[i][4] = rs.getString("tahun_terbit");
            i++;
        }

        TblAnggota.setModel(new javax.swing.table.DefaultTableModel(data, Header));
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Pencarian buku gagal: " + e.getMessage());
    }
}

    //tampilData
    private void tampilData(String NIS) {
    try {
        String sql = "SELECT * FROM data_anggota WHERE nis=?";
        PreparedStatement st = Koneksi_db.conn.prepareStatement(sql);
        st.setString(1, NIS);
        ResultSet rs = st.executeQuery();

        if (rs.next()) {
            TxtNis.setText(rs.getString("nis"));
            TxtNama.setText(rs.getString("nama"));

            String jk = rs.getString("jenis kelamin");
            if (jk.equalsIgnoreCase("laki-laki")) {
                RbLk.setSelected(true);
            } else {
                RbPr.setSelected(true);
            }

            TxtTelp.setText(rs.getString("telpon"));
            CmbKls.setSelectedItem(rs.getString("kelas"));

            JOptionPane.showMessageDialog(null, "Data Ditemukan");
            BtnEdit.setEnabled(true);
        } else {
            JOptionPane.showMessageDialog(null, "Data Tidak Ditemukan");
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
}
    //refresh siswa
    public void refreshSiswa(){
        Statement st;
        ResultSet rs;
        try{
            String sql="SELECT * FROM `data_anggota` order by nis ASC";
             st = Koneksi_db.conn.createStatement(
            ResultSet.TYPE_SCROLL_INSENSITIVE, 
            ResultSet.CONCUR_READ_ONLY
             );
            st.execute(sql);
            rs = st.getResultSet();
            String[]Header=
            {"nis","nama","jenis kelamin","telpon","kelas"};
            int baris=0;
            rs.beforeFirst();
            while(rs.next()){
                baris = rs.getRow();
            }
            Object[][] dttbl = new Object[baris][5];
            rs.beforeFirst();
            int curbaris=0;
            while(rs.next()){
                dttbl[curbaris][0]=rs.getString("nis");
                dttbl[curbaris][1]=rs.getString("nama");
                dttbl[curbaris][2]=rs.getString("jenis kelamin");
                dttbl[curbaris][3]=rs.getString("telpon");
                dttbl[curbaris][4]=rs.getString("kelas");
                curbaris++;
            }
            TblAnggota.setModel(new DefaultTableModel(dttbl,Header));
        } catch(java.sql.SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    private void clearData(){
        TxtNis.setText("");
        TxtNama.setText("");
        Bgjk.clearSelection();
        TxtTelp.setText("");
        CmbKls.setSelectedIndex(-1);
        TxtNis.requestFocus();
        BtnEdit.setEnabled(false);
        TxtNis.setEnabled(true);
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

        Bgjk = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        TxtNama = new javax.swing.JTextField();
        TxtNis = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        RbPr = new javax.swing.JRadioButton();
        RbLk = new javax.swing.JRadioButton();
        jLabel5 = new javax.swing.JLabel();
        TxtTelp = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        CmbKls = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        TblAnggota = new javax.swing.JTable();
        BtnTambah = new javax.swing.JButton();
        BtnCari = new javax.swing.JButton();
        BtnEdit = new javax.swing.JButton();
        BtnKeluar = new javax.swing.JButton();
        BtnHapus = new javax.swing.JButton();
        lblBarcode = new javax.swing.JLabel();
        BtnBarcode = new javax.swing.JButton();
        txtpencarian = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        cmbNIM = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setMinimumSize(new java.awt.Dimension(1250, 620));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(128, 0, 0));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("DATA ANGGOTA PERPUSTAKAAN UNESA");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 20, 790, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Nis :");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 50, 30));

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Nama :");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, -1, 30));

        TxtNama.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtNamaActionPerformed(evt);
            }
        });
        jPanel1.add(TxtNama, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 140, 203, 30));

        TxtNis.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                TxtNisFocusLost(evt);
            }
        });
        TxtNis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtNisActionPerformed(evt);
            }
        });
        TxtNis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                TxtNisKeyReleased(evt);
            }
        });
        jPanel1.add(TxtNis, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 100, 203, 30));

        jLabel4.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Jenis  kelamin :");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 180, 160, -1));

        Bgjk.add(RbPr);
        RbPr.setFont(new java.awt.Font("Segoe UI Black", 1, 16)); // NOI18N
        RbPr.setForeground(new java.awt.Color(255, 255, 255));
        RbPr.setText("Perempuan");
        RbPr.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RbPrActionPerformed(evt);
            }
        });
        jPanel1.add(RbPr, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 180, 130, 30));

        Bgjk.add(RbLk);
        RbLk.setFont(new java.awt.Font("Segoe UI Black", 1, 16)); // NOI18N
        RbLk.setForeground(new java.awt.Color(255, 255, 255));
        RbLk.setText("Laki-Laki");
        RbLk.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RbLkActionPerformed(evt);
            }
        });
        jPanel1.add(RbLk, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 180, -1, 30));

        jLabel5.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Kelas :");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 260, 70, 30));

        TxtTelp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtTelpActionPerformed(evt);
            }
        });
        jPanel1.add(TxtTelp, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 220, 202, 30));

        jLabel6.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Telepon :");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 220, -1, 30));

        CmbKls.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "PTI A", "PTI B", "PTI C", "PTI D", "SI A", "SI B", "TI A", "TI B", "UMUM", "ADMINISTRATIF" }));
        CmbKls.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CmbKlsActionPerformed(evt);
            }
        });
        jPanel1.add(CmbKls, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 260, 100, 30));

        TblAnggota.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(TblAnggota);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 140, 640, 100));

        BtnTambah.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        BtnTambah.setText("Tambah");
        BtnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnTambahActionPerformed(evt);
            }
        });
        jPanel1.add(BtnTambah, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 460, 120, 40));

        BtnCari.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        BtnCari.setText("Cari");
        BtnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCariActionPerformed(evt);
            }
        });
        jPanel1.add(BtnCari, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 100, -1, 30));

        BtnEdit.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        BtnEdit.setText("Edit");
        BtnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEditActionPerformed(evt);
            }
        });
        jPanel1.add(BtnEdit, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 460, 120, 40));

        BtnKeluar.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        BtnKeluar.setText("Keluar");
        BtnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKeluarActionPerformed(evt);
            }
        });
        jPanel1.add(BtnKeluar, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 540, 500, 40));

        BtnHapus.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        BtnHapus.setText("Hapus");
        BtnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnHapusActionPerformed(evt);
            }
        });
        jPanel1.add(BtnHapus, new org.netbeans.lib.awtextra.AbsoluteConstraints(1070, 460, 120, 40));

        lblBarcode.setBackground(new java.awt.Color(255, 255, 255));
        lblBarcode.setForeground(new java.awt.Color(255, 255, 255));
        lblBarcode.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 5));
        jPanel1.add(lblBarcode, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 420, 310, 110));

        BtnBarcode.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        BtnBarcode.setText("Barcode");
        BtnBarcode.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBarcodeActionPerformed(evt);
            }
        });
        jPanel1.add(BtnBarcode, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 380, -1, 30));
        jPanel1.add(txtpencarian, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 100, 180, 30));

        jLabel8.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Barcode:");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 420, 130, 40));

        cmbNIM.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbNIMActionPerformed(evt);
            }
        });
        jPanel1.add(cmbNIM, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 380, 130, 30));

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/Logo UNESA Warna PNG.png"))); // NOI18N
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1250, 620));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1250, 620));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TxtTelpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtTelpActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtTelpActionPerformed

    private void RbLkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RbLkActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_RbLkActionPerformed

    private void RbPrActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RbPrActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_RbPrActionPerformed

    private void TxtNisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtNisActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtNisActionPerformed

    private void TxtNamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtNamaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtNamaActionPerformed

    private void CmbKlsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CmbKlsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CmbKlsActionPerformed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        // TODO add your handling code here:
        Keluar();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        // TODO add your handling code here:
        editSiswa();
        refreshSiswa();
    }//GEN-LAST:event_BtnEditActionPerformed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        // TODO add your handling code here:
        String strInput = JOptionPane.showInputDialog("Silahkan Masukkan nis");
        hapusSiswa(strInput);
            if(strInput.isEmpty() == false) {
                int jawab = javax.swing.JOptionPane.showConfirmDialog(null, "Kamu yakin ingin dihapus", "Konfirmasi", javax.swing.JOptionPane.YES_NO_OPTION);
                if (jawab==0){               
                }
                JOptionPane.showMessageDialog(null, "Data berhasil di hapus");
                refreshSiswa();
                clearData();
            }
    }//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        // TODO add your handling code here:
         String keyword = txtpencarian.getText().trim();
    if (!keyword.isEmpty()) {
        tampilData(keyword); // atau cariData(keyword);
    } else {
        JOptionPane.showMessageDialog(this, "Masukkan kata kunci pencarian terlebih dahulu.");
    }

    }//GEN-LAST:event_BtnCariActionPerformed

    private void BtnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTambahActionPerformed
        // TODO add your handling code here:
        SimpanSiswa();
        this.requestFocus();
        refreshSiswa();
        clearData();
    }//GEN-LAST:event_BtnTambahActionPerformed

    private void TxtNisFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_TxtNisFocusLost
     try {
        String sql = "SELECT * FROM data_anggota WHERE nis = ?";
        PreparedStatement pst = Koneksi_db.conn.prepareStatement(sql);
        pst.setString(1, TxtNis.getText());
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            JOptionPane.showMessageDialog(null, "NIS sudah terdaftar!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            TxtNis.setText(""); // kosongkan isian
            TxtNis.requestFocus(); // kembalikan fokus
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Terjadi kesalahan: " + e.getMessage());
    }
  // TODO add your handling code here:
    }//GEN-LAST:event_TxtNisFocusLost

    private void TxtNisKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxtNisKeyReleased

    try {
        String sql = "SELECT * FROM data_anggota WHERE nis = ?";
        PreparedStatement pst = Koneksi_db.conn.prepareStatement(sql);
        pst.setString(1, TxtNis.getText());
        ResultSet rs = pst.executeQuery();
    } catch (SQLException e) {
        System.out.println("Error cek NIS: " + e);
    }

    // TODO add your handling code here:
    }//GEN-LAST:event_TxtNisKeyReleased

    private void BtnBarcodeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBarcodeActionPerformed
     try {
       String nim = cmbNIM.getSelectedItem().toString();

        // 1. Buat folder jika belum ada
        String folderName = "barcode_output";
        File folder = new File(folderName);
        if (!folder.exists()) {
            folder.mkdir();
        }

        // 2. Path untuk menyimpan barcode
        String path = folderName + "/" + nim + ".png";

        // 3. Panggil fungsi generate barcode
        BarcodeGenerator.generateBarcode(nim, path);

        // 4. Tampilkan ke JLabel
        ImageIcon icon = new ImageIcon(path);
        Image img = icon.getImage().getScaledInstance(lblBarcode.getWidth(), lblBarcode.getHeight(), Image.SCALE_SMOOTH);
        lblBarcode.setIcon(new ImageIcon(img));

        JOptionPane.showMessageDialog(this, "Barcode berhasil disimpan dan ditampilkan.");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal generate barcode: " + e.getMessage());
    }

   // TODO add your handling code here:
    }//GEN-LAST:event_BtnBarcodeActionPerformed

    private void cmbNIMActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbNIMActionPerformed
     String nim = cmbNIM.getSelectedItem().toString();
    String folderName = "Img"; // nama folder untuk menyimpan gambar barcode
    String path = folderName + "/" + nim + ".png";

    File file = new File(path);
    if (file.exists()) {
        ImageIcon icon = new ImageIcon(path);
        Image img = icon.getImage().getScaledInstance(lblBarcode.getWidth(), lblBarcode.getHeight(), Image.SCALE_SMOOTH);
        lblBarcode.setIcon(new ImageIcon(img));
    } else {
        lblBarcode.setIcon(null); // Kosongkan label jika barcode belum tersedia
    }
    // TODO add your handling code here:
    }//GEN-LAST:event_cmbNIMActionPerformed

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
            java.util.logging.Logger.getLogger(Data_Anggota.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Data_Anggota.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Data_Anggota.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Data_Anggota.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Data_Anggota().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup Bgjk;
    private javax.swing.JButton BtnBarcode;
    private javax.swing.JButton BtnCari;
    private javax.swing.JButton BtnEdit;
    private javax.swing.JButton BtnHapus;
    private javax.swing.JButton BtnKeluar;
    private javax.swing.JButton BtnTambah;
    private javax.swing.JComboBox<String> CmbKls;
    private javax.swing.JRadioButton RbLk;
    private javax.swing.JRadioButton RbPr;
    private javax.swing.JTable TblAnggota;
    private javax.swing.JTextField TxtNama;
    private javax.swing.JTextField TxtNis;
    private javax.swing.JTextField TxtTelp;
    private javax.swing.JComboBox<String> cmbNIM;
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
    private javax.swing.JLabel lblBarcode;
    private javax.swing.JTextField txtpencarian;
    // End of variables declaration//GEN-END:variables
}
