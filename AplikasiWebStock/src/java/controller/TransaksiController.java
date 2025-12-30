package controller;

import model.TransaksiModel;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/TransaksiController")
public class TransaksiController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int idBarang = Integer.parseInt(request.getParameter("id_barang"));
        String jenis = request.getParameter("jenis"); // MASUK / KELUAR
        int jumlah = Integer.parseInt(request.getParameter("jumlah"));
        String tanggal = request.getParameter("tanggal");

        TransaksiModel tm = new TransaksiModel();
        tm.insertTransaksi(idBarang, jenis, jumlah, tanggal);

        response.sendRedirect("index.jsp?menu=laporan&lihat=1");
    }
}
