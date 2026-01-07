/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package rentalps;

/**
 *
 * @author FA506
 */
import javax.swing.*;
//Fungsi Import yang digunakan SQL
import java.sql.*;
//Fungsi Import yang digunakan untuk tanggal
import java.text.SimpleDateFormat;
import java.util.Date;

public class frm_ps_unit extends javax.swing.JFrame {

    /**
     * Creates new form frm_ps_unit
     */
    //deklarasi variabelsss
koneksi dbsetting;
String driver,database,user,pass;
Object tabel;
    public frm_ps_unit() {
        initComponents();
        setLocationRelativeTo(null);
        setResizable(false);
         tabel_ps.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        int baris = tabel_ps.getSelectedRow();
        if (baris != -1) {
            txt_id_ps.setText(tabel_ps.getValueAt(baris, 0).toString());
            box_ruangan.setSelectedItem(tabel_ps.getValueAt(baris, 1).toString());
            box_status.setSelectedItem(tabel_ps.getValueAt(baris, 2).toString());
        }
    }
});
         dbsetting = new koneksi();
        driver = dbsetting.SettingPanel("DBDriver");
        database = dbsetting.SettingPanel("DBDatabase");
        user = dbsetting.SettingPanel("DBUsername");
        pass = dbsetting.SettingPanel("DBPassword");
        nama_ruangan();
        status();
        
        tabel_ps.setModel(tableModel);
        settableload();
    }
    private javax.swing.table.DefaultTableModel tableModel=getDefaultTableModel();
    private javax.swing.table.DefaultTableModel getDefaultTableModel()
    {
        //membuat judul header
        return new javax.swing.table.DefaultTableModel
       ( 
            new Object[][] {},
            new String [] {"ID PS",
                           "Nama Ruangan",
                           "Status"}
        )
        //disable perubahan pada grid
        {
            boolean[] canEdit = new boolean[]
            {
                false,false,false,false,false
            };
            
            public boolean isCellEditable(int rowIndex,int columnIndex)
            {
                return canEdit[columnIndex];
            }
        };
    }
    String data[]=new String[3];
    private void settableload()
    {
        String stat = "";
        try
        {
            Class.forName(driver);
            Connection kon = DriverManager.getConnection(database, user, pass);
            Statement stt = kon.createStatement();
            String SQL = "select * from t_ps_unit";
            ResultSet res = stt.executeQuery(SQL);
            while(res.next())
            {
                data[0] = res.getString(1);
                data[1] = res.getString(2);
                data[2] = res.getString(3);
                tableModel.addRow(data);
            }
            res.close();
            stt.close();
            kon.close();
        }
        catch (Exception ex)
        {
            System.err.println(ex.getMessage());
            JOptionPane.showMessageDialog(null, ex.getMessage(),"Error", JOptionPane.INFORMATION_MESSAGE);
            
            System.exit(0);
        }
    }
    public void nama_ruangan() {
    try {
        Connection kon = DriverManager.getConnection(database, user, pass);
        Statement stt = kon.createStatement();
        String SQL = "SHOW COLUMNS FROM t_ps_unit LIKE 'nama_ruangan'";
        ResultSet res = stt.executeQuery(SQL);
        
        box_ruangan.removeAllItems(); // Hapus isi sebelumnya

        if (res.next()) {
            String enumValues = res.getString("Type"); // Hasilnya: enum('A','B','C')
            enumValues = enumValues.replace("enum(", "").replace(")", "").replace("'", "");
            String[] values = enumValues.split(",");

            for (String val : values) {
                box_ruangan.addItem(val);
            }
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(rootPane, "Error ambil ENUM nama_ruangan: " + e.getMessage());
    }
}

    public void status() {
    try {
        Connection kon = DriverManager.getConnection(database, user, pass);
        Statement stt = kon.createStatement();
        String SQL = "SHOW COLUMNS FROM t_ps_unit LIKE 'status'";
        ResultSet res = stt.executeQuery(SQL);
        
        box_status.removeAllItems(); // Hapus isi sebelumnya

        if (res.next()) {
            String enumValues = res.getString("Type"); // Hasilnya: enum('kosong','terisi','rusak')
            enumValues = enumValues.replace("enum(", "").replace(")", "").replace("'", "");
            String[] values = enumValues.split(",");

            for (String val : values) {
                box_status.addItem(val);
            }
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(rootPane, "Error ambil ENUM status: " + e.getMessage());
    }
}

    public void membersihkan_teks()
    {
        txt_id_ps.setText("");
        box_ruangan.setSelectedItem("");
        box_status.setSelectedItem("");

    }
    public void nonaktif_teks()
    {
        txt_id_ps.setEnabled(false);
        box_ruangan.setEnabled(false);
        box_status.setEnabled(false);

    }    
    public void aktif_teks()
    {
        txt_id_ps.setEnabled(true);
        box_ruangan.setEnabled(true);
        box_status.setEnabled(true);

    }
    int row = 0;
    public void tampil_field()
    {
        row = tabel_ps.getSelectedRow();
        txt_id_ps.setText(tableModel.getValueAt(row, 0).toString());
        box_ruangan.setSelectedItem(tableModel.getValueAt(row, 1).toString());
        box_status.setSelectedItem(tableModel.getValueAt(row, 2).toString());
       
        btn_simpan.setEnabled(true);
        btn_hapus.setEnabled(false);
        aktif_teks();
    }
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        txt_cari_id_ps = new javax.swing.JTextField();
        btn_cari = new javax.swing.JButton();
        btn_tampil = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        txt_id_ps = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        box_ruangan = new javax.swing.JComboBox();
        jLabel4 = new javax.swing.JLabel();
        box_status = new javax.swing.JComboBox();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        btn_hapus = new javax.swing.JButton();
        btn_simpan = new javax.swing.JButton();
        btn_keluar = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabel_ps = new javax.swing.JTable();
        btn_batal = new javax.swing.JButton();
        btn_ubah = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosed(java.awt.event.WindowEvent evt) {
                formWindowClosed(evt);
            }
        });

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel4.setBackground(new java.awt.Color(102, 102, 255));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED), "", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.DEFAULT_POSITION));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 102, 255));
        jLabel5.setText("MASUKKAN ID PS");
        jPanel3.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, -1, -1));

        txt_cari_id_ps.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_cari_id_psActionPerformed(evt);
            }
        });
        jPanel3.add(txt_cari_id_ps, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 20, 160, -1));

        btn_cari.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        btn_cari.setForeground(new java.awt.Color(102, 102, 255));
        btn_cari.setText("SEARCH");
        btn_cari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_cariActionPerformed(evt);
            }
        });
        jPanel3.add(btn_cari, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 0, -1, 30));

        btn_tampil.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        btn_tampil.setForeground(new java.awt.Color(102, 102, 255));
        btn_tampil.setText("ALL");
        btn_tampil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_tampilActionPerformed(evt);
            }
        });
        jPanel3.add(btn_tampil, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 30, 80, 30));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("ID PS");

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("NAMA RUANGAN");

        box_ruangan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                box_ruanganActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("STATUS");

        jPanel1.setBackground(new java.awt.Color(102, 102, 255));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Poor Richard", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("PS UNIT");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(202, 202, 202)
                .addComponent(jLabel2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(29, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(22, 22, 22))
        );

        btn_hapus.setFont(new java.awt.Font("Microsoft New Tai Lue", 1, 12)); // NOI18N
        btn_hapus.setText("DELETE");
        btn_hapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_hapusActionPerformed(evt);
            }
        });

        btn_simpan.setFont(new java.awt.Font("Microsoft New Tai Lue", 1, 12)); // NOI18N
        btn_simpan.setText("SAVE");
        btn_simpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_simpanActionPerformed(evt);
            }
        });

        btn_keluar.setFont(new java.awt.Font("Microsoft New Tai Lue", 1, 12)); // NOI18N
        btn_keluar.setText("QUIT");
        btn_keluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_keluarActionPerformed(evt);
            }
        });

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));

        tabel_ps.setForeground(new java.awt.Color(0, 0, 255));
        tabel_ps.setModel(new javax.swing.table.DefaultTableModel(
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
        tabel_ps.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabel_psMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tabel_ps);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 345, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 210, Short.MAX_VALUE)
                .addContainerGap())
        );

        btn_batal.setFont(new java.awt.Font("Microsoft New Tai Lue", 1, 12)); // NOI18N
        btn_batal.setText("CANCEL");
        btn_batal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_batalActionPerformed(evt);
            }
        });

        btn_ubah.setFont(new java.awt.Font("Microsoft New Tai Lue", 1, 12)); // NOI18N
        btn_ubah.setText("UPDATE");
        btn_ubah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_ubahActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(jLabel4)
                                        .addGap(99, 99, 99)
                                        .addComponent(box_status, 0, 88, Short.MAX_VALUE)
                                        .addGap(6, 6, 6))
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(jLabel1)
                                        .addGap(117, 117, 117)
                                        .addComponent(txt_id_ps, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(0, 16, Short.MAX_VALUE)))
                                .addGap(226, 226, 226))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(18, 18, 18)
                                .addComponent(box_ruangan, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btn_simpan, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btn_keluar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btn_hapus, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btn_batal, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btn_ubah, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txt_id_ps, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(box_ruangan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(box_status, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(btn_simpan)
                        .addGap(18, 18, 18)
                        .addComponent(btn_ubah)
                        .addGap(18, 18, 18)
                        .addComponent(btn_hapus)
                        .addGap(18, 18, 18)
                        .addComponent(btn_batal)
                        .addGap(18, 18, 18)
                        .addComponent(btn_keluar)))
                .addContainerGap(57, Short.MAX_VALUE))
        );

        jPanel2.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 500, 540));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_simpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_simpanActionPerformed
        // TODO add your handling code here:
        String data[]=new String[3];
        
        if(((String)box_ruangan.getSelectedItem()).isEmpty() || (txt_id_ps.getText().isEmpty()))
        {
            JOptionPane.showMessageDialog(null,
                            "data tidak boleh kosong,silahkan dilengkapi");
            box_ruangan.requestFocus();
        }
        else
        {
            try
            {
                Class.forName(driver);
                Connection kon = DriverManager.getConnection(
                                    database,
                                    user,
                                    pass);
                Statement stt = kon.createStatement();
                String    SQL = "INSERT INTO t_ps_unit(id_ps,nama_ruangan,status)VALUES('" 
                                +txt_id_ps.getText()+"','"
                                +box_ruangan.getSelectedItem()+"','"
                                +box_status.getSelectedItem()+"')";
                stt.executeUpdate(SQL);
                data[0] = txt_id_ps.getText().toString();
                data[1] = box_ruangan.getSelectedItem().toString();
                data[2] = box_status.getSelectedItem().toString(); 
                
                tableModel.insertRow(0, data);
                stt.close();
                kon.close();
                membersihkan_teks();
                btn_simpan.setEnabled(false);
                nonaktif_teks(); 
                
            }
            catch (Exception ex)
            {
                JOptionPane.showMessageDialog(null,
                    ex.getMessage(),"Error",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        }
    }//GEN-LAST:event_btn_simpanActionPerformed

    private void btn_hapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_hapusActionPerformed
        // TODO add your handling code here:
        try
     {
         Connection kon = DriverManager.getConnection(database,user,pass);
         Statement stt = kon.createStatement();
         String SQL = "delete from t_ps_unit where id_ps='"+txt_id_ps.getText()+"'";
         PreparedStatement stm = kon.prepareStatement(SQL);
         stm.execute();
         tableModel.removeRow(row);
         stt.close();
         kon.close();
         membersihkan_teks();
     }
     catch (SQLException ex)
     {
         System.err.println(ex.getMessage());
     }
    }//GEN-LAST:event_btn_hapusActionPerformed

    private void tabel_psMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabel_psMouseClicked
        // TODO add your handling code here:
        if(evt.getClickCount()==1)
        {
            tampil_field();
            btn_hapus.setEnabled(true);
            KoneksiDB.closeConnection();
        }
    }//GEN-LAST:event_tabel_psMouseClicked

    private void btn_cariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_cariActionPerformed
        // TODO add your handling code here:
        tableModel.setRowCount(0); // kosongkan isi tabel

