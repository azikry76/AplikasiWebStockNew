package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BarangModel {

    /* ================= AMBIL SEMUA BARANG ================= */
    public ResultSet getAllBarang() {
        ResultSet rs = null;
        try {
            Connection conn = new Koneksi().getConnection();
            String sql = "SELECT * FROM barang ORDER BY nama_barang";
            PreparedStatement ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
        } catch (Exception e) {
            System.out.println("Error getAllBarang: " + e.getMessage());
        }
        return rs;
    }

    /* ================= TAMBAH BARANG ================= */
    public boolean insertBarang(String kode, String nama, int stok, int harga) {
        try {
            Connection conn = new Koneksi().getConnection();
            String sql = "INSERT INTO barang (kode_barang, nama_barang, stok, harga) "
                       + "VALUES (?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, kode);
            ps.setString(2, nama);
            ps.setInt(3, stok);
            ps.setInt(4, harga);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error insertBarang: " + e.getMessage());
            return false;
        }
    }

    /* ================= AMBIL BARANG BY ID ================= */
    public ResultSet getBarangById(int idBarang) {
        ResultSet rs = null;
        try {
            Connection conn = new Koneksi().getConnection();
            String sql = "SELECT * FROM barang WHERE id_barang=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idBarang);
            rs = ps.executeQuery();
        } catch (Exception e) {
            System.out.println("Error getBarangById: " + e.getMessage());
        }
        return rs;
    }

    /* ================= KURANGI STOK ================= */
    public boolean kurangiStok(int idBarang, int jumlah) {
        try {
            Connection conn = new Koneksi().getConnection();
            String sql = "UPDATE barang SET stok = stok - ? WHERE id_barang=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, jumlah);
            ps.setInt(2, idBarang);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error kurangiStok: " + e.getMessage());
            return false;
        }
    }

    public void tambahStok(int idBarang, int jumlah) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
