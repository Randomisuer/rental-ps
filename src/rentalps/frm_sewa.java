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
import java.sql.*;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Calendar;
import javax.swing.table.DefaultTableModel;
import java.text.NumberFormat;
import java.util.Locale;
public class frm_sewa extends javax.swing.JFrame {

    /**
     * Creates new form frm_sewa
     */
   
    koneksi dbsetting;
    String driver,database,user,pass;
    Object tabel;
    NumberFormat rupiah = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
    public frm_sewa() {
        initComponents();
        setLocationRelativeTo(null);
        setResizable(false);
        dbsetting = new koneksi();
        driver = dbsetting.SettingPanel("DBDriver");
        database = dbsetting.SettingPanel("DBDatabase");
        user = dbsetting.SettingPanel("DBUsername");
        pass = dbsetting.SettingPanel("DBPassword");
        id_ps();
        tabel_sewa.setModel(tableModel);
        settableload();

    }
    public void hitungKembalian() {
    try {
        String uangText = txt_uang_bayar.getText().trim();
        if (uangText.isEmpty()) {
            txt_kembalian.setText("");
            return;
        }

        int totalBayar = Integer.parseInt(txt_total_bayar.getText().trim());
        int uangBayar = Integer.parseInt(uangText);

        if (uangBayar < totalBayar) {
            txt_kembalian.setText(""); // Jangan munculkan 0 dulu
        } else {
            int kembalian = uangBayar - totalBayar;
            txt_kembalian.setText(String.valueOf(kembalian));
        }

    } catch (NumberFormatException e) {
        txt_kembalian.setText("");
        // Tidak perlu munculkan dialog di sini
    }
    }
    private javax.swing.table.DefaultTableModel tableModel=getDefaultTabelModel();
    private javax.swing.table.DefaultTableModel getDefaultTabelModel()
    {
        return new javax.swing.table.DefaultTableModel
        (    
            new Object[][] {},
            new String [] {"ID SEWA",
                           "ID PS",
                           "Mulai",
                           "Selesai",
                           "Durasi",
                           "Bayar",
                           "Kembalian",
                           "Total Bayar",
                           "Tanggal"}
        )
{
            boolean[] canEdit = new boolean[]
            {
                false, false, false, false, false
            };
            public boolean isCellEditable(int rowIndex, int columnIndex)
            {
                return canEdit[columnIndex];
            }
        };
    }
    String data[]=new String[9];
    private void settableload()
    {
        NumberFormat rupiah = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
        String stat = "";
        try
        {
            Class.forName(driver);
            Connection kon = DriverManager.getConnection(database,user,pass);
            
            Statement stt=kon.createStatement();
            String SQL = "select * from t_sewa";
            ResultSet res = stt.executeQuery(SQL);
            while(res.next())
            {
                data [0] = res.getString(1);
                data [1] = res.getString(2);
                data [2] = res.getString(3);
                data [3] = res.getString(4);
                data [4] = res.getString(5);
                
                
        try {
            int bayar = Integer.parseInt(res.getString(6));
            data[5] = rupiah.format(bayar);
        } catch (Exception e) {
            data[5] = "Rp0";
        }

        try {
            int kembali = Integer.parseInt(res.getString(7));
            data[6] = rupiah.format(kembali);
        } catch (Exception e) {
            data[6] = "Rp0";
        }

        try {
            int total = Integer.parseInt(res.getString(8));
            data[7] = rupiah.format(total);
        } catch (Exception e) {
            data[7] = "Rp0";
        }

        data[8] = formatTanggal(res.getString(9)); // Tanggal
        
        tableModel.addRow(data.clone());
            }
            res.close();
            stt.close();
            kon.close();
        }
        catch(Exception ex)
        {
            System.err.println(ex.getMessage());
            JOptionPane.showMessageDialog(null,ex.getMessage(),"Error",JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
        }
    }
    public void membersihkan_teks()
    {
        txt_id_sewa.setText("");
        box_id.setSelectedItem("");
        txt_mulai.setText("");
        txt_selesai.setText("");
        txt_jam.setText("");
        txt_total_bayar.setText("");
        txt_uang_bayar.setText("");
        txt_kembalian.setText("");
        txt_tanggal_sewa.setText(new SimpleDateFormat("dd-MM-yyyy").format(new java.util.Date()));
    }
    public void nonaktif_teks()
    {
        txt_id_sewa.setEditable(false);
        box_id.setEditable(false);
        txt_mulai.setEditable(false);
        txt_selesai.setEditable(false);
        txt_jam.setEditable(false);
        txt_total_bayar.setEditable(false);
        txt_tanggal_sewa.setEditable(false);
        txt_uang_bayar.setEditable(false);
        txt_kembalian.setEditable(false);
    }
    public void aktif_teks()
    {
        txt_id_sewa.setEditable(true);
        box_id.setEditable(true);
        txt_mulai.setEditable(true);
        txt_selesai.setEditable(true);
        txt_jam.setEditable(true);
        txt_total_bayar.setEditable(true);
        txt_uang_bayar.setEditable(true);
        txt_kembalian.setEditable(true);
        txt_tanggal_sewa.setEditable(true);
    }
    int row = 0;
    public void tampil_field()
    {
        row = tabel_sewa.getSelectedRow();
        txt_id_sewa.setText(tableModel.getValueAt(row, 0).toString());
        box_id.setSelectedItem(tableModel.getValueAt(row, 1).toString());
        txt_mulai.setText(tableModel.getValueAt(row, 2).toString());
        txt_selesai.setText(tableModel.getValueAt(row, 3).toString());
        txt_jam.setText(tableModel.getValueAt(row, 4).toString());
        txt_uang_bayar.setText(tableModel.getValueAt(row, 5).toString());
        txt_kembalian.setText(tableModel.getValueAt(row, 6).toString());
        txt_total_bayar.setText(tableModel.getValueAt(row, 7).toString());
        txt_tanggal_sewa.setText(tableModel.getValueAt(row, 8).toString());
        btn_simpan.setEnabled(true);
        btn_ubah.setEnabled(true);
        btn_hapus.setEnabled(true);
        btn_batal.setEnabled(false);
        aktif_teks();
        KoneksiDB.closeConnection(); 
    }
    
    public void id_ps()
    {
        try
        {
            Connection kon = DriverManager.getConnection(database, user, pass);
            Statement stt = kon.createStatement();
            ResultSet res = stt.executeQuery("select * from t_ps_unit");
            while(res.next())

            {
                box_id.addItem(res.getString("id_ps"));
            }
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(rootPane, e);
        }

    }
    
   public void totalbiaya() {
    long total = 0;
    int baris = tabel_sewa.getRowCount();

    for (int i = 0; i < baris; i++) {
        try {
            Object value = tabel_sewa.getValueAt(i, 5); // kolom ke-5 = total_bayar
            if (value != null && !value.toString().isEmpty()) {
                long subtotal = Long.parseLong(value.toString());
                total += subtotal;
            }
        } catch (Exception e) {
            System.err.println("❌ Gagal membaca total_bayar di baris " + i + ": " + e.getMessage());
        }
    }

    // Tampilkan total ke txt_total_bayar (untuk hitung kembalian)
    txt_total_bayar.setText(String.valueOf(total));

    // Tampilkan ke txt_total dalam format uang Indonesia
    NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
    txt_total_bayar.setText(formatRupiah.format(total));  // Contoh: Rp10.000,00
}

private int parseRupiahToInt(String rupiahStr) {
    try {
        String angka = rupiahStr.replace("Rp", "")
                                .replace(".", "")
                                .replace(",", "")
                                .trim();
        return Integer.parseInt(angka);
    } catch (NumberFormatException e) {
        e.printStackTrace();
        return 0;
    }
}

    public String formatTanggal(String tanggalDatabase) {
    try {
        SimpleDateFormat dbFormat = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat indoFormat = new SimpleDateFormat("dd-MMMM-yyyy", new Locale("in", "ID"));
        Date tanggal = dbFormat.parse(tanggalDatabase);
        return indoFormat.format(tanggal);
    } catch (Exception e) {
        return tanggalDatabase;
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

        btn_keluar = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabel_sewa = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        txt_masukkan = new javax.swing.JTextField();
        btn_cari = new javax.swing.JButton();
        btn_tampil = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        txt_id_sewa = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        box_id = new javax.swing.JComboBox();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txt_mulai = new javax.swing.JTextField();
        txt_selesai = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txt_jam = new javax.swing.JTextField();
        txt_total_bayar = new javax.swing.JTextField();
        txt_tanggal_sewa = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txt_uang_bayar = new javax.swing.JTextField();
        txt_kembalian = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        btn_tambah = new javax.swing.JButton();
        btn_ubah = new javax.swing.JButton();
        btn_batal = new javax.swing.JButton();
        btn_simpan = new javax.swing.JButton();
        btn_hapus = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();

        btn_keluar.setText("Keluar");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosed(java.awt.event.WindowEvent evt) {
                formWindowClosed(evt);
            }
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        tabel_sewa.setModel(new javax.swing.table.DefaultTableModel(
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
        tabel_sewa.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabel_sewaMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tabel_sewa);

        jPanel2.setBackground(new java.awt.Color(102, 102, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED), "", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.DEFAULT_POSITION));

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("MASUKKAN ID SEWA");

        btn_cari.setFont(new java.awt.Font("Yu Gothic UI Semilight", 1, 12)); // NOI18N
        btn_cari.setText("SEARCH");
        btn_cari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_cariActionPerformed(evt);
            }
        });

