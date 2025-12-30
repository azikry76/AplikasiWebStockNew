package controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.TransaksiModel;

@WebServlet("/HapusTransaksiController")
public class HapusTransaksiController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        TransaksiModel tm = new TransaksiModel();
        tm.hapusTransaksi(id);

        // balik ke laporan + tampilkan tabel
        response.sendRedirect("index.jsp?menu=laporan&lihat=1");
    }
}
