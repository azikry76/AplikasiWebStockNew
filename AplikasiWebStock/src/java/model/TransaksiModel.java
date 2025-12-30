package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;

public class TransaksiModel {

    private Connection conn;

    public TransaksiModel() {
        conn = new Koneksi().getConnection();
    }

    // ================= INSERT TRANSAKSI =================
    public boolean insertTransaksi(int idBarang, String jenis, int jumlah, String tanggal) {
        try {
            // INSERT transaksi
            String sql = "INSERT INTO transaksi (id_barang, jenis, jumlah, tanggal) VALUES (?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idBarang);
            ps.setString(2, jenis);
            ps.setInt(3, jumlah);
            ps.setDate(4, Date.valueOf(tanggal));
            ps.executeUpdate();

            // UPDATE stok (HANYA SEKALI)
            String sqlStok;
            if ("MASUK".equalsIgnoreCase(jenis)) {
                sqlStok = "UPDATE barang SET stok = stok + ? WHERE id_barang = ?";
            } else {
                sqlStok = "UPDATE barang SET stok = stok - ? WHERE id_barang = ?";
            }

            PreparedStatement ps2 = conn.prepareStatement(sqlStok);
            ps2.setInt(1, jumlah);
            ps2.setInt(2, idBarang);
            ps2.executeUpdate();

            return true;

        } catch (Exception e) {
            System.out.println("Insert Transaksi Error: " + e.getMessage());
            return false;
        }
    }

    // ================= LAPORAN =================
    public ResultSet getLaporanTransaksi() {
        try {
            String sql =
                "SELECT t.id_transaksi, b.nama_barang, t.jumlah, t.tanggal " +
                "FROM transaksi t " +
                "JOIN barang b ON t.id_barang = b.id_barang " +
                "ORDER BY t.tanggal DESC";

            PreparedStatement ps = conn.prepareStatement(sql);
            return ps.executeQuery();

        } catch (Exception e) {
            System.out.println("Laporan Error: " + e.getMessage());
            return null;
        }
    }

    public ResultSet getById(int id) {
        try {
            String sql = "SELECT * FROM transaksi WHERE id_transaksi=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeQuery();
        } catch (Exception e) {
            return null;
        }
    }

    public boolean updateTransaksi(int id, int jumlah) {
        try {
            String sql = "UPDATE transaksi SET jumlah=? WHERE id_transaksi=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, jumlah);
            ps.setInt(2, id);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean hapusTransaksi(int id) {
        try {
            String sql = "DELETE FROM transaksi WHERE id_transaksi=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
