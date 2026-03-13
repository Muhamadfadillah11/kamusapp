import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class KamusApp {
    // Tempat menyimpan data di memori
    private static HashMap<String, String> kamus = new HashMap<>();
    private static final String FILE_PATH = "database.txt";

    public static void main(String[] args) {
        muatDataDariFile(); // Ambil data saat aplikasi buka

        JFrame frame = new JFrame("Kamus Pintar v2.0");
        frame.setSize(450, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Komponen UI
        JTextField fieldIndo = new JTextField(15);
        JTextField fieldInggris = new JTextField(15);
        JButton tombolCari = new JButton("Cari Terjemahan");
        JButton tombolTambah = new JButton("Tambah ke Kamus");
        JLabel labelHasil = new JLabel("Hasil: -", SwingConstants.CENTER);

        // Susun UI
        gbc.gridx = 0; gbc.gridy = 0; frame.add(new JLabel("Indonesia:"), gbc);
        gbc.gridx = 1; frame.add(fieldIndo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1; frame.add(new JLabel("Inggris (utk tambah):"), gbc);
        gbc.gridx = 1; frame.add(fieldInggris, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        frame.add(tombolCari, gbc);

        gbc.gridy = 3;
        frame.add(tombolTambah, gbc);

        gbc.gridy = 4;
        labelHasil.setFont(new Font("Arial", Font.BOLD, 14));
        frame.add(labelHasil, gbc);

        // --- LOGIKA TOMBOL ---

        // 1. Logika Cari
        tombolCari.addActionListener(e -> {
            String cari = fieldIndo.getText().trim().toLowerCase();
            if (kamus.containsKey(cari)) {
                labelHasil.setText("Hasil: " + kamus.get(cari).toUpperCase());
                labelHasil.setForeground(Color.BLUE);
            } else {
                labelHasil.setText("Kata tidak ditemukan!");
                labelHasil.setForeground(Color.RED);
            }
        });

        // 2. Logika Tambah & Simpan Permanent
        tombolTambah.addActionListener(e -> {
            String indo = fieldIndo.getText().trim().toLowerCase();
            String inggris = fieldInggris.getText().trim();

            if (!indo.isEmpty() && !inggris.isEmpty()) {
                kamus.put(indo, inggris);
                simpanKeFile(indo, inggris); // Tulis ke TXT
                JOptionPane.showMessageDialog(frame, "Berhasil disimpan ke database.txt!");
                fieldIndo.setText(""); fieldInggris.setText("");
            } else {
                JOptionPane.showMessageDialog(frame, "Isi kedua kolom untuk menambah!");
            }
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // Fungsi membaca file saat start
    private static void muatDataDariFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String baris;
            while ((baris = br.readLine()) != null) {
                String[] bagian = baris.split("=");
                if (bagian.length == 2) kamus.put(bagian[0], bagian[1]);
            }
        } catch (IOException e) {
            System.out.println("Memulai dengan kamus kosong.");
        }
    }

    // Fungsi menulis ke file
    private static void simpanKeFile(String indo, String inggris) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            bw.write(indo + "=" + inggris);
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}