/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminModel {

    /* ================= LOGIN ADMIN ================= */
    public boolean loginAdmin(String username, String password) {

        boolean status = false;

        String sql = "SELECT id_admin "
                   + "FROM admin "
                   + "WHERE username = ? "
                   + "AND password = ? "
                   + "AND role = 'admin'";

        try (
            Connection conn = new Koneksi().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    status = true;
                }
            }

        } catch (Exception e) {
            System.out.println("Login Admin Error: " + e.getMessage());
        }

        return status;
    }
}
