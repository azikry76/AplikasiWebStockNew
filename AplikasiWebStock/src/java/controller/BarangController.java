/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import model.BarangModel;

@WebServlet("/BarangController")
public class BarangController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String kode  = request.getParameter("kode_barang");
        String nama  = request.getParameter("nama_barang");
        int stok     = Integer.parseInt(request.getParameter("stok"));
        int harga    = Integer.parseInt(request.getParameter("harga"));

        BarangModel bm = new BarangModel();
        bm.insertBarang(kode, nama, stok, harga);

        response.sendRedirect("index.jsp?menu=barang");
    }
}
