<%-- 
    Document   : index
    Created on : Dec 28, 2025
    Author     : azikr
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<%@ page import="model.BarangModel" %>
<%@ page import="model.TransaksiModel" %>

<!DOCTYPE html>
<html>
<head>
    <title>WEB STOCK</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>

<%
    String userName = (String) session.getAttribute("userName");
    String menu = request.getParameter("menu");
    if (menu == null) menu = "home";

    BarangModel bm = new BarangModel();
%>

<center>
<table width="90%">
<tr>
    <td colspan="2" align="center">
        <h2>WEB STOCK</h2>
        <h3>Sistem Informasi Stok Barang</h3>
    </td>
</tr>

<tr height="520">
<td width="240" valign="top">
    <div class="sidebar">
        <b>Menu</b>
        <a href="index.jsp?menu=home">Home</a>
        <a href="index.jsp?menu=barang">Barang</a>
        <a href="index.jsp?menu=transaksi">Transaksi</a>
        <a href="index.jsp?menu=laporan">Laporan</a>
        <a href="<%=request.getContextPath()%>/LogoutController">Logout</a>
    </div>
</td>

<td valign="top" style="padding:20px; background:#fff;">

<%-- ================= LOGIN ================= --%>
<% if (userName == null) { %>

<div class="form-transaksi">
    <h3>Login Admin</h3>
    <form action="<%=request.getContextPath()%>/LoginController" method="post">
        Username
        <input type="text" name="username" required>
        Password
        <input type="password" name="password" required>
        <input type="submit" value="Login">
    </form>
</div>

<% } else { %>

<%-- ================= HOME ================= --%>
<% if ("home".equals(menu)) { %>
    <h2>Selamat Datang, <%= userName %></h2>
    <p>Silakan pilih menu di sebelah kiri.</p>
<% } %>

<%-- ================= BARANG ================= --%>
<% if ("barang".equals(menu)) { %>

<h2>Data Barang</h2>

<table border="1" width="100%">
<tr>
    <th>ID</th>
    <th>Kode</th>
    <th>Nama</th>
    <th>Stok</th>
    <th>Harga</th>
</tr>

<%
ResultSet rs = bm.getAllBarang();
while (rs.next()) {
%>
<tr>
    <td><%= rs.getInt("id_barang") %></td>
    <td><%= rs.getString("kode_barang") %></td>
    <td><%= rs.getString("nama_barang") %></td>
    <td><%= rs.getInt("stok") %></td>
    <td>Rp <%= rs.getInt("harga") %></td>
</tr>
<% } %>
</table>

<div class="form-transaksi">
<h3>Tambah Barang</h3>
<form action="<%=request.getContextPath()%>/BarangController" method="post">
    Kode Barang
    <input type="text" name="kode_barang" required>
    Nama Barang
    <input type="text" name="nama_barang" required>
    Stok
    <input type="number" name="stok" required>
    Harga
    <input type="number" name="harga" required>
    <input type="submit" value="Simpan">
</form>
</div>

<% } %>

<%-- ================= TRANSAKSI ================= --%>
<% if ("transaksi".equals(menu)) { %>

<div class="form-transaksi">
<h3>Transaksi Pengeluaran</h3>

<form action="<%=request.getContextPath()%>/TransaksiController" method="post">

Barang
<select name="id_barang" required>
    <option value="">-- Pilih Barang --</option>
<%
ResultSet rb = bm.getAllBarang();
while (rb.next()) {
%>
<option value="<%= rb.getInt("id_barang") %>">
    <%= rb.getString("nama_barang") %>
</option>
<% } %>
</select>

<input type="hidden" name="jenis" value="KELUAR">

Jumlah
<input type="number" name="jumlah" min="1" required>

Tanggal
<input type="date" name="tanggal" required>

<input type="submit" value="Simpan Transaksi">
</form>
</div>

<% } %>

<%-- ================= LAPORAN ================= --%>
<% if ("laporan".equals(menu)) { %>

<h2>Laporan Transaksi</h2>

<a href="index.jsp?menu=laporan&lihat=1"><button>Lihat Laporan</button></a>
<a href="<%=request.getContextPath()%>/ExportCsvController"><button>Export CSV</button></a>

<br><br>

<%
if (request.getParameter("lihat") != null) {
    TransaksiModel tm = new TransaksiModel();
    ResultSet rl = tm.getLaporanTransaksi();

    if (rl == null) {
%>
<p style="color:red;">Data tidak ditemukan.</p>
<%
    } else {
%>

<table border="1" width="100%">
<tr>
    <th>No</th>
    <th>Nama Barang</th>
    <th>Jumlah</th>
    <th>Tanggal</th>
    <th>Aksi</th>
</tr>

<%
int no = 1;
while (rl.next()) {
%>
<tr>
    <td><%= no++ %></td>
    <td><%= rl.getString("nama_barang") %></td>
    <td><%= rl.getInt("jumlah") %></td>
    <td><%= rl.getDate("tanggal") %></td>
    <td>
        <a href="index.jsp?menu=editTransaksi&id=<%= rl.getInt("id_transaksi") %>">Edit</a> |
        <a href="<%=request.getContextPath()%>/HapusTransaksiController?id=<%= rl.getInt("id_transaksi") %>"
           onclick="return confirm('Hapus transaksi?')">Hapus</a>
    </td>
</tr>
<% } %>
</table>

<% } } %>
<% } %>

<%-- ================= EDIT TRANSAKSI ================= --%>
<% if ("editTransaksi".equals(menu)) {
    int id = Integer.parseInt(request.getParameter("id"));
    TransaksiModel tm = new TransaksiModel();
    ResultSet re = tm.getById(id);
    if (re != null && re.next()) {
%>

<div class="form-transaksi">
<h3>Edit Transaksi</h3>
<form action="<%=request.getContextPath()%>/EditTransaksiController" method="post">
    <input type="hidden" name="id_transaksi" value="<%= re.getInt("id_transaksi") %>">
    Jumlah
    <input type="number" name="jumlah" value="<%= re.getInt("jumlah") %>" required>
    <input type="submit" value="Update">
</form>
</div>

<% } } %>

<% } %>

</td>
</tr>

<tr>
<td colspan="2" align="center">
    <small>WEB STOCK By AZIKRI MU'AMMAR, MUHAMAD FURQON APD, & JAFAR SHIDDIQ</small>
</td>
</tr>
</table>
</center>

</body>
</html>