        btn_tampil.setFont(new java.awt.Font("Yu Gothic UI Semilight", 1, 12)); // NOI18N
        btn_tampil.setText("ALL");
        btn_tampil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_tampilActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(3, 3, 3)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txt_masukkan, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btn_cari)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_tampil)
                .addGap(38, 38, 38))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txt_masukkan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_cari)
                    .addComponent(btn_tampil))
                .addContainerGap(19, Short.MAX_VALUE))
        );

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(102, 102, 255));
        jLabel3.setText("ID PS");

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 255));
        jLabel2.setText("ID SEWA");

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 255));
        jLabel4.setText("JAM MULAI");

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 102, 255));
        jLabel5.setText("JAM SELESAI");

        txt_mulai.setEditable(false);

        txt_selesai.setEditable(false);
        txt_selesai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_selesaiActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(102, 102, 255));
        jLabel6.setText("DURASI JAM");

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(102, 102, 255));
        jLabel7.setText("TOTAL BAYAR");

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(102, 102, 255));
        jLabel8.setText("TANGGAL SEWA");

        txt_jam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_jamActionPerformed(evt);
            }
        });

        txt_total_bayar.setEditable(false);

        txt_tanggal_sewa.setEditable(false);

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(102, 102, 255));
        jLabel11.setText("UANG DIBAYAR");

        txt_uang_bayar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_uang_bayarActionPerformed(evt);
            }
        });
        txt_uang_bayar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txt_uang_bayarKeyReleased(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(102, 102, 255));
        jLabel12.setText("KEMBALIAN");

        btn_tambah.setFont(new java.awt.Font("Yu Gothic UI Semilight", 1, 12)); // NOI18N
        btn_tambah.setText("INSERT");
        btn_tambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_tambahActionPerformed(evt);
            }
        });

        btn_ubah.setFont(new java.awt.Font("Yu Gothic UI Semilight", 1, 12)); // NOI18N
        btn_ubah.setText("UPDATE");
        btn_ubah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_ubahActionPerformed(evt);
            }
        });

        btn_batal.setFont(new java.awt.Font("Yu Gothic UI Semilight", 1, 12)); // NOI18N
        btn_batal.setText("CANCEL");
        btn_batal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_batalActionPerformed(evt);
            }
        });

        btn_simpan.setFont(new java.awt.Font("Yu Gothic UI Semilight", 1, 12)); // NOI18N
        btn_simpan.setText("SAVE");
        btn_simpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_simpanActionPerformed(evt);
            }
        });

        btn_hapus.setFont(new java.awt.Font("Yu Gothic UI Semilight", 1, 12)); // NOI18N
        btn_hapus.setText("DELETE");
        btn_hapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_hapusActionPerformed(evt);
            }
        });

        jButton1.setFont(new java.awt.Font("Yu Gothic UI Semilight", 1, 12)); // NOI18N
        jButton1.setText("QUIT");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(102, 102, 255));

        jLabel1.setFont(new java.awt.Font("Poor Richard", 1, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("SEWA");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(556, 556, 556)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addContainerGap(21, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btn_tambah, javax.swing.GroupLayout.DEFAULT_SIZE, 160, Short.MAX_VALUE)
                            .addComponent(btn_hapus, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(btn_simpan, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btn_ubah, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btn_batal, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel11)
                            .addComponent(jLabel12)
                            .addComponent(jLabel7))
                        .addGap(35, 35, 35)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(txt_uang_bayar, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_kembalian)
                            .addComponent(txt_total_bayar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel8)
                                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(50, 50, 50)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(box_id, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txt_tanggal_sewa, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txt_id_sewa, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel5))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(txt_jam, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txt_mulai, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txt_selesai, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 740, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(0, 0, Short.MAX_VALUE))))
                            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(1074, 1074, 1074))))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txt_id_sewa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4)
                            .addComponent(txt_mulai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(box_id, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5)
                            .addComponent(txt_selesai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(txt_tanggal_sewa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6)
                            .addComponent(txt_jam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(32, 32, 32)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(txt_total_bayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel11)
                            .addComponent(txt_uang_bayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel12)
                            .addComponent(txt_kembalian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(44, 44, 44)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btn_tambah)
                            .addComponent(btn_ubah)
                            .addComponent(btn_simpan))
                        .addGap(59, 59, 59)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btn_hapus)
                            .addComponent(btn_batal)
                            .addComponent(jButton1))
                        .addContainerGap(92, Short.MAX_VALUE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)))
        );

        jPanel3.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1300, 600));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_ubahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ubahActionPerformed
        // TODO add your handling code here:
        String id_sewa = txt_id_sewa.getText().trim();
