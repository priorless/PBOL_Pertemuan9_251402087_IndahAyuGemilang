package org.example;
// Mengimpor seluruh komponen Swing (JFrame, JLabel, JButton, JMenuBar, JOptionPane, dll.)
import javax.swing.*;
// Mengimpor border supaya bisa membuat garis biru dan padding kosong
import javax.swing.border.*;
// Mengimpor kelas AWT (Color, Font, Cursor, BorderLayout, GridLayout, Image, dll.)
import java.awt.*;
// Mengimpor kelas event (MouseAdapter, WindowAdapter, ActionEvent, KeyEvent, dll.)
import java.awt.event.*;
// Mengimpor File untuk mengecek apakah file gambar benar-benar ada
import java.io.File;

// Class utama mewarisi JFrame supaya class ini sendiri adalah jendelanya
public class GaleriHewan extends JFrame {

    // Warna biru disimpan sebagai konstanta agar efek hover konsisten dan mudah diubah
    private static final Color WARNA_HOVER = Color.BLUE;

    // Ukuran gambar dijadikan konstanta supaya angka 190 tidak tertulis berulang-ulang
    private static final int UKURAN_GAMBAR = 190;

    // Konstruktor dipakai untuk menyusun seluruh tampilan saat objek dibuat
    public GaleriHewan() {
        // Judul jendela diatur sesuai ketentuan soal
        setTitle("Galeri Hewan");
        // Ukuran jendela 750 x 480 piksel sesuai ketentuan
        setSize(750, 480);
        // Null membuat jendela muncul tepat di tengah layar
        setLocationRelativeTo(null);
        // BorderLayout dengan jarak 10 piksel agar antarkomponen tidak menempel
        setLayout(new BorderLayout(10, 10));
        // Tombol X tidak langsung menutup aplikasi, karena penutupan dikendalikan WindowListener
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);

        // Menu bar dipasang ke frame supaya menu File dan Bantuan tampil di atas
        setJMenuBar(buatMenuBar());
        // Panel kartu hewan ditaruh di tengah karena area ini paling luas
        add(buatPanelHewan(), BorderLayout.CENTER);
        // Tombol sapa ditaruh di bawah dan otomatis membentang selebar jendela
        add(buatTombolSapa(), BorderLayout.SOUTH);

        // WindowListener dipasang agar klik tombol X bisa dicegat dan dikonfirmasi dulu
        addWindowListener(new WindowAdapter() {
            // Method ini dipanggil tepat ketika pengguna menekan tombol X
            @Override
            public void windowClosing(WindowEvent e) {
                // Logika konfirmasi dipusatkan di satu method agar sama dengan menu Keluar
                konfirmasiKeluar();
            }
        });

