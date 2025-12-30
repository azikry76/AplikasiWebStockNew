package controller;

import model.Koneksi;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ExportCsvController")
public class ExportCsvController extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=laporan_transaksi.csv");

        PrintWriter out = response.getWriter();

        out.println("No,Nama Barang,Jumlah,Tanggal");

        try {
            Connection conn = new Koneksi().getConnection();

            String sql =
                "SELECT b.nama_barang, t.jumlah, t.tanggal " +
                "FROM transaksi t " +
                "JOIN barang b ON t.id_barang = b.id_barang " +
                "ORDER BY t.tanggal DESC";

            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            int no = 1;
            while (rs.next()) {
                out.println(
                    no++ + "," +
                    rs.getString("nama_barang") + "," +
                    rs.getInt("jumlah") + "," +
                    rs.getDate("tanggal")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