try {
    Class.forName(driver);
    Connection kon = DriverManager.getConnection(database, user, pass);
    Statement stt = kon.createStatement();

    String input = txt_cari_id_ps.getText().trim(); // hilangkan spasi
    String SQL = "SELECT * FROM t_ps_unit WHERE id_ps = '" + input + "'";

    ResultSet res = stt.executeQuery(SQL);

    boolean ditemukan = false;
    while (res.next()) {
        data[0] = res.getString("id_ps");
        data[1] = res.getString("nama_ruangan");
        data[2] = res.getString("status");

        tableModel.addRow(data);
        ditemukan = true;
    }

    if (!ditemukan) {
        JOptionPane.showMessageDialog(null, "Data ID PS '" + input + "' tidak ditemukan.");
    }

    res.close();
    stt.close();
    kon.close();
} catch (Exception ex) {
    JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
}
    }//GEN-LAST:event_btn_cariActionPerformed

    private void btn_tampilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tampilActionPerformed
        // TODO add your handling code here:
        tableModel.setRowCount(0);
        settableload();
    }//GEN-LAST:event_btn_tampilActionPerformed

    private void formWindowClosed(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosed
        // TODO add your handling code here:
        frm_utama utama = new frm_utama();
        utama.setVisible(true);
    }//GEN-LAST:event_formWindowClosed

    private void btn_keluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_keluarActionPerformed
        // TODO add your handling code here:
         if(JOptionPane.showConfirmDialog(null,"Yakin Keluar?","Yakin",JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
        {
          System.exit(0);  
        }
    }//GEN-LAST:event_btn_keluarActionPerformed

    private void txt_cari_id_psActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_cari_id_psActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_cari_id_psActionPerformed

    private void box_ruanganActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_box_ruanganActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_box_ruanganActionPerformed

    private void btn_batalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_batalActionPerformed
        // TODO add your handling code here:
        membersihkan_teks();
        txt_id_ps.requestFocus();
        btn_simpan.setEnabled(true);
        btn_ubah.setEnabled(true);
        btn_hapus.setEnabled(true);
        btn_keluar.setEnabled(true);
        aktif_teks();
    }//GEN-LAST:event_btn_batalActionPerformed

    private void btn_ubahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ubahActionPerformed
        // TODO add your handling code here:
        String id_ps = txt_id_ps.getText().trim();
