import javax.swing.JOptionPane;

public class pengenalan {
    public static void main(String[] args) {
        // menampilkan kalimat input
        String pelajaran = JOptionPane.showInputDialog( null, "Anda sedang belajar apa?", " Input Pelajaran", JOptionPane.QUESTION_MESSAGE);

        //mengecek apakah user memasukkan input atau tidak
        if (pelajaran != null && !pelajaran.trim().isEmpty()) {
            //menampilkan pesan dengan input yang dimasukkan
            JOptionPane.showMessageDialog(null, "belajar " + pelajaran + " sangat mudah ", " Message", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}