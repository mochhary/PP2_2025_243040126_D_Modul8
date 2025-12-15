/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul8;

import modul8.controller.PersegiPanjangController;
import modul8.model.PersegiPanjangModel;
import modul8.view.PersegiPanjangView;

/**
 *
 * @author hary
 */
public class Main {
    public static void main(String[] args) {
        // Menjalankan GUI di thread Event Dispatch Thread (EDT) seperti praktik standar Swing
            PersegiPanjangModel model = new PersegiPanjangModel();
            PersegiPanjangView view = new PersegiPanjangView();
            new PersegiPanjangController(model, view);
            
            view.setVisible(true); // Menampilkan jendela view
    }
}