String id_ps = box_id.getSelectedItem().toString().trim();
String jam_mulai = txt_mulai.getText().trim();
String jam_selesai = txt_selesai.getText().trim();
String durasi_jam = txt_jam.getText().trim();
String total_bayar_str = txt_total_bayar.getText().trim();
String tanggal_sewa = txt_tanggal_sewa.getText().trim();

if (id_ps.isEmpty() || tanggal_sewa.isEmpty()) {
    JOptionPane.showMessageDialog(null, "❗ Data tidak boleh kosong, silakan lengkapi.");
    box_id.requestFocus();
} else {
    try {
        // Parse dari "Rp20.000,00" ke int
        int total_bayar = parseRupiahToInt(total_bayar_str);

        Connection kon = KoneksiDB.getConnection();
        String SQL = "UPDATE t_sewa SET "
                + "id_ps = ?, "
                + "jam_mulai = ?, "
                + "jam_selesai = ?, "
                + "durasi_jam = ?, "
                + "total_bayar = ?, "
                + "tanggal_sewa = ? "
                + "WHERE id_sewa = ?";

        PreparedStatement pst = kon.prepareStatement(SQL);
        pst.setString(1, id_ps);
        pst.setString(2, jam_mulai);
        pst.setString(3, jam_selesai);
        pst.setString(4, durasi_jam);
        pst.setInt(5, total_bayar); // ✅ sudah integer
        pst.setString(6, tanggal_sewa);
        pst.setString(7, id_sewa);

        pst.executeUpdate();

        // Update data di tabel GUI
        data[0] = id_sewa;
        data[1] = id_ps;
        data[2] = jam_mulai;
        data[3] = jam_selesai;
        data[4] = durasi_jam;
        data[5] = total_bayar_str;
        data[6] = tanggal_sewa;
        tableModel.removeRow(row);
        tableModel.insertRow(row, data);

        pst.close();
        KoneksiDB.closeConnection();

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

    private void btn_simpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_simpanActionPerformed
        // TODO add your handling code here:
        try {
    // Format jam input & output
    DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("HH:mm");
    DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("HH:mm");

    LocalTime jamMulai = LocalTime.parse(txt_mulai.getText(), inputFormatter);
    LocalTime jamSelesai = LocalTime.parse(txt_selesai.getText(), inputFormatter);

    String jamMulaiDB = jamMulai.format(outputFormatter);
    String jamSelesaiDB = jamSelesai.format(outputFormatter);

    // ✅ Format tanggal (dd-MM-yyyy) ke yyyy-MM-dd untuk database
    SimpleDateFormat displayFormat = new SimpleDateFormat("dd-MM-yyyy");
    SimpleDateFormat dbFormat = new SimpleDateFormat("yyyy-MM-dd");
    String tanggalSewaInput = txt_tanggal_sewa.getText();
    String tanggalSewaDB = dbFormat.format(displayFormat.parse(tanggalSewaInput));

    // Validasi input
    if (box_id.getSelectedItem() == null || tanggalSewaInput.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Data tidak boleh kosong, silahkan dilengkapi!");
        return;
    }

    // Koneksi & simpan
    Class.forName(driver);
    Connection kon = DriverManager.getConnection(database, user, pass);
    Statement stt = kon.createStatement();

    String SQL = "INSERT INTO t_sewa (id_sewa, id_ps, jam_mulai, jam_selesai, durasi_jam, uang_bayar, uang_kembalian, total_bayar, tanggal_sewa) VALUES ('"
        + txt_id_sewa.getText() + "','"
        + box_id.getSelectedItem().toString() + "','"
        + jamMulaiDB + "','"
        + jamSelesaiDB + "','"
        + txt_jam.getText() + "','"
        + txt_uang_bayar.getText() + "','"
        + txt_kembalian.getText() + "','"
        + txt_total_bayar.getText() + "','"
        + tanggalSewaDB + "')";


    stt.executeUpdate(SQL);
    JOptionPane.showMessageDialog(null, "Data berhasil disimpan!");

    tableModel.setRowCount(0);
    settableload();
    stt.close();
    kon.close();
    membersihkan_teks();
    btn_simpan.setEnabled(false);
    nonaktif_teks();

} catch (Exception ex) {
    JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat menyimpan: " + ex.getMessage(),
            "Error", JOptionPane.ERROR_MESSAGE);
}

    }//GEN-LAST:event_btn_simpanActionPerformed

    private void btn_tambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tambahActionPerformed
        // TODO add your handling code here:
        try {
    String idPS = txt_id_sewa.getText();
    String namaPS = box_id.getSelectedItem().toString();
    int hargaPerJam = 5000;

    long durasiJam = Long.parseLong(txt_jam.getText().trim());

    if (durasiJam <= 0) {
        JOptionPane.showMessageDialog(null, "Durasi harus lebih dari 0 jam!");
        return;
    }

    // Jam mulai dan selesai otomatis
    LocalTime jamMulai = LocalTime.now();
    LocalTime jamSelesai = jamMulai.plusHours(durasiJam);

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
    txt_mulai.setText(jamMulai.format(formatter));
    txt_selesai.setText(jamSelesai.format(formatter));

    int total = (int) durasiJam * hargaPerJam;
    txt_total_bayar.setText(String.valueOf(total));

    // Tombol simpan aktif, jika nanti user mau menyimpan ke tabel atau database
    btn_simpan.setEnabled(true);
} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(null, "Durasi harus berupa angka.");
} catch (Exception e) {
    JOptionPane.showMessageDialog(null, "Terjadi kesalahan: " + e.getMessage());
}

    }//GEN-LAST:event_btn_tambahActionPerformed

    private void tabel_sewaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabel_sewaMouseClicked
        // TODO add your handling code here:
        if(evt.getClickCount()==1)
        {
            tampil_field();
            btn_batal.setEnabled(true);
            KoneksiDB.closeConnection(); 
        }
    }//GEN-LAST:event_tabel_sewaMouseClicked

    private void btn_hapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_hapusActionPerformed
        // TODO add your handling code here:
        try
        {
            Class.forName(driver);
            Connection kon = DriverManager.getConnection(database,user,pass);
            Statement  stt = kon.createStatement();
            String     SQL = "Delete From t_sewa where id_sewa='"+tableModel.getValueAt(row, 0).toString()+"'";
            stt.executeUpdate(SQL);
            tableModel.removeRow(row);
            stt.close();
            kon.close();
            membersihkan_teks();
        }
        catch (Exception ex)
        {
            System.err.println(ex.getMessage());
        }
    }//GEN-LAST:event_btn_hapusActionPerformed

    private void btn_cariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_cariActionPerformed
        // TODO add your handling code here:
        tableModel.setRowCount(0);
