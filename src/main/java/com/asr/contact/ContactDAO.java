package com.asr.contact;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ContactDAO {

    private static final String SQL =
        "INSERT INTO contact_messages (name, email, subject, message) VALUES (?, ?, ?, ?)";

    public static boolean saveMessage(String name, String email, String subject, String message) {
        boolean status = false;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(SQL)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, subject);
            ps.setString(4, message);

            int rows = ps.executeUpdate();
            System.out.println("[ContactDAO] ✅ Rows inserted: " + rows);
            status = rows > 0;

        } catch (SQLException e) {
            System.err.println("[ContactDAO] ❌ SQL Error:");
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("[ContactDAO] ⚠️ Unexpected Error:");
            e.printStackTrace();
        }

        return status;
    }
}
