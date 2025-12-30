package controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.TransaksiModel;

@WebServlet("/EditTransaksiController")
public class EditTransaksiController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id_transaksi"));
        int jumlah = Integer.parseInt(request.getParameter("jumlah"));

        TransaksiModel tm = new TransaksiModel();
        tm.updateTransaksi(id, jumlah);

        response.sendRedirect("index.jsp?menu=laporan&lihat=1");
    }
}