try {
    Class.forName(driver);
    Connection kon = DriverManager.getConnection(database, user, pass);
    Statement stt = kon.createStatement();

    String input = txt_masukkan.getText().trim().toLowerCase();
    if (input.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Masukkan ID SEWA terlebih dahulu!");
        return;
    }

    String SQL = "SELECT * FROM t_sewa WHERE LOWER(id_sewa) = '" + input + "'";
    ResultSet res = stt.executeQuery(SQL);

    boolean ditemukan = false;
    while (res.next()) {
        data[0] = res.getString(1);
        data[1] = res.getString(2);
        data[2] = res.getString(3);
        data[3] = res.getString(4);
        data[4] = res.getString(5);
        try {
            int bayar = Integer.parseInt(res.getString(6));
            data[5] = rupiah.format(bayar);
        } catch (Exception e) {
            data[5] = "Rp0";
        }

        try {
            int kembali = Integer.parseInt(res.getString(7));
            data[6] = rupiah.format(kembali);
        } catch (Exception e) {
            data[6] = "Rp0";
        }

        try {
            int total = Integer.parseInt(res.getString(8));
            data[7] = rupiah.format(total);
        } catch (Exception e) {
            data[7] = "Rp0";
        }

        data[8] = res.getString(9); // Tanggal
        
        tableModel.addRow(data.clone());
        ditemukan = true;
    }

    if (!ditemukan) {
        JOptionPane.showMessageDialog(null, "Data tidak ditemukan!");
    }

    res.close();
    stt.close();
    kon.close();
} catch (Exception ex) {
    JOptionPane.showMessageDialog(null, "Terjadi kesalahan: " + ex.getMessage());
}

    }//GEN-LAST:event_btn_cariActionPerformed

    private void btn_tampilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tampilActionPerformed
        // TODO add your handling code here:
        tableModel.setRowCount(0);
        settableload();
        KoneksiDB.closeConnection(); 
    }//GEN-LAST:event_btn_tampilActionPerformed

    private void formWindowClosed(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosed
        // TODO add your handling code here:
        frm_utama utama = new frm_utama();
        utama.setVisible(true);
    }//GEN-LAST:event_formWindowClosed

    private void btn_batalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_batalActionPerformed
        // TODO add your handling code here:
        membersihkan_teks();
        box_id.requestFocus();
        btn_simpan.setEnabled(true);
        btn_ubah.setEnabled(true);
        btn_hapus.setEnabled(true);
        btn_keluar.setEnabled(true);
        aktif_teks();

    }//GEN-LAST:event_btn_batalActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        // TODO add your handling code here:
        Date now = new Date();
        SimpleDateFormat tglFormat = new SimpleDateFormat("dd-MM-yyyy");
        txt_tanggal_sewa.setText(tglFormat.format(now));
    }//GEN-LAST:event_formWindowOpened

    private void txt_uang_bayarKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_uang_bayarKeyReleased
        // TODO add your handling code here:
         hitungKembalian();
    }//GEN-LAST:event_txt_uang_bayarKeyReleased

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
       if(JOptionPane.showConfirmDialog(null,"Yakin Keluar?","Yakin",JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
        {
          System.exit(0);  
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void txt_selesaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_selesaiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_selesaiActionPerformed

    private void txt_jamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_jamActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_jamActionPerformed

    private void txt_uang_bayarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_uang_bayarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_uang_bayarActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
    java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            new frm_sewa().setVisible(true); 
        }
    });
}


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox box_id;
    private javax.swing.JButton btn_batal;
    private javax.swing.JButton btn_cari;
    private javax.swing.JButton btn_hapus;
    private javax.swing.JButton btn_keluar;
    private javax.swing.JButton btn_simpan;
    private javax.swing.JButton btn_tambah;
    private javax.swing.JButton btn_tampil;
    private javax.swing.JButton btn_ubah;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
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
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabel_sewa;
    private javax.swing.JTextField txt_id_sewa;
    private javax.swing.JTextField txt_jam;
    private javax.swing.JTextField txt_kembalian;
    private javax.swing.JTextField txt_masukkan;
    private javax.swing.JTextField txt_mulai;
    private javax.swing.JTextField txt_selesai;
    private javax.swing.JTextField txt_tanggal_sewa;
    private javax.swing.JTextField txt_total_bayar;
    private javax.swing.JTextField txt_uang_bayar;
    // End of variables declaration//GEN-END:variables
}
