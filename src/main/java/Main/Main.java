package Main;

import Controller.ControllerMahasiswa;
import View.ViewMahasiswa;

public class Main {

    public static void main(String[] args) {
     java.awt.EventQueue.invokeLater(() -> {
          ViewMahasiswa view = new ViewMahasiswa();
          new ControllerMahasiswa(view);
          view.setTitle("Data Mahasiswa - Iksan Setyawan (50423606)");
          view.tampilkan();
       });
    }
}