String nama_ruangan = box_ruangan.getSelectedItem().toString().trim();
String STATUS = box_status.getSelectedItem().toString().trim();

if (id_ps.isEmpty() || STATUS.isEmpty()) {
    JOptionPane.showMessageDialog(null, "❗ Data tidak boleh kosong, silakan lengkapi.");
    txt_id_ps.requestFocus();
} else {
    try {
        Connection kon = KoneksiDB.getConnection();
        Statement stt = kon.createStatement();

        String SQL = "UPDATE t_ps_unit SET "
                + "nama_ruangan = '" + nama_ruangan + "', "
                + "STATUS = '" + STATUS + "' "
                + "WHERE id_ps = '" + id_ps + "';";

        stt.executeUpdate(SQL);

        // Update data di tabel GUI
        data[0] = id_ps;
        data[1] = nama_ruangan;
        data[2] = STATUS;
        tableModel.removeRow(row);
        tableModel.insertRow(row, data);

        stt.close();
        KoneksiDB.closeConnection(); // ✅ Tutup koneksi agar aman

        membersihkan_teks();
        btn_simpan.setEnabled(false);
        btn_batal.setEnabled(true);
        nonaktif_teks();

        JOptionPane.showMessageDialog(null, "✅ Data berhasil diubah!");

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(null, "❌ Gagal mengubah data: " + ex.getMessage());
    }
}

    }//GEN-LAST:event_btn_ubahActionPerformed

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
            java.util.logging.Logger.getLogger(frm_ps_unit.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frm_ps_unit.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frm_ps_unit.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frm_ps_unit.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frm_ps_unit().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox box_ruangan;
    private javax.swing.JComboBox box_status;
    private javax.swing.JButton btn_batal;
    private javax.swing.JButton btn_cari;
    private javax.swing.JButton btn_hapus;
    private javax.swing.JButton btn_keluar;
    private javax.swing.JButton btn_simpan;
    private javax.swing.JButton btn_tampil;
    private javax.swing.JButton btn_ubah;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabel_ps;
    private javax.swing.JTextField txt_cari_id_ps;
    private javax.swing.JTextField txt_id_ps;
    // End of variables declaration//GEN-END:variables
}
