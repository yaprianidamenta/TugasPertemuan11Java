import javax.swing.*;
import java.awt.*;

public class LoginScreen {

    public static void main(String[] args) {

        // ====== DESAIN VIEW (GUI) ======

        // 1. Membuat JFrame sebagai jendela utama
        JFrame frame = new JFrame("Sistem Login Rahasia");
        frame.setSize(350, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Membuat JFrame muncul di tengah layar
        frame.setLocationRelativeTo(null);

        // 2. Membuat JPanel dengan GridLayout (3 baris, 2 kolom)
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2));

        // 3. Membuat komponen-komponen GUI
        JLabel lblUsername = new JLabel("Username:");
        JTextField txtUsername = new JTextField();

        JLabel lblPassword = new JLabel("Password:");
        JTextField txtPassword = new JTextField();

        JLabel lblKosong = new JLabel(""); // label kosong sebagai pengisi grid
        JButton btnLogin = new JButton("Login");

        // 4. Menambahkan komponen ke dalam panel (urutan sesuai grid 3x2)
        panel.add(lblUsername);
        panel.add(txtUsername);
        panel.add(lblPassword);
        panel.add(txtPassword);
        panel.add(lblKosong);
        panel.add(btnLogin);

        // 5. Menambahkan panel ke dalam frame
        frame.add(panel);

        // ====== DESAIN CONTROLLER (LISTENER LAMBDA) ======

        btnLogin.addActionListener(e -> {

            // Mengambil (sedot) teks dari kolom username dan password
            String username = txtUsername.getText();
            String password = txtPassword.getText();

            // Memeriksa apakah username yang dimasukkan adalah "admin"
            // DAN password yang dimasukkan adalah "12345".
            // Kedua kondisi harus bernilai benar agar login berhasil.
            if (username.equals("admin") && password.equals("12345")) {

                // Jika username dan password sesuai,
                // tampilkan pesan bahwa login berhasil.
                JOptionPane.showMessageDialog(frame,
                        "Login Berhasil! Selamat Datang!");
            } else {

                // Jika salah satu atau kedua data tidak sesuai,
                // tampilkan pesan bahwa login gagal.
                JOptionPane.showMessageDialog(frame,
                        "Login Gagal! Periksa kembali data Anda!");
            }
        });

        // Menampilkan jendela (WAJIB di baris paling akhir)
        frame.setVisible(true);
    }
}