        // Improvisasi: ikon jendela diambil dari dog.jpeg jika filenya ada
        if (new File("dog.jpeg").exists()) {
            // Ikon frame diatur supaya tampilan jendela lebih personal
            setIconImage(new ImageIcon("dog.jpeg").getImage());
        }
    }

    // Method khusus untuk membangun menu bar agar konstruktor tetap rapi
    private JMenuBar buatMenuBar() {
        // Objek menu bar adalah wadah untuk semua menu
        JMenuBar menuBar = new JMenuBar();

        // Menu File dibuat sesuai ketentuan
        JMenu menuFile = new JMenu("File");
        // Mnemonic Alt+F memudahkan pengguna membuka menu lewat keyboard (improvisasi)
        menuFile.setMnemonic(KeyEvent.VK_F);
        // Menu Bantuan dibuat sesuai ketentuan
        JMenu menuBantuan = new JMenu("Bantuan");
        // Mnemonic Alt+B memudahkan membuka menu Bantuan lewat keyboard (improvisasi)
        menuBantuan.setMnemonic(KeyEvent.VK_B);

        // Menu item pertama pada menu File
        JMenuItem itemSapa = new JMenuItem("Sapa Semua Hewan");
        // Shortcut Ctrl+S agar aksi sapa bisa dipanggil cepat (improvisasi)
        itemSapa.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));
        // Aksi menu: menampilkan dialog pesan sesuai Gambar 4
        itemSapa.addActionListener(e -> JOptionPane.showMessageDialog(this, "Semua hewan senang disapa olehmu!"));

        // Menu item kedua pada menu File untuk keluar dari aplikasi
        JMenuItem itemKeluar = new JMenuItem("Keluar");
        // Shortcut Ctrl+Q agar keluar bisa lewat keyboard (improvisasi)
        itemKeluar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK));
        // Aksi menu memanggil method konfirmasi yang sama dengan tombol X
        itemKeluar.addActionListener(e -> konfirmasiKeluar());

        // Menu item tunggal pada menu Bantuan
        JMenuItem itemCara = new JMenuItem("Cara Interaksi");
        // Shortcut F1 adalah kebiasaan umum untuk membuka bantuan (improvisasi)
        itemCara.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0));
        // Aksi menu: menampilkan dialog "Petunjuk" berisi tiga poin cara pakai
        itemCara.addActionListener(e -> JOptionPane.showMessageDialog(
                // Dialog muncul di atas jendela ini
                this,
                // Tiga poin petunjuk dipisah baris baru agar mudah dibaca
                "• Arahkan kursor (hover) ke gambar hewan untuk efek sorotan.\n"
                        + "• Klik gambar hewan untuk menyapa masing-masing hewan.\n"
                        + "• Klik tombol 'Sapa Mereka!' di bagian bawah untuk menyapa semuanya.",
                // Judul dialog sesuai Gambar 6
                "Petunjuk",
                // Ikon informasi (huruf i) sesuai gambar
                JOptionPane.INFORMATION_MESSAGE));

        // Item pertama dimasukkan ke menu File
        menuFile.add(itemSapa);
        // Separator dipasang sebagai garis pemisah sesuai ketentuan
        menuFile.addSeparator();
        // Item Keluar dimasukkan setelah separator
        menuFile.add(itemKeluar);
        // Item Cara Interaksi dimasukkan ke menu Bantuan
        menuBantuan.add(itemCara);

        // Menu File dipasang ke menu bar (urutan pertama dari kiri)
        menuBar.add(menuFile);
        // Menu Bantuan dipasang setelah File
        menuBar.add(menuBantuan);

        // Menu bar yang sudah lengkap dikembalikan untuk dipasang ke frame
        return menuBar;
    }

    // Method untuk membuat panel yang berisi tiga kartu hewan dalam satu baris
    private JPanel buatPanelHewan() {
        // GridLayout 1 baris 3 kolom dengan jarak 10 piksel antarkartu
        JPanel panel = new JPanel(new GridLayout(1, 3, 10, 10));
        // Latar putih sesuai ketentuan
        panel.setBackground(Color.WHITE);
        // Padding 20 piksel di setiap sisi supaya kartu tidak menempel ke tepi
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Kartu Anjing dibuat lewat method yang sama (bukan menyalin kode) dengan parameter berbeda
        panel.add(buatKartu("Anjing", "dog.jpeg", "Guk Guk", "Halo, aku Anjing yang setia!"));
        // Kartu Kucing memakai method yang sama dengan data berbeda
        panel.add(buatKartu("Kucing", "cat.jpeg", "Meow Meow", "Halo, aku Kucing yang manja!"));
        // Kartu Hamster memakai method yang sama dengan data berbeda
        panel.add(buatKartu("Hamster", "hamster.jpeg", "Ciittt Cittt", "Halo, aku Hamster yang lincah!"));

        // Panel yang sudah berisi tiga kartu dikembalikan ke pemanggil
        return panel;
    }

    // Satu method pembuat kartu yang dipanggil berulang untuk tiap hewan
    private JPanel buatKartu(String nama, String fileGambar, String suara, String sapaan) {
        // Kartu memakai BorderLayout agar gambar di tengah dan suara di bawah
        JPanel kartu = new JPanel(new BorderLayout(0, 10));
        // Latar kartu putih agar menyatu dengan panel induk
        kartu.setBackground(Color.WHITE);

        // Label gambar dibuat terpisah supaya border dan mouse event hanya berlaku pada gambar
        JLabel labelGambar = new JLabel();
        // Gambar diratakan ke tengah horizontal
        labelGambar.setHorizontalAlignment(SwingConstants.CENTER);
        // Tangan menandakan bahwa gambar bisa diklik
        labelGambar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        // Border kosong 3 piksel dipasang awal agar ukuran tidak bergeser ketika border biru muncul
        labelGambar.setBorder(new EmptyBorder(3, 3, 3, 3));

        // File gambar dibuka dari folder project untuk dicek keberadaannya
        File berkas = new File(fileGambar);
        // Gambar hanya dimuat jika file ada, supaya program tidak error
        if (berkas.exists()) {
            // ImageIcon membaca file gambar dari disk
            ImageIcon asli = new ImageIcon(fileGambar);
            // Lebar ikon <= 0 berarti file ada tetapi bukan gambar valid
            if (asli.getIconWidth() > 0) {
                // Gambar di-scale (bukan dipotong) menjadi 190 x 190 piksel
                Image diskalakan = asli.getImage().getScaledInstance(UKURAN_GAMBAR, UKURAN_GAMBAR, Image.SCALE_SMOOTH);
                // Gambar hasil scale dipasang ke label
                labelGambar.setIcon(new ImageIcon(diskalakan));
            } else {
                // File rusak diperlakukan sama seperti file tidak ditemukan
                tampilkanPengganti(labelGambar, fileGambar);
            }
        } else {
            // File tidak ada, jadi ditampilkan teks pengganti agar program tetap jalan
            tampilkanPengganti(labelGambar, fileGambar);
        }

        // Label suara dibuat dengan teks awal sesuai ketentuan
        JLabel labelSuara = new JLabel(suara, SwingConstants.CENTER);
        // Huruf tebal sesuai ketentuan
        labelSuara.setFont(labelSuara.getFont().deriveFont(Font.BOLD));
        // Warna awal disimpan agar bisa dikembalikan persis saat kursor keluar
        Color warnaAwal = labelSuara.getForeground();

        // MouseAdapter dipilih supaya hanya perlu menimpa event yang dibutuhkan
        labelGambar.addMouseListener(new MouseAdapter() {
            // Dipanggil ketika kursor masuk ke area gambar
            @Override
            public void mouseEntered(MouseEvent e) {
                // Border biru 3 piksel sebagai efek sorotan
                labelGambar.setBorder(new LineBorder(WARNA_HOVER, 3));
                // Teks suara menjadi biru
                labelSuara.setForeground(WARNA_HOVER);
                // Tanda seru ditambahkan sebagai tanda hewan "bersemangat"
                labelSuara.setText(suara + "!");
            }

            // Dipanggil ketika kursor meninggalkan area gambar
            @Override
            public void mouseExited(MouseEvent e) {
                // Border dikembalikan ke border kosong agar tampilan seperti semula
                labelGambar.setBorder(new EmptyBorder(3, 3, 3, 3));
                // Warna teks dikembalikan ke warna awal
                labelSuara.setForeground(warnaAwal);
                // Teks suara dikembalikan tanpa tanda seru
                labelSuara.setText(suara);
            }

            // Dipanggil ketika gambar diklik
            @Override
            public void mouseClicked(MouseEvent e) {
                // Dialog menampilkan sapaan unik tiap hewan dengan judul "Sapa <nama>"
                JOptionPane.showMessageDialog(
                        // Dialog muncul di atas jendela utama
                        GaleriHewan.this,
                        // Format pesan sesuai soal: <nama> berkata: "<sapaan>"
                        nama + " berkata: \"" + sapaan + "\"",
                        // Judul dialog mengikuti nama hewan
                        "Sapa " + nama,
                        // Ikon informasi agar konsisten dengan dialog lain
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // Gambar di tengah kartu karena merupakan elemen utama
        kartu.add(labelGambar, BorderLayout.CENTER);
        // Suara di bawah gambar sesuai ketentuan
        kartu.add(labelSuara, BorderLayout.SOUTH);

        // Kartu yang sudah lengkap dikembalikan
        return kartu;
    }

    // Method bantu agar teks pengganti tidak ditulis dua kali di buatKartu
    private void tampilkanPengganti(JLabel label, String fileGambar) {
        // Teks pengganti berisi nama file sesuai format soal
        label.setText("[" + fileGambar + " tidak ditemukan]");
        // Latar abu-abu hanya terlihat jika label dibuat opaque
        label.setOpaque(true);
        // Warna abu-abu sesuai ketentuan
        label.setBackground(Color.LIGHT_GRAY);
        // Ukuran dijaga 190 x 190 agar tata letak tetap sama dengan gambar asli
        label.setPreferredSize(new Dimension(UKURAN_GAMBAR, UKURAN_GAMBAR));
    }

    // Method untuk membuat tombol sapa di bagian bawah frame
    private JButton buatTombolSapa() {
        // Tombol dibuat dengan teks sesuai ketentuan
        JButton tombol = new JButton("Sapa Mereka!");
        // Huruf tebal sesuai ketentuan
        tombol.setFont(tombol.getFont().deriveFont(Font.BOLD));
        // Kursor tangan menandakan tombol bisa diklik
        tombol.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        // Aksi tombol: menampilkan dialog "Sapaan Terkirim" berisi empat baris sapaan
        tombol.addActionListener(e -> JOptionPane.showMessageDialog(
                // Dialog muncul di atas jendela ini
                this,
                // Empat baris sapaan dipisah baris baru sesuai Gambar 2
                "Halo teman-teman kecil!\nAnjing: Guk Guk!\nKucing: Meow Meow!\nHamster: Ciittt Cittt!",
                // Judul dialog sesuai ketentuan
                "Sapaan Terkirim",
                // Ikon informasi sesuai gambar
                JOptionPane.INFORMATION_MESSAGE));
        // Tombol dikembalikan untuk ditempatkan di bagian SOUTH
        return tombol;
    }

    // Satu-satunya tempat logika konfirmasi keluar, dipakai tombol X dan menu Keluar
    private void konfirmasiKeluar() {
        // Dialog Ya/Tidak ditampilkan dan pilihan pengguna disimpan
        int pilihan = JOptionPane.showConfirmDialog(
                // Dialog muncul di atas jendela ini
                this,
                // Pesan sesuai ketentuan soal
                "Kamu yakin gamau sapa mereka :(",
                // Judul dialog sesuai ketentuan
                "Konfirmasi Keluar",
                // Pilihan tombol Ya dan Tidak
                JOptionPane.YES_NO_OPTION,
                // Ikon tanda tanya karena ini pertanyaan
                JOptionPane.QUESTION_MESSAGE);
        // Program hanya berhenti jika pengguna memilih Ya
        if (pilihan == JOptionPane.YES_OPTION) {
            // Kode 0 berarti program berhenti secara normal
            System.exit(0);
        }
        // Jika Tidak, tidak ada yang dilakukan sehingga jendela tetap terbuka
    }

    // Titik awal program Java
    public static void main(String[] args) {
        // Look and Feel diatur sebelum komponen dibuat agar bentuk tombol/dialog mengikuti sistem operasi
        try {
            // Mengambil Look and Feel bawaan sistem operasi
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Jika gagal, tampilan bawaan Java tetap dipakai dan program tidak berhenti
            System.out.println("Look and Feel sistem tidak bisa dipakai: " + e.getMessage());
        }
        // invokeLater menjalankan pembuatan GUI di thread khusus Swing agar aman
        SwingUtilities.invokeLater(() -> {
            // Objek frame dibuat lalu langsung ditampilkan
            new GaleriHewan().setVisible(true);
        });
    }
}